/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.BanDetails
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.authlib.minecraft.BanDetails;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.lang.invoke.LambdaMetafactory;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;

public class fof
extends fod {
    private static final Logger a = LogUtils.getLogger();
    private static final wz b = wz.c("narrator.screen.title");
    private static final wz c = wz.c("title.credits");
    private static final String r = "Demo_World";
    private static final float s = 2000.0f;
    @Nullable
    private fjq u;
    private fim v;
    @Nullable
    private fef w;
    private float x = 1.0f;
    private boolean y;
    private long z;
    private final fjd A;

    public fof() {
        this(false);
    }

    public fof(boolean $$0) {
        this($$0, null);
    }

    public fof(boolean $$0, @Nullable fjd $$1) {
        super(b);
        this.y = $$0;
        this.A = Objects.requireNonNullElseGet($$1, () -> new fjd(false));
    }

    private boolean m() {
        return this.w != null;
    }

    @Override
    public void e() {
        if (this.m()) {
            this.w.e();
        }
    }

    public static CompletableFuture<Void> a(gqm $$0, Executor $$1) {
        return CompletableFuture.allOf($$0.a(fjd.a, $$1), $$0.a(fjd.c, $$1), $$0.a(gfb.a, $$1), d.a($$0, $$1));
    }

    @Override
    public boolean k() {
        return false;
    }

    @Override
    public boolean aJ_() {
        return false;
    }

    @Override
    protected void aT_() {
        if (this.u == null) {
            this.u = this.l.aJ().a();
        }
        int $$02 = this.o.a(c);
        int $$1 = this.m - $$02 - 2;
        int $$2 = 24;
        int $$3 = this.n / 4 + 48;
        if (this.l.K()) {
            this.b($$3, 24);
        } else {
            this.a($$3, 24);
        }
        fjr $$4 = this.c(fiq.a(20, (fim $$0) -> this.l.a(new frd((fod)this, this.l.m, this.l.ag())), true));
        $$4.c(this.m / 2 - 124, $$3 + 72 + 12);
        this.c(fim.a(wz.c("menu.options"), (fim $$0) -> this.l.a(new frg(this, this.l.m))).a(this.m / 2 - 100, $$3 + 72 + 12, 98, 20).a());
        this.c(fim.a(wz.c("menu.quit"), (fim $$0) -> this.l.q()).a(this.m / 2 + 2, $$3 + 72 + 12, 98, 20).a());
        fjr $$5 = this.c(fiq.b(20, $$0 -> this.l.a(new fra(this, this.l.m)), true));
        $$5.c(this.m / 2 + 104, $$3 + 72 + 12);
        this.c(new fjk($$1, this.n - 10, $$02, 10, c, $$0 -> this.l.a(new fnf(this)), this.o));
        if (this.w == null) {
            this.w = new fef();
        }
        if (this.m()) {
            this.w.b(this.l, this.m, this.n);
        }
    }

    private void a(int $$02, int $$1) {
        this.c(fim.a(wz.c("menu.singleplayer"), (fim $$0) -> this.l.a(new fti(this))).a(this.m / 2 - 100, $$02, 200, 20).a());
        wz $$2 = this.C();
        boolean $$3 = $$2 == null;
        fjx $$4 = $$2 != null ? fjx.a($$2) : null;
        this.c(fim.a((wz)wz.c((String)"menu.multiplayer"), (fim.c)(fim.c)LambdaMetafactory.metafactory(null, null, null, (Lfim;)V, c(fim ), (Lfim;)V)((fof)this)).a((int)(this.m / 2 - 100), (int)($$02 + $$1 * 1), (int)200, (int)20).a((fjx)$$4).a()).j = $$3;
        this.c(fim.a((wz)wz.c((String)"menu.online"), (fim.c)(fim.c)LambdaMetafactory.metafactory(null, null, null, (Lfim;)V, b(fim ), (Lfim;)V)((fof)this)).a((int)(this.m / 2 - 100), (int)($$02 + $$1 * 2), (int)200, (int)20).a((fjx)$$4).a()).j = $$3;
    }

    @Nullable
    private wz C() {
        if (this.l.F()) {
            return null;
        }
        if (this.l.I()) {
            return wz.c("title.multiplayer.disabled.banned.name");
        }
        BanDetails $$0 = this.l.H();
        if ($$0 != null) {
            if ($$0.expires() != null) {
                return wz.c("title.multiplayer.disabled.banned.temporary");
            }
            return wz.c("title.multiplayer.disabled.banned.permanent");
        }
        return wz.c("title.multiplayer.disabled");
    }

    private void b(int $$02, int $$12) {
        boolean $$2 = this.D();
        this.c(fim.a(wz.c("menu.playdemo"), (fim $$1) -> {
            if ($$2) {
                this.l.x().a(r, () -> this.l.a(this));
            } else {
                this.l.x().a(r, MinecraftServer.d, dzw.b, ejh::a, this);
            }
        }).a(this.m / 2 - 100, $$02, 200, 20).a());
        this.v = this.c(fim.a(wz.c("menu.resetdemo"), (fim $$0) -> {
            erf $$1 = this.l.m();
            try (erf.c $$2 = $$1.e(r);){
                if ($$2.m()) {
                    this.l.a(new fnb(this::c, wz.c("selectWorld.deleteQuestion"), wz.a("selectWorld.deleteWarning", new Object[]{MinecraftServer.d.a()}), wz.c("selectWorld.deleteButton"), wy.e));
                }
            }
            catch (IOException $$3) {
                fku.a(this.l, r);
                a.warn("Failed to access demo world", (Throwable)$$3);
            }
        }).a(this.m / 2 - 100, $$02 + $$12 * 1, 200, 20).a());
        this.v.j = $$2;
    }

    private boolean D() {
        boolean bl2;
        block8: {
            erf.c $$0 = this.l.m().e(r);
            try {
                bl2 = $$0.m();
                if ($$0 == null) break block8;
            }
            catch (Throwable throwable) {
                try {
                    if ($$0 != null) {
                        try {
                            $$0.close();
                        }
                        catch (Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                    }
                    throw throwable;
                }
                catch (IOException $$1) {
                    fku.a(this.l, r);
                    a.warn("Failed to read demo world data", (Throwable)$$1);
                    return false;
                }
            }
            $$0.close();
        }
        return bl2;
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        if (this.z == 0L && this.y) {
            this.z = ad.c();
        }
        float $$4 = 1.0f;
        if (this.y) {
            float $$5 = (float)(ad.c() - this.z) / 2000.0f;
            if ($$5 > 1.0f) {
                this.y = false;
                this.x = 1.0f;
            } else {
                $$5 = ayo.a($$5, 0.0f, 1.0f);
                $$4 = ayo.b($$5, 0.5f, 1.0f, 0.0f, 1.0f);
                this.x = ayo.b($$5, 0.0f, 0.5f, 0.0f, 1.0f);
            }
            this.b($$4);
        }
        this.a($$0, $$3);
        int $$6 = ayo.f($$4 * 255.0f) << 24;
        if (($$6 & 0xFC000000) == 0) {
            return;
        }
        super.a($$0, $$1, $$2, $$3);
        this.A.a($$0, this.m, $$4);
        if (this.u != null && !this.l.m.c().c().booleanValue()) {
            this.u.a($$0, this.m, this.o, $$6);
        }
        String $$7 = "Minecraft " + ab.b().c();
        $$7 = this.l.K() ? $$7 + " Demo" : $$7 + (String)("release".equalsIgnoreCase(this.l.j()) ? "" : "/" + this.l.j());
        if (fgo.e().a()) {
            $$7 = $$7 + grr.a("menu.modded", new Object[0]);
        }
        $$0.b(this.o, $$7, 2, this.n - 10, 0xFFFFFF | $$6);
        if (this.m() && $$4 >= 1.0f) {
            RenderSystem.enableDepthTest();
            this.w.a($$0, $$1, $$2, $$3);
        }
    }

    private void b(float $$0) {
        for (fki fki2 : this.aK_()) {
            if (!(fki2 instanceof fik)) continue;
            fik $$2 = (fik)fki2;
            $$2.a($$0);
        }
    }

    @Override
    public void b(fhz $$0, int $$1, int $$2, float $$3) {
    }

    @Override
    protected void a(fhz $$0, float $$1) {
        e.a($$0, this.m, this.n, this.x, $$1);
    }

    @Override
    public boolean a(double $$0, double $$1, int $$2) {
        if (super.a($$0, $$1, $$2)) {
            return true;
        }
        return this.m() && this.w.a($$0, $$1, $$2);
    }

    @Override
    public void j() {
        if (this.w != null) {
            this.w.j();
        }
    }

    @Override
    public void aL_() {
        super.aL_();
        if (this.w != null) {
            this.w.aL_();
        }
    }

    private void c(boolean $$0) {
        if ($$0) {
            try (erf.c $$1 = this.l.m().e(r);){
                $$1.k();
            }
            catch (IOException $$2) {
                fku.b(this.l, r);
                a.warn("Failed to delete demo world", (Throwable)$$2);
            }
        }
        this.l.a(this);
    }

    private /* synthetic */ void b(fim $$0) {
        this.l.a(new fbt(this));
    }

    private /* synthetic */ void c(fim $$0) {
        fod $$1 = this.l.m.v ? new fqt(this) : new fqu(this);
        this.l.a($$1);
    }
}

