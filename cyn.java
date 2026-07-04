/*
 * Decompiled with CFR 0.152.
 */
public final class cyn
extends Enum<cyn>
implements azk {
    public static final /* enum */ cyn a = new cyn("food");
    public static final /* enum */ cyn b = new cyn("blocks");
    public static final /* enum */ cyn c = new cyn("misc");
    public static final azk.a<cyn> d;
    private final String e;
    private static final /* synthetic */ cyn[] f;

    public static cyn[] values() {
        return (cyn[])f.clone();
    }

    public static cyn valueOf(String $$0) {
        return Enum.valueOf(cyn.class, $$0);
    }

    private cyn(String $$0) {
        this.e = $$0;
    }

    @Override
    public String c() {
        return this.e;
    }

    private static /* synthetic */ cyn[] a() {
        return new cyn[]{a, b, c};
    }

    static {
        f = cyn.a();
        d = azk.a(cyn::values);
    }
}

