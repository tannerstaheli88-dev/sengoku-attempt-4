/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public abstract class fji<E extends a<E>>
extends fih<E> {
    private static final wz a = wz.c("narration.selection.usage");

    public fji(fgo $$0, int $$1, int $$2, int $$3, int $$4) {
        super($$0, $$1, $$2, $$3, $$4);
    }

    @Override
    @Nullable
    public fhw a(fmo $$0) {
        if (this.l() == 0) {
            return null;
        }
        if (this.aO_() && $$0 instanceof fmo.a) {
            fmo.a $$1 = (fmo.a)$$0;
            a $$2 = (a)this.a($$1.b());
            if ($$2 != null) {
                return fhw.a(this, fhw.a($$2));
            }
            return null;
        }
        if (!this.aO_()) {
            a $$3 = (a)this.h();
            if ($$3 == null) {
                $$3 = (a)this.a($$0.a());
            }
            if ($$3 == null) {
                return null;
            }
            return fhw.a(this, fhw.a($$3));
        }
        return null;
    }

    @Override
    public void a(fmi $$0) {
        a $$1 = (a)this.v();
        if ($$1 != null) {
            this.a($$0.a(), $$1);
            $$1.b($$0);
        } else {
            a $$2 = (a)this.h();
            if ($$2 != null) {
                this.a($$0.a(), $$2);
                $$2.b($$0);
            }
        }
        if (this.aO_()) {
            $$0.a(fmh.d, a);
        }
    }

    public static abstract class a<E extends a<E>>
    extends fih.a<E>
    implements fmj {
        public abstract wz a();

        @Override
        public boolean a(double $$0, double $$1, int $$2) {
            return true;
        }

        @Override
        public void b(fmi $$0) {
            $$0.a(fmh.a, this.a());
        }
    }
}

