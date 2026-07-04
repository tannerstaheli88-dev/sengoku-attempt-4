/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dgr
extends dfy {
    public static final MapCodec<dgr> a = dgr.b(dgr::new);
    private static final wz b = wz.c("container.cartography_table");

    public MapCodec<dgr> a() {
        return a;
    }

    protected dgr(dtb.d $$0) {
        super($$0);
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        if ($$1.B) {
            return bqr.a;
        }
        $$3.a($$0.b($$1, $$2));
        $$3.a(avz.aw);
        return bqr.c;
    }

    @Override
    @Nullable
    protected bqv b(dtc $$0, dcw $$1, jd $$22) {
        return new brb(($$2, $$3, $$4) -> new cqb($$2, $$3, cqg.a($$1, $$22)), b);
    }
}

