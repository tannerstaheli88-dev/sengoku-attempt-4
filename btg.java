/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.util.function.IntFunction;

public final class btg
extends Enum<btg>
implements ayr,
azk {
    public static final /* enum */ btg a = new btg(0, "left", "options.mainHand.left");
    public static final /* enum */ btg b = new btg(1, "right", "options.mainHand.right");
    public static final Codec<btg> c;
    public static final IntFunction<btg> d;
    private final int e;
    private final String f;
    private final String g;
    private static final /* synthetic */ btg[] h;

    public static btg[] values() {
        return (btg[])h.clone();
    }

    public static btg valueOf(String $$0) {
        return Enum.valueOf(btg.class, $$0);
    }

    private btg(int $$0, String $$1, String $$2) {
        this.e = $$0;
        this.f = $$1;
        this.g = $$2;
    }

    public btg e() {
        if (this == a) {
            return b;
        }
        return a;
    }

    @Override
    public int a() {
        return this.e;
    }

    @Override
    public String b() {
        return this.g;
    }

    @Override
    public String c() {
        return this.f;
    }

    private static /* synthetic */ btg[] f() {
        return new btg[]{a, b};
    }

    static {
        h = btg.f();
        c = azk.a(btg::values);
        d = axe.a(btg::a, btg.values(), axe.a.a);
    }
}

