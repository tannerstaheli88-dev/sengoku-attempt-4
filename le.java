/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;

public class le
implements lk {
    private static final Codec<dtc> a = Codec.withAlternative(dtc.b, lt.e.r(), dfy::o);
    private final ll<le> b;
    private final dtc c;

    public static MapCodec<le> a(ll<le> $$02) {
        return a.xmap($$1 -> new le($$02, (dtc)$$1), $$0 -> $$0.c).fieldOf("block_state");
    }

    public static yx<? super wk, le> b(ll<le> $$02) {
        return yv.a(dfy.q).a($$1 -> new le($$02, (dtc)$$1), $$0 -> $$0.c);
    }

    public le(ll<le> $$0, dtc $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    public ll<le> a() {
        return this.b;
    }

    public dtc b() {
        return this.c;
    }
}

