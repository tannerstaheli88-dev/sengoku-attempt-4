/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class atk
implements atr {
    static final Logger a = LogUtils.getLogger();
    private static final asr b = new asr(false, atm.b.a, false);
    private final Path c;
    private final ass d;
    private final atq e;
    private final ews f;

    public atk(Path $$0, ass $$1, atq $$2, ews $$3) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
    }

    private static String a(Path $$0) {
        return $$0.getFileName().toString();
    }

    @Override
    public void loadPacks(Consumer<atm> $$0) {
        try {
            v.c(this.c);
            atk.a(this.c, this.f, ($$1, $$2) -> {
                asp $$3 = this.b((Path)$$1);
                atm $$4 = atm.a($$3, $$2, this.d, b);
                if ($$4 != null) {
                    $$0.accept($$4);
                }
            });
        }
        catch (IOException $$12) {
            a.warn("Failed to list packs in {}", (Object)this.c, (Object)$$12);
        }
    }

    private asp b(Path $$0) {
        String $$1 = atk.a($$0);
        return new asp("file/" + $$1, wz.b($$1), this.e, Optional.empty());
    }

    public static void a(Path $$0, ews $$1, BiConsumer<Path, atm.c> $$2) throws IOException {
        a $$3 = new a($$1);
        try (DirectoryStream<Path> $$4 = Files.newDirectoryStream($$0);){
            for (Path $$5 : $$4) {
                try {
                    ArrayList<ewt> $$6 = new ArrayList<ewt>();
                    atm.c $$7 = (atm.c)$$3.a($$5, $$6);
                    if (!$$6.isEmpty()) {
                        a.warn("Ignoring potential pack entry: {}", (Object)ewr.a($$5, $$6));
                        continue;
                    }
                    if ($$7 != null) {
                        $$2.accept($$5, $$7);
                        continue;
                    }
                    a.info("Found non-pack entry '{}', ignoring", (Object)$$5);
                }
                catch (IOException $$8) {
                    a.warn("Failed to read properties of '{}', ignoring", (Object)$$5, (Object)$$8);
                }
            }
        }
    }

    static class a
    extends ato<atm.c> {
        protected a(ews $$0) {
            super($$0);
        }

        @Nullable
        protected atm.c a(Path $$0) {
            FileSystem $$1 = $$0.getFileSystem();
            if ($$1 == FileSystems.getDefault() || $$1 instanceof ata) {
                return new asn.a($$0);
            }
            a.info("Can't open pack archive at {}", (Object)$$0);
            return null;
        }

        protected atm.c b(Path $$0) {
            return new ast.a($$0);
        }

        @Override
        protected /* synthetic */ Object c(Path path) throws IOException {
            return this.b(path);
        }

        @Override
        @Nullable
        protected /* synthetic */ Object d(Path path) throws IOException {
            return this.a(path);
        }
    }
}

