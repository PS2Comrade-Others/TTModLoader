package dev.ps2comrade.ttml;

import java.io.File;
import java.lang.instrument.ClassFileTransformer;
import java.nio.file.Files;
import java.security.ProtectionDomain;
import java.util.List;

public class Pipeline implements ClassFileTransformer {
    final List<Mod> list;
    final boolean dump;

    public Pipeline(List<Mod> list, boolean dump) {
        this.list = list;
        this.dump = dump;
    }

    public byte[] transform(ClassLoader cl, String name, Class<?> cls, ProtectionDomain pd, byte[] buf) {
        if (name == null ||
            name.startsWith("java/") ||
            name.startsWith("javax/") ||
            name.startsWith("sun/") ||
            name.startsWith("jdk/") ||
            name.startsWith("dev/ps2comrade/ttml/") ||
            name.startsWith("org/objectweb/asm/")) return null;

        byte[] cur = buf;
        boolean mod = false;

        for (Mod t : list) {
            try {
                byte[] next = t.transform(name, cur);
                if (next != null && next != cur) {
                    cur = next;
                    mod = true;
                }
            } catch (Throwable e) {
                System.err.println("[TTML] " + name + ": " + e);
            }
        }

        if (mod && dump) {
            try {
                File out = new File("ttml_dump", name + ".class");
                out.getParentFile().mkdirs();
                Files.write(out.toPath(), cur);
            } catch (Exception ignored) {}
        }

        return mod ? cur : null;
    }
}
