/*
 * Decompiled with CFR 0.152.
 */
public final class eyx
extends Enum<eyx> {
    public static final /* enum */ eyx a = new eyx(-3);
    public static final /* enum */ eyx b = new eyx(-2);
    public static final /* enum */ eyx c = new eyx(-1);
    public static final /* enum */ eyx d = new eyx(0);
    public static final /* enum */ eyx e = new eyx(1);
    public static final /* enum */ eyx f = new eyx(2);
    public static final /* enum */ eyx g = new eyx(3);
    private final int h;
    private static final /* synthetic */ eyx[] i;

    public static eyx[] values() {
        return (eyx[])i.clone();
    }

    public static eyx valueOf(String $$0) {
        return Enum.valueOf(eyx.class, $$0);
    }

    private eyx(int $$0) {
        this.h = $$0;
    }

    public static eyx a(int $$0) {
        for (eyx $$1 : eyx.values()) {
            if ($$1.h != $$0) continue;
            return $$1;
        }
        if ($$0 < eyx.a.h) {
            return a;
        }
        return g;
    }

    public int a() {
        return this.h;
    }

    private static /* synthetic */ eyx[] b() {
        return new eyx[]{a, b, c, d, e, f, g};
    }

    static {
        i = eyx.b();
    }
}

