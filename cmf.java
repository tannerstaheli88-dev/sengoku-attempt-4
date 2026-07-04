/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import java.util.ArrayList;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public abstract class cmf
extends bsl
implements cmi,
cmj,
dbt {
    private static final ajw<Integer> ce = aka.a(cmf.class, ajy.b);
    private static final Logger cf = LogUtils.getLogger();
    public static final int cc = 300;
    private static final int cg = 8;
    @Nullable
    private cmx ch;
    @Nullable
    protected dbv cd;
    private final bra ci = new bra(8);

    public cmf(bsx<? extends cmf> $$0, dcw $$1) {
        super((bsx<? extends bsl>)$$0, $$1);
        this.a(epv.n, 16.0f);
        this.a(epv.o, -1.0f);
    }

    @Override
    public buh a(ddl $$0, bqp $$1, btr $$2, @Nullable buh $$3) {
        if ($$3 == null) {
            $$3 = new bsl.a(false);
        }
        return super.a($$0, $$1, $$2, $$3);
    }

    public int s() {
        return this.ao.a(ce);
    }

    public void s(int $$0) {
        this.ao.a(ce, $$0);
    }

    @Override
    public int t() {
        return 0;
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(ce, 0);
    }

    @Override
    public void a(@Nullable cmx $$0) {
        this.ch = $$0;
    }

    @Override
    @Nullable
    public cmx gk() {
        return this.ch;
    }

    public boolean gl() {
        return this.ch != null;
    }

    @Override
    public dbv gm() {
        if (this.dO().B) {
            throw new IllegalStateException("Cannot load Villager offers on the client");
        }
        if (this.cd == null) {
            this.cd = new dbv();
            this.gr();
        }
        return this.cd;
    }

    @Override
    public void a(@Nullable dbv $$0) {
    }

    @Override
    public void t(int $$0) {
    }

    @Override
    public void a(dbu $$0) {
        $$0.l();
        this.bQ = -this.R();
        this.b($$0);
        if (this.ch instanceof aqv) {
            an.t.a((aqv)this.ch, this, $$0.f());
        }
    }

    protected abstract void b(dbu var1);

    @Override
    public boolean gn() {
        return true;
    }

    @Override
    public void n(cuq $$0) {
        if (!this.dO().B && this.bQ > -this.R() + 20) {
            this.bQ = -this.R();
            this.b(this.x(!$$0.e()));
        }
    }

    @Override
    public avo go() {
        return avp.AY;
    }

    protected avo x(boolean $$0) {
        return $$0 ? avp.AY : avp.AW;
    }

    public void gp() {
        this.b(avp.AT);
    }

    @Override
    public void b(ub $$0) {
        dbv $$1;
        super.b($$0);
        if (!this.dO().B && !($$1 = this.gm()).isEmpty()) {
            $$0.a("Offers", (uy)dbv.a.encodeStart(this.dQ().a(up.a), (Object)$$1).getOrThrow());
        }
        this.b($$0, this.dQ());
    }

    @Override
    public void a(ub $$02) {
        super.a($$02);
        if ($$02.e("Offers")) {
            dbv.a.parse(this.dQ().a(up.a), (Object)$$02.c("Offers")).resultOrPartial(ad.a("Failed to load offers: ", arg_0 -> ((Logger)cf).warn(arg_0))).ifPresent($$0 -> {
                this.cd = $$0;
            });
        }
        this.a($$02, this.dQ());
    }

    @Override
    @Nullable
    public bsr a(eqc $$0) {
        this.gq();
        return super.a($$0);
    }

    protected void gq() {
        this.a((cmx)null);
    }

    @Override
    public void a(brk $$0) {
        super.a($$0);
        this.gq();
    }

    protected void a(lk $$0) {
        for (int $$1 = 0; $$1 < 5; ++$$1) {
            double $$2 = this.ah.k() * 0.02;
            double $$3 = this.ah.k() * 0.02;
            double $$4 = this.ah.k() * 0.02;
            this.dO().a($$0, this.d(1.0), this.dw() + 1.0, this.g(1.0), $$2, $$3, $$4);
        }
    }

    @Override
    public boolean y() {
        return false;
    }

    @Override
    public bra x() {
        return this.ci;
    }

    @Override
    public bug a_(int $$0) {
        int $$1 = $$0 - 300;
        if ($$1 >= 0 && $$1 < this.ci.b()) {
            return bug.a(this.ci, $$1);
        }
        return super.a_($$0);
    }

    protected abstract void gr();

    protected void a(dbv $$0, cmo.g[] $$1, int $$2) {
        ArrayList $$3 = Lists.newArrayList((Object[])$$1);
        int $$4 = 0;
        while ($$4 < $$2 && !$$3.isEmpty()) {
            dbu $$5 = ((cmo.g)$$3.remove(this.ah.a($$3.size()))).a(this, this.ah);
            if ($$5 == null) continue;
            $$0.add($$5);
            ++$$4;
        }
    }

    @Override
    public exc s(float $$0) {
        float $$1 = ayo.i($$0, this.aZ, this.aY) * ((float)Math.PI / 180);
        exc $$2 = new exc(0.0, this.cK().c() - 1.0, 0.2);
        return this.m($$0).e($$2.b(-$$1));
    }

    @Override
    public boolean gs() {
        return this.dO().B;
    }
}

