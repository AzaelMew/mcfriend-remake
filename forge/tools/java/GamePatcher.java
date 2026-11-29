import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/**
 * Исправляет имена методов/полей ванильных классов после tiny-remapper.
 * Мappers из NeoForge-подпроекта меняли только имена классов: вызовы
 * Identifier.of/getServerWorld/etc. оставались в Yarn-именах и падали
 * NoSuchMethodError. Здесь они переводятся по карте Yarn -> Mojang.
 */
public final class GamePatcher {
    private static JsonObject methods;
    private static JsonObject fields;
    private static JsonObject globalMethods;
    private static JsonObject globalFields;

    public static void main(String[] args) throws Exception {
        Path input = Path.of(args[0]);
        Path output = Path.of(args[1]);
        JsonObject root = JsonParser.parseReader(new FileReader(args[2])).getAsJsonObject();
        methods = root.getAsJsonObject("methods");
        fields = root.getAsJsonObject("fields");
        globalMethods = root.getAsJsonObject("global_methods");
        globalFields = root.getAsJsonObject("global_fields");

        Files.createDirectories(output.getParent());
        try (ZipFile zin = new ZipFile(input.toFile());
             ZipOutputStream zout = new ZipOutputStream(Files.newOutputStream(output))) {
            var entries = zin.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                byte[] data = zin.getInputStream(entry).readAllBytes();
                if (entry.getName().endsWith(".class")) {
                    ClassReader reader = new ClassReader(data);
                    ClassWriter writer = new ClassWriter(0);
                    reader.accept(new PatchVisitor(writer), 0);
                    data = writer.toByteArray();
                }
                zout.putNextEntry(new ZipEntry(entry.getName()));
                zout.write(data);
                zout.closeEntry();
            }
        }
        System.out.println("GamePatcher: patched " + input + " -> " + output);
    }

    private static boolean vanilla(String owner) {
        return owner.startsWith("net/minecraft/") || owner.startsWith("com/mojang/");
    }

    private static String lookup(JsonObject owners, JsonObject globals, String owner, String name, String desc) {
        if (!vanilla(owner)) return name;
        String key = name + "|" + desc;
        JsonObject per = owners.has(owner) ? owners.getAsJsonObject(owner) : null;
        if (per != null && per.has(key)) {
            JsonElement v = per.get(key);
            if (v.isJsonPrimitive()) return v.getAsString();
        }
        if (globals.has(key)) {
            JsonElement v = globals.get(key);
            if (v.isJsonPrimitive()) return v.getAsString();
        }
        return name;
    }

    private static final class PatchVisitor extends ClassVisitor {
        PatchVisitor(ClassVisitor delegate) { super(Opcodes.ASM9, delegate); }

        @Override
        public MethodVisitor visitMethod(int access, String name, String descriptor,
                                         String signature, String[] exceptions) {
            MethodVisitor mv = super.visitMethod(access, name, descriptor, signature, exceptions);
            return new MethodVisitor(Opcodes.ASM9, mv) {
                @Override
                public void visitMethodInsn(int opcode, String owner, String name,
                                            String desc, boolean isInterface) {
                    super.visitMethodInsn(opcode, owner, lookup(methods, globalMethods, owner, name, desc),
                            desc, isInterface);
                }

                @Override
                public void visitFieldInsn(int opcode, String owner, String name, String desc) {
                    super.visitFieldInsn(opcode, owner, lookup(fields, globalFields, owner, name, desc), desc);
                }
            };
        }
    }
}
