/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public final class eil
extends Enum<eil>
implements azk {
    public static final /* enum */ eil a = new eil(ji.b, 1, "ceiling");
    public static final /* enum */ eil b = new eil(ji.a, -1, "floor");
    public static final Codec<eil> c;
    private final ji d;
    private final int e;
    private final String f;
    private static final /* synthetic */ eil[] g;

    public static eil[] values() {
        return (eil[])g.clone();
    }

    public static eil valueOf(String $$0) {
        return Enum.valueOf(eil.class, $$0);
    }

    private eil(ji $$0, int $$1, String $$2) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
    }

    public ji a() {
        return this.d;
    }

    public int b() {
        return this.e;
    }

    @Override
    public String c() {
        return this.f;
    }

    private static /* synthetic */ eil[] d() {
        return new eil[]{a, b};
    }

    static {
        g = eil.d();
        c = azk.a(eil::values);
    }
}

