/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.util.function.IntFunction;

public final class chr
extends Enum<chr>
implements azk {
    public static final /* enum */ chr a = new chr(0, "white");
    public static final /* enum */ chr b = new chr(1, "creamy");
    public static final /* enum */ chr c = new chr(2, "chestnut");
    public static final /* enum */ chr d = new chr(3, "brown");
    public static final /* enum */ chr e = new chr(4, "black");
    public static final /* enum */ chr f = new chr(5, "gray");
    public static final /* enum */ chr g = new chr(6, "dark_brown");
    public static final Codec<chr> h;
    private static final IntFunction<chr> i;
    private final int j;
    private final String k;
    private static final /* synthetic */ chr[] l;

    public static chr[] values() {
        return (chr[])l.clone();
    }

    public static chr valueOf(String $$0) {
        return Enum.valueOf(chr.class, $$0);
    }

    private chr(int $$0, String $$1) {
        this.j = $$0;
        this.k = $$1;
    }

    public int a() {
        return this.j;
    }

    public static chr a(int $$0) {
        return i.apply($$0);
    }

    @Override
    public String c() {
        return this.k;
    }

    private static /* synthetic */ chr[] b() {
        return new chr[]{a, b, c, d, e, f, g};
    }

    static {
        l = chr.b();
        h = azk.a(chr::values);
        i = axe.a(chr::a, chr.values(), axe.a.b);
    }
}

