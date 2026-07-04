/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  io.netty.buffer.ByteBuf
 */
import com.mojang.serialization.MapCodec;
import io.netty.buffer.ByteBuf;

public class lf
implements lk {
    private final ll<lf> a;
    private final int b;

    public static MapCodec<lf> a(ll<lf> $$02) {
        return axw.i.xmap($$1 -> new lf($$02, (int)$$1), $$0 -> $$0.b).fieldOf("color");
    }

    public static yx<? super ByteBuf, lf> b(ll<lf> $$02) {
        return yv.f.a($$1 -> new lf($$02, (int)$$1), $$0 -> $$0.b);
    }

    private lf(ll<lf> $$0, int $$1) {
        this.a = $$0;
        this.b = $$1;
    }

    public ll<lf> a() {
        return this.a;
    }

    public float b() {
        return (float)axy.b.b(this.b) / 255.0f;
    }

    public float c() {
        return (float)axy.b.c(this.b) / 255.0f;
    }

    public float d() {
        return (float)axy.b.d(this.b) / 255.0f;
    }

    public float e() {
        return (float)axy.b.a(this.b) / 255.0f;
    }

    public static lf a(ll<lf> $$0, int $$1) {
        return new lf($$0, $$1);
    }

    public static lf a(ll<lf> $$0, float $$1, float $$2, float $$3) {
        return lf.a($$0, axy.b.a(1.0f, $$1, $$2, $$3));
    }
}

