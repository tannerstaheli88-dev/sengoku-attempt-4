/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DataFixer
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import org.slf4j.Logger;

public class eri {
    private static final Logger b = LogUtils.getLogger();
    private final File c;
    protected final DataFixer a;
    private static final DateTimeFormatter d = era.a();

    public eri(erf.c $$0, DataFixer $$1) {
        this.a = $$1;
        this.c = $$0.a(erd.c).toFile();
        this.c.mkdirs();
    }

    public void a(cmx $$0) {
        try {
            ub $$1 = $$0.f(new ub());
            Path $$2 = this.c.toPath();
            Path $$3 = Files.createTempFile($$2, $$0.cA() + "-", ".dat", new FileAttribute[0]);
            uo.a($$1, $$3);
            Path $$4 = $$2.resolve($$0.cA() + ".dat");
            Path $$5 = $$2.resolve($$0.cA() + ".dat_old");
            ad.a($$4, $$3, $$5);
        }
        catch (Exception $$6) {
            b.warn("Failed to save player data for {}", (Object)$$0.ah().getString());
        }
    }

    private void a(cmx $$0, String $$1) {
        Path $$2 = this.c.toPath();
        Path $$3 = $$2.resolve($$0.cA() + $$1);
        Path $$4 = $$2.resolve($$0.cA() + "_corrupted_" + LocalDateTime.now().format(d) + $$1);
        if (!Files.isRegularFile($$3, new LinkOption[0])) {
            return;
        }
        try {
            Files.copy($$3, $$4, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.COPY_ATTRIBUTES);
        }
        catch (Exception $$5) {
            b.warn("Failed to copy the player.dat file for {}", (Object)$$0.ah().getString(), (Object)$$5);
        }
    }

    private Optional<ub> b(cmx $$0, String $$1) {
        File $$2 = new File(this.c, $$0.cA() + $$1);
        if ($$2.exists() && $$2.isFile()) {
            try {
                return Optional.of(uo.a($$2.toPath(), uk.a()));
            }
            catch (Exception $$3) {
                b.warn("Failed to load player data for {}", (Object)$$0.ah().getString());
            }
        }
        return Optional.empty();
    }

    public Optional<ub> b(cmx $$0) {
        Optional<ub> $$12 = this.b($$0, ".dat");
        if ($$12.isEmpty()) {
            this.a($$0, ".dat");
        }
        return $$12.or(() -> this.b($$0, ".dat_old")).map($$1 -> {
            int $$2 = uq.b($$1, -1);
            $$1 = azw.b.a(this.a, (ub)$$1, $$2);
            $$0.g((ub)$$1);
            return $$1;
        });
    }
}

