/*
 * Decompiled with CFR 0.152.
 */
public final class fom
extends Enum<fom> {
    public static final /* enum */ fom a = new fom(akr.b("advancements/box_obtained"), akr.b("advancements/task_frame_obtained"), akr.b("advancements/challenge_frame_obtained"), akr.b("advancements/goal_frame_obtained"));
    public static final /* enum */ fom b = new fom(akr.b("advancements/box_unobtained"), akr.b("advancements/task_frame_unobtained"), akr.b("advancements/challenge_frame_unobtained"), akr.b("advancements/goal_frame_unobtained"));
    private final akr c;
    private final akr d;
    private final akr e;
    private final akr f;
    private static final /* synthetic */ fom[] g;

    public static fom[] values() {
        return (fom[])g.clone();
    }

    public static fom valueOf(String $$0) {
        return Enum.valueOf(fom.class, $$0);
    }

    private fom(akr $$0, akr $$1, akr $$2, akr $$3) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
    }

    public akr a() {
        return this.c;
    }

    public akr a(am $$0) {
        return switch ($$0) {
            default -> throw new MatchException(null, null);
            case am.a -> this.d;
            case am.b -> this.e;
            case am.c -> this.f;
        };
    }

    private static /* synthetic */ fom[] b() {
        return new fom[]{a, b};
    }

    static {
        g = fom.b();
    }
}

