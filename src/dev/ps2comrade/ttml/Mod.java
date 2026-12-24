package dev.ps2comrade.ttml;

public interface Mod {
    byte[] transform(String name, byte[] bytes);
    default int priority() { return 100; }
}
