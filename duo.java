/*
 * Decompiled with CFR 0.152.
 */
public final class duo
extends Enum<duo>
implements azk {
    public static final /* enum */ duo a = new duo("none");
    public static final /* enum */ duo b = new duo("low");
    public static final /* enum */ duo c = new duo("tall");
    private final String d;
    private static final /* synthetic */ duo[] e;

    public static duo[] values() {
        return (duo[])e.clone();
    }

    public static duo valueOf(String $$0) {
        return Enum.valueOf(duo.class, $$0);
    }

    private duo(String $$0) {
        this.d = $$0;
    }

    public String toString() {
        return this.c();
    }

    @Override
    public String c() {
        return this.d;
    }

    private static /* synthetic */ duo[] a() {
        return new duo[]{a, b, c};
    }

    static {
        e = duo.a();
    }
}

