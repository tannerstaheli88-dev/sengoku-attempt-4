/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.Validate
 */
import java.util.Objects;
import java.util.function.Predicate;
import org.apache.commons.lang3.Validate;

public abstract class ciz
extends cix {
    protected static final Predicate<bsr> c = $$0 -> $$0 instanceof ciz;
    protected ji d = ji.d;

    protected ciz(bsx<? extends ciz> $$0, dcw $$1) {
        super((bsx<? extends cix>)$$0, $$1);
    }

    protected ciz(bsx<? extends ciz> $$0, dcw $$1, jd $$2) {
        this($$0, $$1);
        this.b = $$2;
    }

    protected void a(ji $$0) {
        Objects.requireNonNull($$0);
        Validate.isTrue((boolean)$$0.o().d());
        this.d = $$0;
        this.t(this.d.e() * 90);
        this.O = this.dE();
        this.p();
    }

    @Override
    protected final void p() {
        if (this.d == null) {
            return;
        }
        ewx $$0 = this.a(this.b, this.d);
        exc $$1 = $$0.f();
        this.o($$1.c, $$1.d, $$1.e);
        this.a($$0);
    }

    protected abstract ewx a(jd var1, ji var2);

    @Override
    public boolean s() {
        if (!this.dO().g(this)) {
            return false;
        }
        boolean $$02 = jd.a(this.B()).allMatch($$0 -> {
            dtc $$1 = this.dO().a_((jd)$$0);
            return $$1.e() || dia.m($$1);
        });
        if (!$$02) {
            return false;
        }
        return this.dO().a((bsr)this, this.cK(), c).isEmpty();
    }

    protected ewx B() {
        return this.cK().a(this.d.m().mul(-0.5f)).h(1.0E-7);
    }

    @Override
    public ji cH() {
        return this.d;
    }

    public abstract void C();

    @Override
    public cjh a(cuq $$0, float $$1) {
        cjh $$2 = new cjh(this.dO(), this.dt() + (double)((float)this.d.j() * 0.15f), this.dv() + (double)$$1, this.dz() + (double)((float)this.d.l() * 0.15f), $$0);
        $$2.v();
        this.dO().b($$2);
        return $$2;
    }

    @Override
    public float a(dmm $$0) {
        if (this.d.o() != ji.a.b) {
            switch ($$0) {
                case c: {
                    this.d = this.d.g();
                    break;
                }
                case d: {
                    this.d = this.d.i();
                    break;
                }
                case b: {
                    this.d = this.d.h();
                    break;
                }
            }
        }
        float $$1 = ayo.g(this.dE());
        return switch ($$0) {
            case dmm.c -> $$1 + 180.0f;
            case dmm.d -> $$1 + 90.0f;
            case dmm.b -> $$1 + 270.0f;
            default -> $$1;
        };
    }

    @Override
    public float a(dkv $$0) {
        return this.a($$0.a(this.d));
    }
}

