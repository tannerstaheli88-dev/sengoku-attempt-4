/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.booleans.BooleanConsumer
 *  org.apache.commons.io.FileUtils
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.LambdaMetafactory;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;

public class fte
extends fod {
    private static final Logger a = LogUtils.getLogger();
    private static final wz b = wz.c("selectWorld.enterName").a(n.h);
    private static final wz c = wz.c("selectWorld.edit.resetIcon");
    private static final wz r = wz.c("selectWorld.edit.openFolder");
    private static final wz s = wz.c("selectWorld.edit.backup");
    private static final wz u = wz.c("selectWorld.edit.backupFolder");
    private static final wz v = wz.c("selectWorld.edit.optimize");
    private static final wz w = wz.c("optimizeWorld.confirm.title");
    private static final wz x = wz.c("optimizeWorld.confirm.description");
    private static final wz y = wz.c("selectWorld.edit.save");
    private static final int z = 200;
    private static final int A = 4;
    private static final int B = 98;
    private final fmd C = fmd.d().a(5);
    private final BooleanConsumer D;
    private final erf.c E;
    private final fiv F;

    public static fte a(fgo $$0, erf.c $$1, BooleanConsumer $$2) throws IOException {
        erg $$3 = $$1.a($$1.h());
        return new fte($$0, $$1, $$3.b(), $$2);
    }

    private fte(fgo $$02, erf.c $$12, String $$2, BooleanConsumer $$3) {
        super(wz.c("selectWorld.edit.title"));
        this.D = $$3;
        this.E = $$12;
        fhx $$4 = $$02.h;
        this.C.a(new fme(200, 20));
        this.C.a(new fjt(b, $$4));
        this.F = this.C.a(new fiv($$4, 200, 20, b));
        this.F.a($$2);
        fmd $$5 = fmd.e().a(4);
        fim $$6 = $$5.a(fim.a(y, (fim $$0) -> this.a(this.F.a())).a(98).a());
        $$5.a(fim.a(wy.e, (fim $$0) -> this.d()).a(98).a());
        this.F.b((String $$1) -> {
            $$0.j = !azl.h($$1);
        });
        this.C.a(fim.a((wz)fte.c, (fim.c)(fim.c)LambdaMetafactory.metafactory(null, null, null, (Lfim;)V, c(erf$c fim ), (Lfim;)V)((erf.c)$$12)).a((int)200).a()).j = $$12.j().filter($$0 -> Files.isRegularFile($$0, new LinkOption[0])).isPresent();
        this.C.a(fim.a(r, (fim $$1) -> ad.k().a($$12.a(erd.l))).a(200).a());
        this.C.a(fim.a(s, (fim $$1) -> {
            boolean $$2 = fte.a($$12);
            this.D.accept(!$$2);
        }).a(200).a());
        this.C.a(fim.a(u, (fim $$1) -> {
            erf $$2 = $$02.m();
            Path $$3 = $$2.d();
            try {
                v.c($$3);
            }
            catch (IOException $$4) {
                throw new RuntimeException($$4);
            }
            ad.k().a($$3);
        }).a(200).a());
        this.C.a(fim.a(v, (fim $$22) -> $$02.a(new fmx(() -> $$02.a(this), ($$2, $$3) -> {
            if ($$2) {
                fte.a($$12);
            }
            $$02.a(ftg.a($$02, this.D, $$02.as(), $$12, $$3));
        }, w, x, true))).a(200).a());
        this.C.a(new fme(200, 20));
        this.C.a($$5);
        this.C.a($$1 -> {
            fik cfr_ignored_0 = (fik)this.c($$1);
        });
    }

    @Override
    protected void aI_() {
        this.b(this.F);
    }

    @Override
    protected void aT_() {
        this.c();
    }

    @Override
    protected void c() {
        this.C.a();
        flx.a(this.C, this.H());
    }

    @Override
    public void d() {
        this.D.accept(false);
    }

    private void a(String $$0) {
        try {
            this.E.a($$0);
        }
        catch (IOException | um | us $$1) {
            a.error("Failed to access world '{}'", (Object)this.E.f(), (Object)$$1);
            fku.a(this.l, this.E.f());
        }
        this.D.accept(true);
    }

    public static boolean a(erf.c $$0) {
        long $$1 = 0L;
        IOException $$2 = null;
        try {
            $$1 = $$0.l();
        }
        catch (IOException $$3) {
            $$2 = $$3;
        }
        if ($$2 != null) {
            xn $$4 = wz.c("selectWorld.edit.backupFailed");
            xn $$5 = wz.b($$2.getMessage());
            fgo.Q().aw().a(new fku(fku.a.b, $$4, $$5));
            return false;
        }
        xn $$6 = wz.a("selectWorld.edit.backupCreated", new Object[]{$$0.f()});
        xn $$7 = wz.a("selectWorld.edit.backupSize", ayo.c((double)$$1 / 1048576.0));
        fgo.Q().aw().a(new fku(fku.a.b, $$6, $$7));
        return true;
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        $$0.a(this.o, this.k, this.m / 2, 15, 0xFFFFFF);
    }

    private static /* synthetic */ void c(erf.c $$02, fim $$1) {
        $$02.j().ifPresent($$0 -> FileUtils.deleteQuietly((File)$$0.toFile()));
        $$1.j = false;
    }
}

