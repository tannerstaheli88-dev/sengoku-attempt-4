/*
 * Decompiled with CFR 0.152.
 */
public final class duh
extends Enum<duh>
implements azk {
    public static final /* enum */ duh a = new duh("up");
    public static final /* enum */ duh b = new duh("side");
    public static final /* enum */ duh c = new duh("none");
    private final String d;
    private static final /* synthetic */ duh[] e;

    public static duh[] values() {
        return (duh[])e.clone();
    }

    public static duh valueOf(String $$0) {
        return Enum.valueOf(duh.class, $$0);
    }

    private duh(String $$0) {
        this.d = $$0;
    }

    public String toString() {
        return this.c();
    }

    @Override
    public String c() {
        return this.d;
    }

    public boolean a() {
        return this != c;
    }

    private static /* synthetic */ duh[] b() {
        return new duh[]{a, b, c};
    }

    static {
        e = duh.b();
    }
}

