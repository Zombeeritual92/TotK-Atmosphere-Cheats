import java.io.*;
import java.util.*;
import ghidra.app.decompiler.*;
import ghidra.app.script.GhidraScript;
import ghidra.program.model.address.*;
import ghidra.program.model.listing.*;

public class InspectCameraFade extends GhidraScript {
    private static final long IMAGE_BASE = 0x7100000000L;

    private void dumpFunc(StringBuilder sb, DecompInterface ifc, FunctionManager funcMgr, long addrVal, String label) {
        Function f = funcMgr.getFunctionAt(toAddr(addrVal));
        if (f == null) f = funcMgr.getFunctionContaining(toAddr(addrVal));
        sb.append(String.format("\n// === %s (0x%X | Offset %08X) ===\n", label, addrVal, addrVal - IMAGE_BASE));
        if (f != null) {
            DecompileResults res = ifc.decompileFunction(f, 60, monitor);
            if (res != null && res.getDecompiledFunction() != null) {
                sb.append(res.getDecompiledFunction().getC());
            }
        }
    }

    @Override
    public void run() throws Exception {
        DecompInterface ifc = new DecompInterface();
        ifc.openProgram(currentProgram);
        FunctionManager funcMgr = currentProgram.getFunctionManager();

        StringBuilder sb = new StringBuilder();
        sb.append("// Camera Fade Debug Dump 18\n");

        dumpFunc(sb, ifc, funcMgr, 0x7101B5C08CL, "FUN_7101b5c08c");
        dumpFunc(sb, ifc, funcMgr, 0x7101B5C0C4L, "FUN_7101b5c0c4");
        dumpFunc(sb, ifc, funcMgr, 0x7101D32270L, "FUN_7101d32270");
        dumpFunc(sb, ifc, funcMgr, 0x7101D32458L, "FUN_7101d32458");

        File outDir = new File(getSourceFile().getParentFile().getParentFile(), "dumps");
        outDir.mkdirs();
        File outFile = new File(outDir, "CameraFadeDebug18.c");
        try (FileWriter fw = new FileWriter(outFile)) {
            fw.write(sb.toString());
        }
        println("Wrote: " + outFile.getAbsolutePath());
    }
}
