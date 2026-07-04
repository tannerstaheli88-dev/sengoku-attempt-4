/*
 * Decompiled with CFR 0.152.
 */
public final class duk
extends Enum<duk>
implements azk {
    public static final /* enum */ duk a = new duk("top");
    public static final /* enum */ duk b = new duk("bottom");
    public static final /* enum */ duk c = new duk("double");
    private final String d;
    private static final /* synthetic */ duk[] e;

    public static duk[] values() {
        return (duk[])e.clone();
    }

    public static duk valueOf(String $$0) {
        return Enum.valueOf(duk.class, $$0);
    }

    private duk(String $$0) {
        this.d = $$0;
    }

    public String toString() {
        return this.d;
    }

    @Override
    public String c() {
        return this.d;
    }

    private static /* synthetic */ duk[] a() {
        return new duk[]{a, b, c};
    }

    static {
        e = duk.a();
    }
}

