/*
 * Decompiled with CFR 0.152.
 */
public final class ddi
implements duv {
    private final int a;
    private final dtc[] b;

    public ddi(int $$0, dtc[] $$1) {
        this.a = $$0;
        this.b = $$1;
    }

    @Override
    public dtc a(int $$0) {
        int $$1 = $$0 - this.a;
        if ($$1 < 0 || $$1 >= this.b.length) {
            return dga.a.o();
        }
        return this.b[$$1];
    }

    @Override
    public void a(int $$0, dtc $$1) {
        int $$2 = $$0 - this.a;
        if ($$2 < 0 || $$2 >= this.b.length) {
            throw new IllegalArgumentException("Outside of column height: " + $$0);
        }
        this.b[$$2] = $$1;
    }
}

