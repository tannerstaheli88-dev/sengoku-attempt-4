/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DataFixer
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.DataFixer;
import com.mojang.serialization.MapCodec;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import javax.annotation.Nullable;

public class dwj
implements AutoCloseable {
    public static final int d = 1493;
    private final dwl a;
    protected final DataFixer e;
    @Nullable
    private volatile ejm b;

    public dwj(dws $$0, Path $$1, DataFixer $$2, boolean $$3) {
        this.e = $$2;
        this.a = new dwl($$0, $$1, $$3);
    }

    public boolean b(dcd $$0, int $$1) {
        return this.a.a($$0, $$1);
    }

    public ub a(akq<dcw> $$0, Supplier<eqz> $$1, ub $$2, Optional<akq<MapCodec<? extends duz>>> $$3) {
        int $$4 = dwj.a($$2);
        if ($$4 == ab.b().d().c()) {
            return $$2;
        }
        try {
            if ($$4 < 1493 && ($$2 = azw.c.a(this.e, $$2, $$4, 1493)).p("Level").q("hasLegacyStructureData")) {
                ejm $$5 = this.a($$0, $$1);
                $$2 = $$5.a($$2);
            }
            dwj.a($$2, $$0, $$3);
            $$2 = azw.c.a(this.e, $$2, Math.max(1493, $$4));
            dwj.b($$2);
            uq.e($$2);
            return $$2;
        }
        catch (Exception $$6) {
            o $$7 = o.a($$6, "Updated chunk");
            p $$8 = $$7.a("Updated chunk details");
            $$8.a("Data version", $$4);
            throw new z($$7);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private ejm a(akq<dcw> $$0, Supplier<eqz> $$1) {
        ejm $$2 = this.b;
        if ($$2 == null) {
            dwj dwj2 = this;
            synchronized (dwj2) {
                $$2 = this.b;
                if ($$2 == null) {
                    this.b = $$2 = ejm.a($$0, $$1.get());
                }
            }
        }
        return $$2;
    }

    public static void a(ub $$0, akq<dcw> $$12, Optional<akq<MapCodec<? extends duz>>> $$2) {
        ub $$3 = new ub();
        $$3.a("dimension", $$12.a().toString());
        $$2.ifPresent($$1 -> $$3.a("generator", $$1.a().toString()));
        $$0.a("__context", $$3);
    }

    private static void b(ub $$0) {
        $$0.r("__context");
    }

    public static int a(ub $$0) {
        return uq.b($$0, -1);
    }

    public CompletableFuture<Optional<ub>> d(dcd $$0) {
        return this.a.a($$0);
    }

    public CompletableFuture<Void> a(dcd $$0, ub $$1) {
        this.e($$0);
        return this.a.a($$0, $$1);
    }

    protected void e(dcd $$0) {
        if (this.b != null) {
            this.b.a($$0.a());
        }
    }

    public void o() {
        this.a.a(true).join();
    }

    @Override
    public void close() throws IOException {
        this.a.close();
    }

    public dwh p() {
        return this.a;
    }

    protected dws q() {
        return this.a.a();
    }
}

