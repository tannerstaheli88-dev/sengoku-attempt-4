/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.DynamicOps
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import com.mojang.serialization.DynamicOps;
import java.util.Optional;
import java.util.function.Function;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public abstract class dby {
    public static final String b = "SpawnData";
    private static final Logger a = LogUtils.getLogger();
    private static final int c = 1;
    private int d = 20;
    private bpb<ddo> e = bpb.b();
    @Nullable
    private ddo f;
    private double g;
    private double h;
    private int i = 200;
    private int j = 800;
    private int k = 4;
    @Nullable
    private bsr l;
    private int m = 6;
    private int n = 16;
    private int o = 4;

    public void a(bsx<?> $$0, @Nullable dcw $$1, ayw $$2, jd $$3) {
        this.a($$1, $$2, $$3).a().a("id", lt.f.b($$0).toString());
    }

    private boolean c(dcw $$0, jd $$1) {
        return $$0.a((double)$$1.u() + 0.5, (double)$$1.v() + 0.5, (double)$$1.w() + 0.5, (double)this.n);
    }

    public void a(dcw $$0, jd $$1) {
        if (!this.c($$0, $$1)) {
            this.h = this.g;
        } else if (this.l != null) {
            ayw $$2 = $$0.E_();
            double $$3 = (double)$$1.u() + $$2.j();
            double $$4 = (double)$$1.v() + $$2.j();
            double $$5 = (double)$$1.w() + $$2.j();
            $$0.a(lm.ae, $$3, $$4, $$5, 0.0, 0.0, 0.0);
            $$0.a(lm.F, $$3, $$4, $$5, 0.0, 0.0, 0.0);
            if (this.d > 0) {
                --this.d;
            }
            this.h = this.g;
            this.g = (this.g + (double)(1000.0f / ((float)this.d + 200.0f))) % 360.0;
        }
    }

    public void a(aqu $$0, jd $$1) {
        if (!this.c($$0, $$1)) {
            return;
        }
        if (this.d == -1) {
            this.d($$0, $$1);
        }
        if (this.d > 0) {
            --this.d;
            return;
        }
        boolean $$2 = false;
        ayw $$32 = $$0.E_();
        ddo $$4 = this.a((dcw)$$0, $$32, $$1);
        for (int $$5 = 0; $$5 < this.k; ++$$5) {
            ddo.a $$14;
            double $$12;
            ub $$6 = $$4.a();
            Optional<bsx<?>> $$7 = bsx.a($$6);
            if ($$7.isEmpty()) {
                this.d($$0, $$1);
                return;
            }
            uh $$8 = $$6.c("Pos", 6);
            int $$9 = $$8.size();
            double $$10 = $$9 >= 1 ? $$8.h(0) : (double)$$1.u() + ($$32.j() - $$32.j()) * (double)this.o + 0.5;
            double $$11 = $$9 >= 2 ? $$8.h(1) : (double)($$1.v() + $$32.a(3) - 1);
            double d2 = $$12 = $$9 >= 3 ? $$8.h(2) : (double)$$1.w() + ($$32.j() - $$32.j()) * (double)this.o + 0.5;
            if (!$$0.b($$7.get().a($$10, $$11, $$12))) continue;
            jd $$13 = jd.a($$10, $$11, $$12);
            if (!$$4.b().isPresent() ? !buk.a($$7.get(), $$0, btr.c, $$13, $$0.E_()) : !$$7.get().f().d() && $$0.al() == bqo.a || !($$14 = $$4.b().get()).a($$13, $$0)) continue;
            bsr $$15 = bsx.a($$6, $$0, $$3 -> {
                $$3.b($$10, $$11, $$12, $$3.dE(), $$3.dG());
                return $$3;
            });
            if ($$15 == null) {
                this.d($$0, $$1);
                return;
            }
            int $$16 = $$0.a(dxn.b($$15.getClass()), new ewx($$1.u(), $$1.v(), $$1.w(), $$1.u() + 1, $$1.v() + 1, $$1.w() + 1).g(this.o), bsw.f).size();
            if ($$16 >= this.m) {
                this.d($$0, $$1);
                return;
            }
            $$15.b($$15.dt(), $$15.dv(), $$15.dz(), $$32.i() * 360.0f, 0.0f);
            if ($$15 instanceof btp) {
                boolean $$18;
                btp $$17 = (btp)$$15;
                if ($$4.b().isEmpty() && !$$17.a((dcx)$$0, btr.c) || !$$17.a((dcz)$$0)) continue;
                boolean bl2 = $$18 = $$4.a().f() == 1 && $$4.a().b("id", 8);
                if ($$18) {
                    ((btp)$$15).a((ddl)$$0, $$0.d_($$15.do()), btr.c, null);
                }
                $$4.c().ifPresent($$17::a);
            }
            if (!$$0.e($$15)) {
                this.d($$0, $$1);
                return;
            }
            $$0.c(2004, $$1, 0);
            $$0.a($$15, dxz.t, $$13);
            if ($$15 instanceof btp) {
                ((btp)$$15).T();
            }
            $$2 = true;
        }
        if ($$2) {
            this.d($$0, $$1);
        }
    }

    private void d(dcw $$0, jd $$1) {
        ayw $$22 = $$0.z;
        this.d = this.j <= this.i ? this.i : this.i + $$22.a(this.j - this.i);
        this.e.b($$22).ifPresent($$2 -> this.a($$0, $$1, (ddo)$$2.b()));
        this.a($$0, $$1, 1);
    }

    public void a(@Nullable dcw $$02, jd $$1, ub $$2) {
        boolean $$5;
        this.d = $$2.g("Delay");
        boolean $$3 = $$2.b(b, 10);
        if ($$3) {
            ddo $$4 = ddo.b.parse((DynamicOps)up.a, (Object)$$2.p(b)).resultOrPartial($$0 -> a.warn("Invalid SpawnData: {}", $$0)).orElseGet(ddo::new);
            this.a($$02, $$1, $$4);
        }
        if ($$5 = $$2.b("SpawnPotentials", 9)) {
            uh $$6 = $$2.c("SpawnPotentials", 10);
            this.e = ddo.c.parse((DynamicOps)up.a, (Object)$$6).resultOrPartial($$0 -> a.warn("Invalid SpawnPotentials list: {}", $$0)).orElseGet(bpb::b);
        } else {
            this.e = bpb.a(this.f != null ? this.f : new ddo());
        }
        if ($$2.b("MinSpawnDelay", 99)) {
            this.i = $$2.g("MinSpawnDelay");
            this.j = $$2.g("MaxSpawnDelay");
            this.k = $$2.g("SpawnCount");
        }
        if ($$2.b("MaxNearbyEntities", 99)) {
            this.m = $$2.g("MaxNearbyEntities");
            this.n = $$2.g("RequiredPlayerRange");
        }
        if ($$2.b("SpawnRange", 99)) {
            this.o = $$2.g("SpawnRange");
        }
        this.l = null;
    }

    public ub a(ub $$02) {
        $$02.a("Delay", (short)this.d);
        $$02.a("MinSpawnDelay", (short)this.i);
        $$02.a("MaxSpawnDelay", (short)this.j);
        $$02.a("SpawnCount", (short)this.k);
        $$02.a("MaxNearbyEntities", (short)this.m);
        $$02.a("RequiredPlayerRange", (short)this.n);
        $$02.a("SpawnRange", (short)this.o);
        if (this.f != null) {
            $$02.a(b, (uy)ddo.b.encodeStart((DynamicOps)up.a, (Object)this.f).getOrThrow($$0 -> new IllegalStateException("Invalid SpawnData: " + $$0)));
        }
        $$02.a("SpawnPotentials", (uy)ddo.c.encodeStart((DynamicOps)up.a, this.e).getOrThrow());
        return $$02;
    }

    @Nullable
    public bsr b(dcw $$0, jd $$1) {
        if (this.l == null) {
            ub $$2 = this.a($$0, $$0.E_(), $$1).a();
            if (!$$2.b("id", 8)) {
                return null;
            }
            this.l = bsx.a($$2, $$0, Function.identity());
            if ($$2.f() != 1 || this.l instanceof btp) {
                // empty if block
            }
        }
        return this.l;
    }

    public boolean a(dcw $$0, int $$1) {
        if ($$1 == 1) {
            if ($$0.B) {
                this.d = this.i;
            }
            return true;
        }
        return false;
    }

    protected void a(@Nullable dcw $$0, jd $$1, ddo $$2) {
        this.f = $$2;
    }

    private ddo a(@Nullable dcw $$0, ayw $$1, jd $$2) {
        if (this.f != null) {
            return this.f;
        }
        this.a($$0, $$2, this.e.b($$1).map(bpd.b::b).orElseGet(ddo::new));
        return this.f;
    }

    public abstract void a(dcw var1, jd var2, int var3);

    public double a() {
        return this.g;
    }

    public double b() {
        return this.h;
    }
}

