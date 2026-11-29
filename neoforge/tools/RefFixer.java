import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;

import java.nio.file.*;
import java.util.*;
import java.util.jar.*;

/** Renames leftover Fabric/Yarn references in the remapped game JAR. */
public final class RefFixer {
    public static void main(String[] args) throws Exception {
        Path input = Path.of(args[0]);
        Path output = Path.of(args[1]);
        Map<String, String> methods = new HashMap<>();
        Map<String, String> fields = new HashMap<>();
        for (String line : Files.readAllLines(Path.of(args[2]))) {
            if (line.isBlank() || line.startsWith("#")) continue;
            String[] p = line.split("\t", -1);
            if (p.length != 5) continue;
            (p[0].equals("m") ? methods : fields).put(p[1] + "\t" + p[2] + "\t" + p[4], p[3]);
        }
        Map<String, String[]> redirects = new HashMap<>();
        if (args.length > 3) {
            for (String line : Files.readAllLines(Path.of(args[3]))) {
                if (line.isBlank() || line.startsWith("#")) continue;
                String[] p = line.split("\t", -1);
                if (p.length == 6) redirects.put(p[1] + "\t" + p[2] + "\t" + p[5], new String[]{p[3], p[4]});
            }
        }
        Remapper remapper = new Remapper() {
            @Override public String mapMethodName(String owner, String name, String desc) {
                String to = methods.get(owner + "\t" + name + "\t" + desc);
                return to != null ? to : name;
            }
            @Override public String mapFieldName(String owner, String name, String desc) {
                String to = fields.get(owner + "\t" + name + "\t" + desc);
                return to != null ? to : name;
            }
        };
        Files.createDirectories(output.getParent());
        try (JarFile in = new JarFile(input.toFile());
             JarOutputStream out = new JarOutputStream(Files.newOutputStream(output))) {
            Enumeration<JarEntry> entries = in.entries();
            while (entries.hasMoreElements()) {
                JarEntry e = entries.nextElement();
                byte[] data = in.getInputStream(e).readAllBytes();
                if (e.getName().endsWith(".class")) {
                    ClassReader cr = new ClassReader(data);
                    ClassWriter cw = new ClassWriter(0);
                    ClassVisitor cv = new ClassRemapper(cw, remapper);
                    ClassVisitor redirector = new ClassVisitor(Opcodes.ASM9, cv) {
                        @Override
                        public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] exceptions) {
                            MethodVisitor mv = super.visitMethod(access, name, desc, sig, exceptions);
                            return new MethodVisitor(Opcodes.ASM9, mv) {
                                @Override
                                public void visitMethodInsn(int op, String owner, String mName, String mDesc, boolean itf) {
                                    String[] to = redirects.get(owner + "\t" + mName + "\t" + mDesc);
                                    if (to != null) super.visitMethodInsn(op, to[0], to[1], mDesc, false);
                                    else super.visitMethodInsn(op, owner, mName, mDesc, itf);
                                }
                            };
                        }
                    };
                    cr.accept(redirector, 0);
                    data = cw.toByteArray();
                }
                JarEntry copy = new JarEntry(e.getName());
                copy.setTime(e.getTime());
                out.putNextEntry(copy);
                out.write(data);
                out.closeEntry();
            }
        }
    }
}
