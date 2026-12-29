import org.objectweb.asm.*;
import ttml.Agent;
import ttml.Mod;

public class ExampleMod implements Mod {
    @Override
    public byte[] transform(String name, byte[] bytes) {
        if (!name.equals("info/flowersoft/theotown/stages/SettingsStage")) {
            return bytes;
        }
        ClassReader cr = new ClassReader(bytes);
        ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_FRAMES);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            @Override
            public MethodVisitor visitMethod(int acc, String n, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(acc, n, desc, sig, ex);
                if (n.equals("enter") && desc.equals("()V")) {
                    return new MethodVisitor(Opcodes.ASM9, mv) {
                        @Override
                        public void visitInsn(int opcode) {
                            if (opcode == Opcodes.RETURN) {
                                mv.visitMethodInsn(
                                    Opcodes.INVOKESTATIC,
                                    "ExampleMod",
                                    "onSettingsEnter",
                                    "()V",
                                    false
                                );
                            }
                            super.visitInsn(opcode);
                        }
                    };
                }
                return mv;
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    public static void onSettingsEnter() {
        System.out.println("[ExampleMod] Settings opened. Loaded mods: " + Agent.MODS.size());
    }
}
