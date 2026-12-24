package dev.ps2comrade.ttml;

import java.io.File;
import java.lang.instrument.Instrumentation;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class Agent {
    public static final List<ModMeta> MODS = new ArrayList<>();
    static final boolean DUMP = Boolean.getBoolean("ttml.dump");

    public static void premain(String args, Instrumentation inst) {
        String modsPath = (args != null && !args.isBlank()) ? args.trim() : "mods";
        File dir = new File(modsPath);
        if (!dir.exists() && !dir.mkdirs()) {
            System.err.println("[TTML] cannot create mods dir: " + dir.getAbsolutePath());
            return;
        }

        List<Mod> transformers = new ArrayList<>();
        File[] jars = dir.listFiles((d, n) -> n.endsWith(".jar"));
        if (jars != null) {
            Arrays.sort(jars, Comparator.comparing(File::getName));
            for (File jar : jars) load(jar, transformers);
        }

        transformers.sort(Comparator.comparingInt(Mod::priority));
        System.out.println("[TTML] " + MODS.size() + " mod(s) from " + dir.getAbsolutePath());
        inst.addTransformer(new Pipeline(transformers, DUMP));
    }

    static void load(File jar, List<Mod> out) {
        try (JarFile jf = new JarFile(jar)) {
            JarEntry e = jf.getJarEntry("mod.json");
            if (e == null) {
                System.err.println("[TTML] skip " + jar.getName() + " (no mod.json)");
                return;
            }
            String json = new String(jf.getInputStream(e).readAllBytes(), StandardCharsets.UTF_8);
            String id = extract(json, "id");
            String ver = extract(json, "version");
            String cls = extract(json, "transformer");
            int prio = extractInt(json, "priority", 100);

            if (cls == null) {
                System.err.println("[TTML] skip " + jar.getName() + " (no transformer)");
                return;
            }

            URLClassLoader cl = new URLClassLoader(new URL[]{jar.toURI().toURL()}, Agent.class.getClassLoader());
            Mod base = (Mod) Class.forName(cls, true, cl).getDeclaredConstructor().newInstance();
            Mod wrapped = prio == base.priority() ? base : new Mod() {
                public byte[] transform(String name, byte[] bytes) { return base.transform(name, bytes); }
                public int priority() { return prio; }
            };

            out.add(wrapped);
            MODS.add(new ModMeta(id != null ? id : jar.getName(), ver != null ? ver : "0.0", cls, prio));
            System.out.println("[TTML] loaded " + (id != null ? id : jar.getName()) + " v" + (ver != null ? ver : "?") + " (prio " + prio + ")");
        } catch (Throwable t) {
            System.err.println("[TTML] failed " + jar.getName() + ": " + t);
        }
    }

    static String extract(String json, String key) {
        int i = json.indexOf("\"" + key + "\"");
        if (i < 0) return null;
        int c = json.indexOf(':', i);
        int s = json.indexOf('"', c + 1);
        int end = json.indexOf('"', s + 1);
        return (s < 0 || end < 0) ? null : json.substring(s + 1, end);
    }

    static int extractInt(String json, String key, int def) {
        int i = json.indexOf("\"" + key + "\"");
        if (i < 0) return def;
        int c = json.indexOf(':', i) + 1;
        while (c < json.length() && Character.isWhitespace(json.charAt(c))) c++;
        int end = c;
        while (end < json.length() && (Character.isDigit(json.charAt(end)) || json.charAt(end) == '-')) end++;
        try {
            return Integer.parseInt(json.substring(c, end));
        } catch (NumberFormatException e) {
            return def;
        }
    }

    public record ModMeta(String id, String version, String transformer, int priority) {}
}
