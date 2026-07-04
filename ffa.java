/*
 * Decompiled with CFR 0.152.
 */
public final class ffa
extends Enum<ffa> {
    public static final /* enum */ ffa a = new ffa(0, ejh.a);
    public static final /* enum */ ffa b = new ffa(1, ejh.b);
    public static final /* enum */ ffa c = new ffa(2, ejh.c);
    public static final /* enum */ ffa d = new ffa(3, ejh.d);
    private final int e;
    private final wz f;
    private static final /* synthetic */ ffa[] g;

    public static ffa[] values() {
        return (ffa[])g.clone();
    }

    public static ffa valueOf(String $$0) {
        return Enum.valueOf(ffa.class, $$0);
    }

    private ffa(int $$0, akq<ejg> $$1) {
        this.e = $$0;
        this.f = wz.c($$1.a().h("generator"));
    }

    public wz a() {
        return this.f;
    }

    public int b() {
        return this.e;
    }

    private static /* synthetic */ ffa[] c() {
        return new ffa[]{a, b, c, d};
    }

    static {
        g = ffa.c();
    }
}

