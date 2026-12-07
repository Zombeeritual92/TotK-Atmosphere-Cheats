# TotK v1.2.1 Ghidra & Cheat Patching Guide

- **Target Binary:** TotK v1.2.1 merged NSO (`exefs/main`, AArch64, Image Base `0x7100000000`)
- **Build ID (BID):** `9B4E43650501A4D4`
- **Title ID (TID):** `0100F2C0115B6000`
- **Cheat Format:** `040A0000 <8-digit hex offset from 0x7100000000> <8-digit little-endian ARM64 instruction hex>`

## Running Headless Scripts

Once you have imported and analyzed `main` in your own Ghidra project, run any script in this repo with `analyzeHeadless` (pass `-noanalysis` on an already-analyzed project):

```text
<ghidra_dir>/support/analyzeHeadless <ghidra_project_dir> <project_name> -process "main" -noanalysis -scriptPath "<repo_root>/scripts" -postScript "ExtractTotK.java"
```

*(On Windows, use `analyzeHeadless.bat` and backslashes if preferred.)*
