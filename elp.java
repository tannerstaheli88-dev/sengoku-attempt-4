/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.serialization.MapCodec
 */
import com.google.common.collect.Lists;
import com.mojang.serialization.MapCodec;
import java.util.ArrayList;
import java.util.Optional;

public class elp
extends ejr {
    public static final MapCodec<elp> d = elp.a(elp::new);

    public elp(ejr.c $$0) {
        super($$0);
    }

    @Override
    public Optional<ejr.b> a(ejr.a $$0) {
        dmm $$1 = dmm.a($$0.f());
        jd $$2 = this.a($$0, $$1);
        if ($$2.v() < 60) {
            return Optional.empty();
        }
        return Optional.of(new ejr.b($$2, $$3 -> this.a((ekj)$$3, $$2, $$1, $$0)));
    }

    private void a(ekj $$0, jd $$1, dmm $$2, ejr.a $$3) {
        ArrayList $$4 = Lists.newArrayList();
        elo.a($$3.e(), $$1, $$2, $$4, $$3.f());
        $$4.forEach($$0::a);
    }

    @Override
    public eka<?> e() {
        return eka.c;
    }
}

