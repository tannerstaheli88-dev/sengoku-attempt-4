/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Suppliers
 */
import com.google.common.base.Suppliers;
import java.util.function.Supplier;

public final class cwk
extends Enum<cwk>
implements cwi {
    public static final /* enum */ cwk a = new cwk(awe.bO, 59, 2.0f, 0.0f, 15, () -> cyw.a(awn.b));
    public static final /* enum */ cwk b = new cwk(awe.bM, 131, 4.0f, 1.0f, 5, () -> cyw.a(awn.aX));
    public static final /* enum */ cwk c = new cwk(awe.bL, 250, 6.0f, 2.0f, 14, () -> cyw.a(cut.oF));
    public static final /* enum */ cwk d = new cwk(awe.bK, 1561, 8.0f, 3.0f, 10, () -> cyw.a(cut.oz));
    public static final /* enum */ cwk e = new cwk(awe.bN, 32, 12.0f, 0.0f, 22, () -> cyw.a(cut.oJ));
    public static final /* enum */ cwk f = new cwk(awe.bJ, 2031, 9.0f, 4.0f, 15, () -> cyw.a(cut.oK));
    private final awu<dfy> g;
    private final int h;
    private final float i;
    private final float j;
    private final int k;
    private final Supplier<cyw> l;
    private static final /* synthetic */ cwk[] m;

    public static cwk[] values() {
        return (cwk[])m.clone();
    }

    public static cwk valueOf(String $$0) {
        return Enum.valueOf(cwk.class, $$0);
    }

    private cwk(awu<dfy> $$0, int $$1, float $$2, float $$3, int $$4, Supplier<cyw> $$5) {
        this.g = $$0;
        this.h = $$1;
        this.i = $$2;
        this.j = $$3;
        this.k = $$4;
        this.l = Suppliers.memoize($$5::get);
    }

    @Override
    public int a() {
        return this.h;
    }

    @Override
    public float b() {
        return this.i;
    }

    @Override
    public float c() {
        return this.j;
    }

    @Override
    public awu<dfy> d() {
        return this.g;
    }

    @Override
    public int e() {
        return this.k;
    }

    @Override
    public cyw f() {
        return this.l.get();
    }

    private static /* synthetic */ cwk[] m() {
        return new cwk[]{a, b, c, d, e, f};
    }

    static {
        m = cwk.m();
    }
}

