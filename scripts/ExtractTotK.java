import java.io.*;
import java.util.*;
import ghidra.app.decompiler.*;
import ghidra.app.script.GhidraScript;
import ghidra.program.model.address.*;
import ghidra.program.model.listing.*;
import ghidra.program.model.mem.*;

public class ExtractTotK extends GhidraScript {
    private static final long IMAGE_BASE = 0x7100000000L;

    private void dumpRange(StringBuilder sb, Memory mem, Listing listing, long start, long end, String label) throws Exception {
        sb.append(String.format("\n// === %s (0x%X..0x%X) ===\n", label, start, end));
        for (long a = start; a <= end; a += 4) {
            Instruction inst = listing.getInstructionAt(toAddr(a));
            if (inst != null) {
                int rawLE = mem.getInt(inst.getAddress());
                sb.append(String.format("//   %08X: %08X  %s\n", a - IMAGE_BASE, rawLE, inst.toString()));
            }
        }
    }

    @Override
    public void run() throws Exception {
        DecompInterface ifc = new DecompInterface();
        ifc.openProgram(currentProgram);
        Memory mem = currentProgram.getMemory();
        Listing listing = currentProgram.getListing();
        FunctionManager funcMgr = currentProgram.getFunctionManager();

        StringBuilder sb = new StringBuilder();
        sb.append("// Verification of #60 Disable Near-Camera Player Fade patches\n");

        dumpRange(sb, mem, listing, 0x7100A71920L, 0x7100A71A10L, "FUN_7100a70604_193C_19E0");
        dumpRange(sb, mem, listing, 0x7100A774C0L, 0x7100A77500L, "FUN_7100a77468_74DC");

        Function f9b = funcMgr.getFunctionAt(toAddr(0x71009B0BB4L));
        if (f9b != null) {
            sb.append("\n// === FUN_71009b0bb4 (0x71009B0BB4 | Offset 009B0BB4) ===\n");
            DecompileResults res = ifc.decompileFunction(f9b, 60, monitor);
            if (res != null && res.getDecompiledFunction() != null) {
                sb.append(res.getDecompiledFunction().getC());
            }
        }
        dumpRange(sb, mem, listing, 0x71009B0CD0L, 0x71009B0D10L, "FUN_71009b0bb4_0CE0_0CFC");
        dumpRange(sb, mem, listing, 0x71009B13F0L, 0x71009B1420L, "FUN_71009b0bb4_1404");
        dumpRange(sb, mem, listing, 0x71009B151CL, 0x71009B1558L, "FUN_71009b0bb4_152C_1548");

        File outDir = new File(getSourceFile().getParentFile().getParentFile(), "output");
        outDir.mkdirs();
        File outFile = new File(outDir, "FadePatchVerify.c");
        try (FileWriter fw = new FileWriter(outFile)) {
            fw.write(sb.toString());
        }
        println("Wrote: " + outFile.getAbsolutePath());
    }
}
