/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class bsn
extends bsr
implements bun {
    private static final Logger d = LogUtils.getLogger();
    private static final int e = 5;
    private static final ajw<Float> f = aka.a(bsn.class, ajy.d);
    private static final ajw<Boolean> g = aka.a(bsn.class, ajy.k);
    private static final ajw<lk> h = aka.a(bsn.class, ajy.l);
    private static final float i = 32.0f;
    private static final float j = 0.5f;
    private static final float k = 3.0f;
    public static final float b = 6.0f;
    public static final float c = 0.5f;
    private cwu l = cwu.a;
    private final Map<bsr, Integer> m = Maps.newHashMap();
    private int n = 600;
    private int o = 20;
    private int p = 20;
    private int q;
    private float r;
    private float s;
    @Nullable
    private btn t;
    @Nullable
    private UUID u;

    public bsn(bsx<? extends bsn> $$0, dcw $$1) {
        super($$0, $$1);
        this.ag = true;
    }

    public bsn(dcw $$0, double $$1, double $$2, double $$3) {
        this((bsx<? extends bsn>)bsx.b, $$0);
        this.a_($$1, $$2, $$3);
    }

    @Override
    protected void a(aka.a $$0) {
        $$0.a(f, Float.valueOf(3.0f));
        $$0.a(g, false);
        $$0.a(h, lf.a(lm.u, -1));
    }

    public void a(float $$0) {
        if (!this.dO().B) {
            this.ar().a(f, Float.valueOf(ayo.a($$0, 0.0f, 32.0f)));
        }
    }

    @Override
    public void i_() {
        double $$0 = this.dt();
        double $$1 = this.dv();
        double $$2 = this.dz();
        super.i_();
        this.a_($$0, $$1, $$2);
    }

    public float g() {
        return this.ar().a(f).floatValue();
    }

    public void a(cwu $$0) {
        this.l = $$0;
        this.t();
    }

    private void t() {
        lk $$0 = this.ao.a(h);
        if ($$0 instanceof lf) {
            lf $$1 = (lf)$$0;
            int $$2 = this.l.equals(cwu.a) ? 0 : this.l.b();
            this.ao.a(h, lf.a($$1.a(), axy.b.e($$2)));
        }
    }

    public void a(brz $$0) {
        this.a(this.l.a($$0));
    }

    public lk h() {
        return this.ar().a(h);
    }

    public void a(lk $$0) {
        this.ar().a(h, $$0);
    }

    protected void a(boolean $$0) {
        this.ar().a(g, $$0);
    }

    public boolean i() {
        return this.ar().a(g);
    }

    public int j() {
        return this.n;
    }

    public void a(int $$0) {
        this.n = $$0;
    }

    @Override
    public void l() {
        block20: {
            float $$1;
            block21: {
                boolean $$13;
                boolean $$02;
                block19: {
                    float $$6;
                    int $$5;
                    super.l();
                    $$02 = this.i();
                    $$1 = this.g();
                    if (!this.dO().B) break block19;
                    if ($$02 && this.ah.h()) {
                        return;
                    }
                    lk $$2 = this.h();
                    if ($$02) {
                        int $$3 = 2;
                        float $$4 = 0.2f;
                    } else {
                        $$5 = ayo.f((float)Math.PI * $$1 * $$1);
                        $$6 = $$1;
                    }
                    for (int $$7 = 0; $$7 < $$5; ++$$7) {
                        float $$8 = this.ah.i() * ((float)Math.PI * 2);
                        float $$9 = ayo.c(this.ah.i()) * $$6;
                        double $$10 = this.dt() + (double)(ayo.b($$8) * $$9);
                        double $$11 = this.dv();
                        double $$12 = this.dz() + (double)(ayo.a($$8) * $$9);
                        if ($$2.a() == lm.u) {
                            if ($$02 && this.ah.h()) {
                                this.dO().b(lf.a(lm.u, -1), $$10, $$11, $$12, 0.0, 0.0, 0.0);
                                continue;
                            }
                            this.dO().b($$2, $$10, $$11, $$12, 0.0, 0.0, 0.0);
                            continue;
                        }
                        if ($$02) {
                            this.dO().b($$2, $$10, $$11, $$12, 0.0, 0.0, 0.0);
                            continue;
                        }
                        this.dO().b($$2, $$10, $$11, $$12, (0.5 - this.ah.j()) * 0.15, 0.01f, (0.5 - this.ah.j()) * 0.15);
                    }
                    break block20;
                }
                if (this.ai >= this.o + this.n) {
                    this.aq();
                    return;
                }
                boolean bl2 = $$13 = this.ai < this.o;
                if ($$02 != $$13) {
                    this.a($$13);
                }
                if ($$13) {
                    return;
                }
                if (this.s != 0.0f) {
                    if (($$1 += this.s) < 0.5f) {
                        this.aq();
                        return;
                    }
                    this.a($$1);
                }
                if (this.ai % 5 != 0) break block20;
                this.m.entrySet().removeIf($$0 -> this.ai >= (Integer)$$0.getValue());
                if (this.l.c()) break block21;
                this.m.clear();
                break block20;
            }
            ArrayList $$14 = Lists.newArrayList();
            if (this.l.e().isPresent()) {
                for (brz $$15 : this.l.e().get().a().a()) {
                    $$14.add(new brz($$15.c(), $$15.a($$0 -> $$0 / 4), $$15.e(), $$15.f(), $$15.g()));
                }
            }
            $$14.addAll(this.l.d());
            List<btn> $$16 = this.dO().a(btn.class, this.cK());
            if ($$16.isEmpty()) break block20;
            for (btn $$17 : $$16) {
                double $$19;
                double $$18;
                double $$20;
                if (this.m.containsKey($$17) || !$$17.fC()) continue;
                if ($$14.stream().noneMatch($$17::c) || !(($$20 = ($$18 = $$17.dt() - this.dt()) * $$18 + ($$19 = $$17.dz() - this.dz()) * $$19) <= (double)($$1 * $$1))) continue;
                this.m.put($$17, this.ai + this.p);
                for (brz $$21 : $$14) {
                    if ($$21.c().a().a()) {
                        $$21.c().a().a(this, this.q(), $$17, $$21.e(), 0.5);
                        continue;
                    }
                    $$17.b(new brz($$21), this);
                }
                if (this.r != 0.0f) {
                    if (($$1 += this.r) < 0.5f) {
                        this.aq();
                        return;
                    }
                    this.a($$1);
                }
                if (this.q == 0) continue;
                this.n += this.q;
                if (this.n > 0) continue;
                this.aq();
                return;
            }
        }
    }

    public float k() {
        return this.r;
    }

    public void b(float $$0) {
        this.r = $$0;
    }

    public float m() {
        return this.s;
    }

    public void c(float $$0) {
        this.s = $$0;
    }

    public int o() {
        return this.q;
    }

    public void b(int $$0) {
        this.q = $$0;
    }

    public int p() {
        return this.o;
    }

    public void c(int $$0) {
        this.o = $$0;
    }

    public void a(@Nullable btn $$0) {
        this.t = $$0;
        this.u = $$0 == null ? null : $$0.cz();
    }

    @Nullable
    public btn q() {
        bsr $$0;
        if (this.t == null && this.u != null && this.dO() instanceof aqu && ($$0 = ((aqu)this.dO()).a(this.u)) instanceof btn) {
            this.t = (btn)$$0;
        }
        return this.t;
    }

    @Override
    protected void a(ub $$02) {
        this.ai = $$02.h("Age");
        this.n = $$02.h("Duration");
        this.o = $$02.h("WaitTime");
        this.p = $$02.h("ReapplicationDelay");
        this.q = $$02.h("DurationOnUse");
        this.r = $$02.j("RadiusOnUse");
        this.s = $$02.j("RadiusPerTick");
        this.a($$02.j("Radius"));
        if ($$02.b("Owner")) {
            this.u = $$02.a("Owner");
        }
        akp<uy> $$1 = this.dQ().a(up.a);
        if ($$02.b("Particle", 10)) {
            lm.bf.parse($$1, (Object)$$02.c("Particle")).resultOrPartial($$0 -> d.warn("Failed to parse area effect cloud particle options: '{}'", $$0)).ifPresent(this::a);
        }
        if ($$02.e("potion_contents")) {
            cwu.b.parse($$1, (Object)$$02.c("potion_contents")).resultOrPartial($$0 -> d.warn("Failed to parse area effect cloud potions: '{}'", $$0)).ifPresent(this::a);
        }
    }

    @Override
    protected void b(ub $$0) {
        $$0.a("Age", this.ai);
        $$0.a("Duration", this.n);
        $$0.a("WaitTime", this.o);
        $$0.a("ReapplicationDelay", this.p);
        $$0.a("DurationOnUse", this.q);
        $$0.a("RadiusOnUse", this.r);
        $$0.a("RadiusPerTick", this.s);
        $$0.a("Radius", this.g());
        akp<uy> $$1 = this.dQ().a(up.a);
        $$0.a("Particle", (uy)lm.bf.encodeStart($$1, (Object)this.h()).getOrThrow());
        if (this.u != null) {
            $$0.a("Owner", this.u);
        }
        if (!this.l.equals(cwu.a)) {
            uy $$2 = (uy)cwu.b.encodeStart($$1, (Object)this.l).getOrThrow();
            $$0.a("potion_contents", $$2);
        }
    }

    @Override
    public void a(ajw<?> $$0) {
        if (f.equals($$0)) {
            this.i_();
        }
        super.a($$0);
    }

    @Override
    public epj j_() {
        return epj.d;
    }

    @Override
    public bsu a(bua $$0) {
        return bsu.b(this.g() * 2.0f, 0.5f);
    }

    @Override
    @Nullable
    public /* synthetic */ bsr s() {
        return this.q();
    }
}

