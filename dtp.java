/*
 * Decompiled with CFR 0.152.
 */
public final class dtp
extends Enum<dtp>
implements azk {
    public static final /* enum */ dtp a = new dtp("head");
    public static final /* enum */ dtp b = new dtp("foot");
    private final String c;
    private static final /* synthetic */ dtp[] d;

    public static dtp[] values() {
        return (dtp[])d.clone();
    }

    public static dtp valueOf(String $$0) {
        return Enum.valueOf(dtp.class, $$0);
    }

    private dtp(String $$0) {
        this.c = $$0;
    }

    public String toString() {
        return this.c;
    }

    @Override
    public String c() {
        return this.c;
    }

    private static /* synthetic */ dtp[] a() {
        return new dtp[]{a, b};
    }

    static {
        d = dtp.a();
    }
}

