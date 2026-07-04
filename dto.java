/*
 * Decompiled with CFR 0.152.
 */
public final class dto
extends Enum<dto>
implements azk {
    public static final /* enum */ dto a = new dto("none");
    public static final /* enum */ dto b = new dto("small");
    public static final /* enum */ dto c = new dto("large");
    private final String d;
    private static final /* synthetic */ dto[] e;

    public static dto[] values() {
        return (dto[])e.clone();
    }

    public static dto valueOf(String $$0) {
        return Enum.valueOf(dto.class, $$0);
    }

    private dto(String $$0) {
        this.d = $$0;
    }

    public String toString() {
        return this.d;
    }

    @Override
    public String c() {
        return this.d;
    }

    private static /* synthetic */ dto[] a() {
        return new dto[]{a, b, c};
    }

    static {
        e = dto.a();
    }
}

