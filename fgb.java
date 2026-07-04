/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public final class fgb
extends Enum<fgb>
implements ayr,
azk {
    public static final /* enum */ fgb a = new fgb(0, "false", "options.off");
    public static final /* enum */ fgb b = new fgb(1, "fast", "options.clouds.fast");
    public static final /* enum */ fgb c = new fgb(2, "true", "options.clouds.fancy");
    public static final Codec<fgb> d;
    private final int e;
    private final String f;
    private final String g;
    private static final /* synthetic */ fgb[] h;

    public static fgb[] values() {
        return (fgb[])h.clone();
    }

    public static fgb valueOf(String $$0) {
        return Enum.valueOf(fgb.class, $$0);
    }

    private fgb(int $$0, String $$1, String $$2) {
        this.e = $$0;
        this.f = $$1;
        this.g = $$2;
    }

    @Override
    public String c() {
        return this.f;
    }

    @Override
    public int a() {
        return this.e;
    }

    @Override
    public String b() {
        return this.g;
    }

    private static /* synthetic */ fgb[] e() {
        return new fgb[]{a, b, c};
    }

    static {
        h = fgb.e();
        d = azk.a(fgb::values);
    }
}

