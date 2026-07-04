/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;

public class ema
extends ejr {
    public static final MapCodec<ema> d = RecordCodecBuilder.mapCodec($$02 -> $$02.group(ema.a($$02), (App)ehx.c.fieldOf("height").forGetter($$0 -> $$0.e)).apply((Applicative)$$02, ema::new));
    public final ehx e;

    public ema(ejr.c $$0, ehx $$1) {
        super($$0);
        this.e = $$1;
    }

    @Override
    public Optional<ejr.b> a(ejr.a $$0) {
        dzx $$1 = $$0.f();
        int $$2 = $$0.h().d() + $$1.a(16);
        int $$32 = $$0.h().e() + $$1.a(16);
        int $$4 = $$0.b().f();
        dzv $$5 = new dzv($$0.b(), $$0.i());
        int $$6 = this.e.a($$1, $$5);
        ddi $$7 = $$0.b().a($$2, $$32, $$0.i(), $$0.d());
        jd.a $$8 = new jd.a($$2, $$6, $$32);
        while ($$6 > $$4) {
            dtc $$9 = $$7.a($$6);
            dtc $$10 = $$7.a(--$$6);
            if (!$$9.i() || !$$10.a(dga.dW) && !$$10.d(dcl.a, $$8.q($$6), ji.b)) continue;
            break;
        }
        if ($$6 <= $$4) {
            return Optional.empty();
        }
        jd $$11 = new jd($$2, $$6, $$32);
        return Optional.of(new ejr.b($$11, $$3 -> elz.a($$0.e(), $$3, $$1, $$11)));
    }

    @Override
    public eka<?> e() {
        return eka.i;
    }
}

