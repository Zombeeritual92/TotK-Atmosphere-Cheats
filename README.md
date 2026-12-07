# TotK v1.2.1 Mods & Cheats

Atmosphere cheat patches and reverse-engineering notes for **The Legend of Zelda: Tears of the Kingdom**.

- **Game Version:** v1.2.1
- **Title ID (TID):** `0100F2C0115B6000`
- **Build ID (BID):** `9B4E43650501A4D4`

## Available Cheats

| Mod | Description | Status | Folder |
| --- | --- | --- | --- |
| **Disable Near-Camera Player Fade** | Keeps Link visible when the third-person camera gets close, while preserving first-person hiding in Purah Pad Camera and Scope modes. | Confirmed working | [mods/no_character_fade](mods/no_character_fade/) |
| **Glide Suit Slower Descent** | Reduces Link's vertical descent rate while gliding (`0.5x`, `0.33x`, and `0.25x` presets). | Confirmed working | [mods/glide_suit](mods/glide_suit/) |

## Installation (Atmosphere / Emulators)

1. Open the folder for the cheat you want (for example, [`mods/no_character_fade`](mods/no_character_fade/)).
2. Download the `9B4E43650501A4D4.txt` file (or copy the cheat block from that mod's `README.md` into your existing `9B4E43650501A4D4.txt`).
3. Place it at:
   - **Switch (Atmosphere):** `sdmc:/atmosphere/contents/0100F2C0115B6000/cheats/9B4E43650501A4D4.txt`
   - **Emulators:** Place in the mod/cheats directory for Title ID `0100F2C0115B6000`.

## Repository Layout

- `mods/<mod_name>/` — Cheat `.txt` files, `README.md` documentation, and supporting Ghidra dumps/scripts.
- `scripts/` — Shared Ghidra headless scripts (`ExtractTotK.java`).
