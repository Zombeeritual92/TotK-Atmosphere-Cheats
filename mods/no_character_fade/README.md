# Disable Near-Camera Player Fade

Stops Link's character model from fading out or turning transparent when the third-person camera moves close (for example, against walls or when looking upward), **while keeping Link hidden in first-person Purah Pad Camera and Scope modes**.

## Compatibility

- **Game:** The Legend of Zelda: Tears of the Kingdom
- **Version:** v1.2.1
- **Title ID:** `0100F2C0115B6000`
- **Build ID:** `9B4E43650501A4D4`

## Cheat Code

Download [`9B4E43650501A4D4.txt`](9B4E43650501A4D4.txt) directly, or add this block to your cheat file:

```text
[Disable Near-Camera Player Fade]
040A0000 00A70988 2A1F03E9
040A0000 00A774DC 140000F7
040A0000 00A7193C D503201F
040A0000 00A719E0 D503201F
040A0000 009B0CE0 1E2703E8
040A0000 009B0CFC 1E3E1000
040A0000 009B1404 1E3E1001
040A0000 009B152C 1E3E100B
040A0000 009B1548 1E2703E0
040A0000 0085EEA8 D65F03C0
```

---

## How It Works

TotK fades Link near the camera through **three** separate mechanisms. All three must be handled to keep Link opaque in third-person without breaking first-person Camera/Scope visibility.

### 1. Player Alpha (`+0x350`) in `FUN_7100a70604`

`FUN_7100a70604` writes Link's model alpha (`+0x350`) via two distinct paths:

- **First-Person View (FPV) Hide (`00A70894`–`00A708B4` → `00A71664`):**  
  Checks the `FPVPlayerVisAfterEffectTime` timer at `[x19, #0x10]`. When `timer > 0.0`, it branches to `00A71658` / `00A71664` (`str wzr, [x8, #0x350]`) to hide Link (`0.0`) during Purah Pad Camera, Scope, and other first-person modes.
- **Near-Camera Distance Fade (`00A708B8`–`00A717D8`):**  
  Only runs when `timer <= 0.0`. It computes a normalized distance factor from `PlayerAlpha0Dist` (`+0x158`) and `PlayerAlpha1Dist` (`+0x15c`), then combines `(s1 < 1.0)` with `*(byte *)(param_3 + 0x25)` (`[x20, #0x25]`) into `w9` at `00A70988`:
  - `00A70988`: `2A090109` (`orr w9, w8, w9`) → `2A1F03E9` (`mov w9, wzr`)
  - Forcing `w9 = 0` makes both the smooth-fade branch (`00A7099C` → `00A709FC`) and the instant-hide branch (`00A71560` → `00A717D4`) write `1.0f` to `[x8, #0x350]`, **without** bypassing the earlier FPV timer check at `00A708B4`.

### 2. Camera Collision Fade (`GfxColFade`) in `FUN_7100a77468` & `FUN_710085eea8`

When the camera approaches geometry or actors (such as looking straight up from underneath Link), `FUN_7100a70604` calls `FUN_7100a77468` and `FUN_710085eea8` to apply dither/collision fade states (`1`–`4`) using `GfxColFadeDepthCoeff`, `GfxColFadeDepthOffset`, and `GfxColFadeHideThreshold`:

- `00A774DC`: `37101EE8` (`tbnz w8, #0x2, 0x7100a778b8`) → `140000F7` (`b 0x7100a778b8`) — skips the player `GfxColFade` path in `FUN_7100a77468`.
- `00A7193C`: `97F7B55B` (`bl 0x710085eea8`) → `D503201F` (`nop`) — NOPs `FUN_710085eea8` call in `FUN_7100a70604`.
- `00A719E0`: `97F7B532` (`bl 0x710085eea8`) → `D503201F` (`nop`) — NOPs `FUN_710085eea8` call in `FUN_7100a70604`.
- `0085EEA8`: entry of `FUN_710085eea8` → `D65F03C0` (`ret`) — early-returns so no actor fade/dither state is applied.

### 3. Shader Near-Fade Distances in `FUN_71009b0bb4`

`FUN_71009b0bb4` uploads near-camera fade distance parameters (`+0xc8` and `+0xcc`) to the model's shader/uniform buffer. Patching these loads forces the fade distances to `0.0f` / `-1.0f` so the shader never fades the mesh by proximity:

- `009B0CE0`: `BD40CAE8` (`ldr s8, [x23, #0xc8]`) → `1E2703E8` (`fmov s8, wzr` (`0.0f`))
- `009B0CFC`: `BD40CEE0` (`ldr s0, [x23, #0xcc]`) → `1E3E1000` (`fmov s0, #-1.0`)
- `009B1404`: `BD40CD01` (`ldr s1, [x8, #0xcc]`) → `1E3E1001` (`fmov s1, #-1.0`)
- `009B152C`: `BD40CEEB` (`ldr s11, [x23, #0xcc]`) → `1E3E100B` (`fmov s11, #-1.0`)
- `009B1548`: `BD40CAE0` (`ldr s0, [x23, #0xc8]`) → `1E2703E0` (`fmov s0, wzr` (`0.0f`))
