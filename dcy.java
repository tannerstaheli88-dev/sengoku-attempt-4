/*
 * Decompiled with CFR 0.152.
 */
public interface dcy {
    public int J_();

    public int I_();

    default public int am() {
        return this.I_() + this.J_();
    }

    default public int an() {
        return this.ap() - this.ao();
    }

    default public int ao() {
        return kf.a(this.I_());
    }

    default public int ap() {
        return kf.a(this.am() - 1) + 1;
    }

    default public boolean s(jd $$0) {
        return this.d($$0.v());
    }

    default public boolean d(int $$0) {
        return $$0 < this.I_() || $$0 >= this.am();
    }

    default public int e(int $$0) {
        return this.f(kf.a($$0));
    }

    default public int f(int $$0) {
        return $$0 - this.ao();
    }

    default public int g(int $$0) {
        return $$0 + this.ao();
    }

    public static dcy e(final int $$0, final int $$1) {
        return new dcy(){

            @Override
            public int J_() {
                return $$1;
            }

            @Override
            public int I_() {
                return $$0;
            }
        };
    }
}

