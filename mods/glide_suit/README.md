# Glide Suit Slower Descent

Reduces Link's vertical descent rate while gliding in the Glide Suit, with three selectable presets (`0.5x`, `0.33x`, and `0.25x`).

> [!IMPORTANT]
> Enable **only one** preset at a time, since all three patch the same instruction (`01D648A0`).

## Compatibility

- **Game:** The Legend of Zelda: Tears of the Kingdom
- **Version:** v1.2.1
- **Title ID:** `0100F2C0115B6000`
- **Build ID:** `9B4E43650501A4D4`

## Cheat Codes

Download [`9B4E43650501A4D4.txt`](9B4E43650501A4D4.txt) directly, or copy one of the presets below into your cheat file:

```text
[#58. Glide Suit Slower Descent (0.5x / 30.0)]
040A0000 01D648A0 52A83E08

[#58b. Glide Suit Slower Descent (0.33x / 20.0)]
040A0000 01D648A0 52A83408

[#59. Glide Suit Slower Descent (0.25x / 15.0)]
040A0000 01D648A0 52A82E08
```

---

## How It Works

In `FUN_7101d647a0` (offset `01D647A0`), when the non-diving/glide branch (`[x0, #0x74] == 0` and `[x19, #0x4c] != 1`) runs, the instruction at `01D648A0` loads the default `60.0f` (`0x42700000`) into `w8` and stores it to `[x19, #0x58]` at `01D648A4`:

- **Original (`01D648A0`):** `52A84E08` — `mov w8, #0x42700000` (`60.0f`)
- **0.5x (`#58`):** `52A83E08` — `mov w8, #0x41F00000` (`30.0f`)
- **0.33x (`#58b`):** `52A83408` — `mov w8, #0x41A00000` (`20.0f`)
- **0.25x (`#59`):** `52A82E08` — `mov w8, #0x41700000` (`15.0f`)
