/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class lq
extends ll<lq>
implements lk {
    private final MapCodec<lq> a = MapCodec.unit(this::e);
    private final yx<wk, lq> b = yx.a(this);

    protected lq(boolean $$0) {
        super($$0);
    }

    public lq e() {
        return this;
    }

    @Override
    public MapCodec<lq> c() {
        return this.a;
    }

    @Override
    public yx<wk, lq> d() {
        return this.b;
    }

    public /* synthetic */ ll a() {
        return this.e();
    }
}

