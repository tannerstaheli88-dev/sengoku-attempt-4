/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class dpp
extends dfm {
    public static final MapCodec<dpp> e = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)Codec.intRange((int)1, (int)1024).fieldOf("max_weight").forGetter($$0 -> $$0.g), (App)dtr.a.fieldOf("block_set_type").forGetter($$0 -> $$0.d), dpp.u()).apply((Applicative)$$02, dpp::new));
    public static final duc f = dts.aT;
    private final int g;

    public MapCodec<dpp> a() {
        return e;
    }

    protected dpp(int $$0, dtr $$1, dtb.d $$2) {
        super($$2, $$1);
        this.k((dtc)((dtc)this.E.b()).a(f, 0));
        this.g = $$0;
    }

    @Override
    protected int b(dcw $$0, jd $$1) {
        int $$2 = Math.min(dpp.a($$0, c.a($$1), bsr.class), this.g);
        if ($$2 > 0) {
            float $$3 = (float)Math.min(this.g, $$2) / (float)this.g;
            return ayo.f($$3 * 15.0f);
        }
        return 0;
    }

    @Override
    protected int g(dtc $$0) {
        return $$0.c(f);
    }

    @Override
    protected dtc a(dtc $$0, int $$1) {
        return (dtc)$$0.a(f, $$1);
    }

    @Override
    protected int b() {
        return 10;
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{f});
    }
}

