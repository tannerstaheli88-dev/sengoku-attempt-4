/*
 * Decompiled with CFR 0.152.
 */
public class dzo
implements dyn {
    private static final int d = 48;
    private static final long e = 0xFFFFFFFFFFFFL;
    private static final long f = 25214903917L;
    private static final long g = 11L;
    private long h;
    private final dza i = new dza(this);

    public dzo(long $$0) {
        this.b($$0);
    }

    @Override
    public ayw d() {
        return new dzo(this.g());
    }

    @Override
    public dzl e() {
        return new dyz.a(this.g());
    }

    @Override
    public void b(long $$0) {
        this.h = ($$0 ^ 0x5DEECE66DL) & 0xFFFFFFFFFFFFL;
        this.i.a();
    }

    @Override
    public int c(int $$0) {
        long $$1;
        this.h = $$1 = this.h * 25214903917L + 11L & 0xFFFFFFFFFFFFL;
        return (int)($$1 >> 48 - $$0);
    }

    @Override
    public double k() {
        return this.i.b();
    }
}

