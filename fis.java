/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.List;
import javax.annotation.Nullable;

public abstract class fis<E extends a<E>>
extends fih<E> {
    public fis(fgo $$0, int $$1, int $$2, int $$3, int $$4) {
        super($$0, $$1, $$2, $$3, $$4);
    }

    @Override
    @Nullable
    public fhw a(fmo $$02) {
        if (this.l() == 0) {
            return null;
        }
        if ($$02 instanceof fmo.a) {
            fhw $$6;
            fmo.a $$1 = (fmo.a)$$02;
            a $$2 = (a)this.j();
            if ($$1.b().a() == fmp.a && $$2 != null) {
                return fhw.a(this, $$2.a($$02));
            }
            int $$3 = -1;
            fmq $$4 = $$1.b();
            if ($$2 != null) {
                $$3 = $$2.aK_().indexOf($$2.aN_());
            }
            if ($$3 == -1) {
                switch ($$4) {
                    case c: {
                        $$3 = Integer.MAX_VALUE;
                        $$4 = fmq.b;
                        break;
                    }
                    case d: {
                        $$3 = 0;
                        $$4 = fmq.b;
                        break;
                    }
                    default: {
                        $$3 = 0;
                    }
                }
            }
            a $$5 = $$2;
            do {
                if (($$5 = this.a($$4, $$0 -> !$$0.aK_().isEmpty(), $$5)) != null) continue;
                return null;
            } while (($$6 = $$5.a($$1, $$3)) == null);
            return fhw.a(this, $$6);
        }
        return super.a($$02);
    }

    @Override
    public void a(@Nullable fki $$0) {
        if (this.j() == $$0) {
            return;
        }
        super.a($$0);
        if ($$0 == null) {
            this.a(null);
        }
    }

    @Override
    public fmg.a u() {
        if (this.aO_()) {
            return fmg.a.c;
        }
        return super.u();
    }

    @Override
    protected boolean e(int $$0) {
        return false;
    }

    @Override
    public void a(fmi $$0) {
        a $$1 = (a)this.v();
        if ($$1 != null) {
            $$1.a($$0.a());
            this.a($$0, $$1);
        } else {
            a $$2 = (a)this.j();
            if ($$2 != null) {
                $$2.a($$0.a());
                this.a($$0, $$2);
            }
        }
        $$0.a(fmh.d, (wz)wz.c("narration.component_list.usage"));
    }

    public static abstract class a<E extends a<E>>
    extends fih.a<E>
    implements fkh {
        @Nullable
        private fki a;
        @Nullable
        private fmg b;
        private boolean c;

        @Override
        public boolean aM_() {
            return this.c;
        }

        @Override
        public void b_(boolean $$0) {
            this.c = $$0;
        }

        @Override
        public boolean a(double $$0, double $$1, int $$2) {
            return fkh.super.a($$0, $$1, $$2);
        }

        @Override
        public void a(@Nullable fki $$0) {
            if (this.a != null) {
                this.a.a(false);
            }
            if ($$0 != null) {
                $$0.a(true);
            }
            this.a = $$0;
        }

        @Override
        @Nullable
        public fki aN_() {
            return this.a;
        }

        @Nullable
        public fhw a(fmo $$0, int $$1) {
            if (this.aK_().isEmpty()) {
                return null;
            }
            fhw $$2 = this.aK_().get(Math.min($$1, this.aK_().size() - 1)).a($$0);
            return fhw.a(this, $$2);
        }

        @Override
        @Nullable
        public fhw a(fmo $$0) {
            if ($$0 instanceof fmo.a) {
                int $$3;
                int $$2;
                fmo.a $$1 = (fmo.a)$$0;
                switch ($$1.b()) {
                    default: {
                        throw new MatchException(null, null);
                    }
                    case a: 
                    case b: {
                        int n2 = 0;
                        break;
                    }
                    case c: {
                        int n2 = -1;
                        break;
                    }
                    case d: {
                        int n2 = $$2 = 1;
                    }
                }
                if ($$2 == 0) {
                    return null;
                }
                for (int $$4 = $$3 = ayo.a($$2 + this.aK_().indexOf(this.aN_()), 0, this.aK_().size() - 1); $$4 >= 0 && $$4 < this.aK_().size(); $$4 += $$2) {
                    fki $$5 = this.aK_().get($$4);
                    fhw $$6 = $$5.a($$0);
                    if ($$6 == null) continue;
                    return fhw.a(this, $$6);
                }
            }
            return fkh.super.a($$0);
        }

        public abstract List<? extends fmg> b();

        void a(fmi $$0) {
            List<fmg> $$1 = this.b();
            fod.b $$2 = fod.a($$1, this.b);
            if ($$2 != null) {
                if ($$2.c.a()) {
                    this.b = $$2.a;
                }
                if ($$1.size() > 1) {
                    $$0.a(fmh.b, (wz)wz.a("narrator.position.object_list", $$2.b + 1, $$1.size()));
                    if ($$2.c == fmg.a.c) {
                        $$0.a(fmh.d, (wz)wz.c("narration.component_list.usage"));
                    }
                }
                $$2.a.b($$0.a());
            }
        }
    }
}

