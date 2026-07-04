/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class doj
extends dfo {
    protected static final MapCodec<lq> c = lt.i.r().comapFlatMap($$0 -> {
        DataResult dataResult;
        if ($$0 instanceof lq) {
            lq $$1 = (lq)$$0;
            dataResult = DataResult.success((Object)$$1);
        } else {
            dataResult = DataResult.error(() -> "Not a SimpleParticleType: " + String.valueOf($$0));
        }
        return dataResult;
    }, $$0 -> $$0).fieldOf("particle_options");
    public static final MapCodec<doj> d = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)c.forGetter($$0 -> $$0.e), doj.u()).apply((Applicative)$$02, doj::new));
    protected final lq e;

    public MapCodec<? extends doj> a() {
        return d;
    }

    protected doj(lq $$0, dtb.d $$1) {
        super($$1);
        this.e = $$0;
    }

    @Override
    public void a(dtc $$0, dcw $$1, jd $$2, ayw $$3) {
        double $$4 = (double)$$2.u() + 0.5;
        double $$5 = (double)$$2.v() + 0.7;
        double $$6 = (double)$$2.w() + 0.5;
        $$1.a(lm.ae, $$4, $$5, $$6, 0.0, 0.0, 0.0);
        $$1.a(this.e, $$4, $$5, $$6, 0.0, 0.0, 0.0);
    }
}

