import dev.ps2comrade.ttml.Mod;
import org.objectweb.asm.*;

public class UnlockLua implements Mod {
    public byte[] transform(String name, byte[] bytes) {
        if (!name.equals("info/flowersoft/theotown/scripting/ScriptingEnvironment")) {
            return bytes;
        }
        System.out.println("[TTML] patching ScriptingEnvironment");
        ClassReader cr = new ClassReader(bytes);
        ClassWriter cw = new ClassWriter(cr, 0);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            public MethodVisitor visitMethod(int acc, String n, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(acc, n, desc, sig, ex);
                if (n.equals("isPrivileged") || n.equals("isSuperPrivileged")) {
                    mv.visitCode();
                    mv.visitInsn(Opcodes.ICONST_1);
                    mv.visitInsn(Opcodes.IRETURN);
                    mv.visitMaxs(1, 1);
                    mv.visitEnd();
                    return null;
                }
                return mv;
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }
}
