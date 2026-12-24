package ttml;

public interface Mod {
    byte[] transform(String name, byte[] bytes);
    default int priority() { return 100; }
}
