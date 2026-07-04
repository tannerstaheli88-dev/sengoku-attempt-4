/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  org.jetbrains.annotations.Contract
 */
import java.util.function.IntFunction;
import javax.annotation.Nullable;
import org.jetbrains.annotations.Contract;

public final class dct
extends Enum<dct>
implements azk {
    public static final /* enum */ dct a = new dct(0, "survival");
    public static final /* enum */ dct b = new dct(1, "creative");
    public static final /* enum */ dct c = new dct(2, "adventure");
    public static final /* enum */ dct d = new dct(3, "spectator");
    public static final dct e;
    public static final azk.a<dct> f;
    private static final IntFunction<dct> g;
    private static final int h = -1;
    private final int i;
    private final String j;
    private final wz k;
    private final wz l;
    private static final /* synthetic */ dct[] m;

    public static dct[] values() {
        return (dct[])m.clone();
    }

    public static dct valueOf(String $$0) {
        return Enum.valueOf(dct.class, $$0);
    }

    private dct(int $$0, String $$1) {
        this.i = $$0;
        this.j = $$1;
        this.k = wz.c("selectWorld.gameMode." + $$1);
        this.l = wz.c("gameMode." + $$1);
    }

    public int a() {
        return this.i;
    }

    public String b() {
        return this.j;
    }

    @Override
    public String c() {
        return this.j;
    }

    public wz d() {
        return this.l;
    }

    public wz e() {
        return this.k;
    }

    public void a(cmu $$0) {
        if (this == b) {
            $$0.c = true;
            $$0.d = true;
            $$0.a = true;
        } else if (this == d) {
            $$0.c = true;
            $$0.d = false;
            $$0.a = true;
            $$0.b = true;
        } else {
            $$0.c = false;
            $$0.d = false;
            $$0.a = false;
            $$0.b = false;
        }
        $$0.e = !this.f();
    }

    public boolean f() {
        return this == c || this == d;
    }

    public boolean g() {
        return this == b;
    }

    public boolean h() {
        return this == a || this == c;
    }

    public static dct a(int $$0) {
        return g.apply($$0);
    }

    public static dct a(String $$0) {
        return dct.a($$0, a);
    }

    @Nullable
    @Contract(value="_,!null->!null;_,null->_")
    public static dct a(String $$0, @Nullable dct $$1) {
        dct $$2 = f.a($$0);
        return $$2 != null ? $$2 : $$1;
    }

    public static int a(@Nullable dct $$0) {
        return $$0 != null ? $$0.i : -1;
    }

    @Nullable
    public static dct b(int $$0) {
        if ($$0 == -1) {
            return null;
        }
        return dct.a($$0);
    }

    private static /* synthetic */ dct[] i() {
        return new dct[]{a, b, c, d};
    }

    static {
        m = dct.i();
        e = a;
        f = azk.a(dct::values);
        g = axe.a(dct::a, dct.values(), axe.a.a);
    }
}

