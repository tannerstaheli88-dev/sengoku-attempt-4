/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.MoreObjects
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.GameProfile
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.base.MoreObjects;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.function.BooleanSupplier;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;

public class guo
extends MinecraftServer {
    private static final Logger k = LogUtils.getLogger();
    private static final int l = 2;
    private final fgo m;
    private boolean n = true;
    private int o = -1;
    @Nullable
    private dct p;
    @Nullable
    private gur q;
    @Nullable
    private UUID r;
    private int s = 0;

    public guo(Thread $$0, fgo $$1, erf.c $$2, atp $$3, alp $$4, alm $$5, are $$6) {
        super($$0, $$2, $$3, $$4, $$1.Z(), $$1.as(), $$5, $$6);
        this.b($$1.Y());
        this.c($$1.K());
        this.a(new gun(this, this.bd(), this.g));
        this.m = $$1;
    }

    @Override
    public boolean e() {
        k.info("Starting integrated minecraft server version {}", (Object)ab.b().c());
        this.d(true);
        this.f(true);
        this.g(true);
        this.U();
        this.t_();
        GameProfile $$0 = this.S();
        String $$1 = this.bb().e();
        this.d((String)($$0 != null ? $$0.getName() + " - " + $$1 : $$1));
        return true;
    }

    @Override
    public boolean E() {
        return this.n;
    }

    @Override
    public void a(BooleanSupplier $$0) {
        int $$5;
        boolean $$3;
        boolean $$1 = this.n;
        this.n = fgo.Q().ah();
        bnf $$2 = this.aT();
        if (!$$1 && this.n) {
            $$2.a("autoSave");
            k.info("Saving and pausing game...");
            this.b(false, false, false);
            $$2.c();
        }
        boolean bl2 = $$3 = fgo.Q().L() != null;
        if ($$3 && this.n) {
            this.b();
            return;
        }
        if ($$1 && !this.n) {
            this.G();
        }
        super.a($$0);
        int $$4 = Math.max(2, this.m.m.e().c());
        if ($$4 != this.ah().p()) {
            k.info("Changing view distance to {}, from {}", (Object)$$4, (Object)this.ah().p());
            this.ah().a($$4);
        }
        if (($$5 = Math.max(2, this.m.m.f().c())) != this.s) {
            k.info("Changing simulation distance to {}, from {}", (Object)$$5, (Object)this.s);
            this.ah().b($$5);
            this.s = $$5;
        }
    }

    protected blr a() {
        return this.m.aN().l();
    }

    @Override
    public boolean g() {
        return true;
    }

    private void b() {
        for (aqv $$0 : this.ah().t()) {
            $$0.a(avz.l);
        }
    }

    @Override
    public boolean m() {
        return true;
    }

    @Override
    public boolean M_() {
        return true;
    }

    @Override
    public Path D() {
        return this.m.p.toPath();
    }

    @Override
    public boolean n() {
        return false;
    }

    @Override
    public int o() {
        return 0;
    }

    @Override
    public boolean p() {
        return false;
    }

    @Override
    public void a(o $$0) {
        this.m.b($$0);
    }

    @Override
    public ac a(ac $$0) {
        $$0.a("Type", "Integrated Server (map_client.txt)");
        $$0.a("Is Modded", () -> this.P().b());
        $$0.a("Launched Version", this.m::i);
        return $$0;
    }

    @Override
    public ayn P() {
        return fgo.e().a(super.P());
    }

    @Override
    public boolean a(@Nullable dct $$0, boolean $$1, int $$2) {
        try {
            this.m.aR();
            this.m.w().a().thenAcceptAsync($$02 -> $$02.ifPresent($$0 -> {
                fzg $$1 = this.m.L();
                if ($$1 != null) {
                    $$1.a((cmz)$$0);
                }
            }), (Executor)this.m);
            this.ai().a(null, $$2);
            k.info("Started serving on {}", (Object)$$2);
            this.o = $$2;
            this.q = new gur(this.af(), "" + $$2);
            this.q.start();
            this.p = $$0;
            this.ah().b($$1);
            int $$3 = this.c(this.m.s.fX());
            this.m.s.a($$3);
            for (aqv $$4 : this.ah().t()) {
                this.aH().a($$4);
            }
            return true;
        }
        catch (IOException iOException) {
            return false;
        }
    }

    @Override
    public void v() {
        super.v();
        if (this.q != null) {
            this.q.interrupt();
            this.q = null;
        }
    }

    @Override
    public void a(boolean $$0) {
        this.h(() -> {
            ArrayList $$0 = Lists.newArrayList(this.ah().t());
            for (aqv $$1 : $$0) {
                if ($$1.cz().equals(this.r)) continue;
                this.ah().c($$1);
            }
        });
        super.a($$0);
        if (this.q != null) {
            this.q.interrupt();
            this.q = null;
        }
    }

    @Override
    public boolean r() {
        return this.o > -1;
    }

    @Override
    public int R() {
        return this.o;
    }

    @Override
    public void a(dct $$0) {
        super.a($$0);
        this.p = null;
    }

    @Override
    public boolean q() {
        return true;
    }

    @Override
    public int k() {
        return 2;
    }

    @Override
    public int l() {
        return 2;
    }

    @Override
    public void a(UUID $$0) {
        this.r = $$0;
    }

    @Override
    public boolean a(GameProfile $$0) {
        return this.S() != null && $$0.getName().equalsIgnoreCase(this.S().getName());
    }

    @Override
    public int b(int $$0) {
        return (int)(this.m.m.g().c() * (double)$$0);
    }

    @Override
    public boolean aZ() {
        return this.m.m.ae;
    }

    @Override
    @Nullable
    public dct bf() {
        if (this.r()) {
            return (dct)MoreObjects.firstNonNull((Object)this.p, (Object)this.j.k());
        }
        return null;
    }

    @Override
    public boolean b(boolean $$0, boolean $$1, boolean $$2) {
        boolean $$3 = super.b($$0, $$1, $$2);
        this.c();
        return $$3;
    }

    private void c() {
        if (this.f.b()) {
            this.m.execute(() -> fku.a(this.m));
        }
    }

    @Override
    public void a(Throwable $$0, dws $$1, dcd $$2) {
        super.a($$0, $$1, $$2);
        this.c();
        this.m.execute(() -> fku.a(this.m, $$2));
    }

    @Override
    public void b(Throwable $$0, dws $$1, dcd $$2) {
        super.b($$0, $$1, $$2);
        this.c();
        this.m.execute(() -> fku.b(this.m, $$2));
    }

    @Override
    public /* synthetic */ blu f() {
        return this.a();
    }
}

