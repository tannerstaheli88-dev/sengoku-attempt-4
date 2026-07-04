/*
 * Decompiled with CFR 0.152.
 */
public final class atn
extends Enum<atn> {
    public static final /* enum */ atn a = new atn("old");
    public static final /* enum */ atn b = new atn("new");
    public static final /* enum */ atn c = new atn("compatible");
    private final wz d;
    private final wz e;
    private static final /* synthetic */ atn[] f;

    public static atn[] values() {
        return (atn[])f.clone();
    }

    public static atn valueOf(String $$0) {
        return Enum.valueOf(atn.class, $$0);
    }

    private atn(String $$0) {
        this.d = wz.c("pack.incompatible." + $$0).a(n.h);
        this.e = wz.c("pack.incompatible.confirm." + $$0);
    }

    public boolean a() {
        return this == c;
    }

    public static atn a(ayg<Integer> $$0, int $$1) {
        if ($$0.b() < $$1) {
            return a;
        }
        if ($$1 < $$0.a()) {
            return b;
        }
        return c;
    }

    public wz b() {
        return this.d;
    }

    public wz c() {
        return this.e;
    }

    private static /* synthetic */ atn[] d() {
        return new atn[]{a, b, c};
    }

    static {
        f = atn.d();
    }
}

