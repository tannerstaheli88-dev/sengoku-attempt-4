/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 */
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.io.IOException;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class pg {
    public static void a(String[] $$0) throws IOException {
        ab.a(t.a);
        akt.a();
        for (String $$1 : $$0) {
            pg.a($$1);
        }
    }

    private static void a(String $$02) throws IOException {
        try (Stream<Path> $$1 = Files.walk(Paths.get($$02, new String[0]), new FileVisitOption[0]);){
            $$1.filter($$0 -> $$0.toString().endsWith(".snbt")).forEach($$0 -> {
                try {
                    String $$1 = Files.readString($$0);
                    ub $$2 = uq.a($$1);
                    ub $$3 = pi.a($$0.toString(), $$2);
                    pf.a(ly.a, $$0, uq.a($$3));
                }
                catch (CommandSyntaxException | IOException $$4) {
                    throw new RuntimeException($$4);
                }
            });
        }
    }
}

