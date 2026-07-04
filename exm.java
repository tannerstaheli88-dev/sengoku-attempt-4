/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class exm
implements exh {
    protected static final exh a = new exm(false, -1.7976931348623157E308, cuq.l, $$0 -> false, null){

        @Override
        public boolean a(exv $$0, jd $$1, boolean $$2) {
            return $$2;
        }
    };
    private final boolean b;
    private final double c;
    private final cuq d;
    private final Predicate<epe> e;
    @Nullable
    private final bsr f;

    protected exm(boolean $$0, double $$1, cuq $$2, Predicate<epe> $$3, @Nullable bsr $$4) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
    }

    @Deprecated
    protected exm(bsr $$02) {
        this($$02.ca(), $$02.dv(), $$02 instanceof btn ? ((btn)$$02).eT() : cuq.l, $$02 instanceof btn ? ((btn)$$02)::a : $$0 -> false, $$02);
    }

    @Override
    public boolean a(cul $$0) {
        return this.d.a($$0);
    }

    @Override
    public boolean a(epe $$0, epe $$1) {
        return this.e.test($$1) && !$$0.a().a($$1.a());
    }

    @Override
    public boolean b() {
        return this.b;
    }

    @Override
    public boolean a(exv $$0, jd $$1, boolean $$2) {
        return this.c > (double)$$1.v() + $$0.c(ji.a.b) - (double)1.0E-5f;
    }

    @Nullable
    public bsr c() {
        return this.f;
    }
}

