/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public final class btq
extends Enum<btq>
implements azk {
    public static final /* enum */ btq a = new btq("monster", 70, false, false, 128);
    public static final /* enum */ btq b = new btq("creature", 10, true, true, 128);
    public static final /* enum */ btq c = new btq("ambient", 15, true, false, 128);
    public static final /* enum */ btq d = new btq("axolotls", 5, true, false, 128);
    public static final /* enum */ btq e = new btq("underground_water_creature", 5, true, false, 128);
    public static final /* enum */ btq f = new btq("water_creature", 5, true, false, 128);
    public static final /* enum */ btq g = new btq("water_ambient", 20, true, false, 64);
    public static final /* enum */ btq h = new btq("misc", -1, true, true, 128);
    public static final Codec<btq> i;
    private final int j;
    private final boolean k;
    private final boolean l;
    private final String m;
    private final int n = 32;
    private final int o;
    private static final /* synthetic */ btq[] p;

    public static btq[] values() {
        return (btq[])p.clone();
    }

    public static btq valueOf(String $$0) {
        return Enum.valueOf(btq.class, $$0);
    }

    private btq(String $$0, int $$1, boolean $$2, boolean $$3, int $$4) {
        this.m = $$0;
        this.j = $$1;
        this.k = $$2;
        this.l = $$3;
        this.o = $$4;
    }

    public String a() {
        return this.m;
    }

    @Override
    public String c() {
        return this.m;
    }

    public int b() {
        return this.j;
    }

    public boolean d() {
        return this.k;
    }

    public boolean e() {
        return this.l;
    }

    public int f() {
        return this.o;
    }

    public int g() {
        return 32;
    }

    private static /* synthetic */ btq[] h() {
        return new btq[]{a, b, c, d, e, f, g, h};
    }

    static {
        p = btq.h();
        i = azk.a(btq::values);
    }
}

