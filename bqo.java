/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.IntFunction;
import javax.annotation.Nullable;

public final class bqo
extends Enum<bqo>
implements azk {
    public static final /* enum */ bqo a = new bqo(0, "peaceful");
    public static final /* enum */ bqo b = new bqo(1, "easy");
    public static final /* enum */ bqo c = new bqo(2, "normal");
    public static final /* enum */ bqo d = new bqo(3, "hard");
    public static final azk.a<bqo> e;
    private static final IntFunction<bqo> f;
    private final int g;
    private final String h;
    private static final /* synthetic */ bqo[] i;

    public static bqo[] values() {
        return (bqo[])i.clone();
    }

    public static bqo valueOf(String $$0) {
        return Enum.valueOf(bqo.class, $$0);
    }

    private bqo(int $$0, String $$1) {
        this.g = $$0;
        this.h = $$1;
    }

    public int a() {
        return this.g;
    }

    public wz b() {
        return wz.c("options.difficulty." + this.h);
    }

    public wz d() {
        return wz.c("options.difficulty." + this.h + ".info");
    }

    public static bqo a(int $$0) {
        return f.apply($$0);
    }

    @Nullable
    public static bqo a(String $$0) {
        return e.a($$0);
    }

    public String e() {
        return this.h;
    }

    @Override
    public String c() {
        return this.h;
    }

    private static /* synthetic */ bqo[] f() {
        return new bqo[]{a, b, c, d};
    }

    static {
        i = bqo.f();
        e = azk.a(bqo::values);
        f = axe.a(bqo::a, bqo.values(), axe.a.b);
    }
}

