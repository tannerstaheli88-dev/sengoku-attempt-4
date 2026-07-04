/*
 * Decompiled with CFR 0.152.
 */
public final class dtu
extends Enum<dtu>
implements azk {
    public static final /* enum */ dtu a = new dtu("single");
    public static final /* enum */ dtu b = new dtu("left");
    public static final /* enum */ dtu c = new dtu("right");
    private final String d;
    private static final /* synthetic */ dtu[] e;

    public static dtu[] values() {
        return (dtu[])e.clone();
    }

    public static dtu valueOf(String $$0) {
        return Enum.valueOf(dtu.class, $$0);
    }

    private dtu(String $$0) {
        this.d = $$0;
    }

    @Override
    public String c() {
        return this.d;
    }

    public dtu a() {
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> a;
            case 1 -> c;
            case 2 -> b;
        };
    }

    private static /* synthetic */ dtu[] b() {
        return new dtu[]{a, b, c};
    }

    static {
        e = dtu.b();
    }
}

