/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;

public class li
implements lk {
    private static final Codec<cuq> a = Codec.withAlternative(cuq.c, cuq.a, cuq::new);
    private final ll<li> b;
    private final cuq c;

    public static MapCodec<li> a(ll<li> $$02) {
        return a.xmap($$1 -> new li($$02, (cuq)$$1), $$0 -> $$0.c).fieldOf("item");
    }

    public static yx<? super wk, li> b(ll<li> $$02) {
        return cuq.i.a($$1 -> new li($$02, (cuq)$$1), $$0 -> $$0.c);
    }

    public li(ll<li> $$0, cuq $$1) {
        if ($$1.e()) {
            throw new IllegalArgumentException("Empty stacks are not allowed");
        }
        this.b = $$0;
        this.c = $$1;
    }

    public ll<li> a() {
        return this.b;
    }

    public cuq b() {
        return this.c;
    }
}

