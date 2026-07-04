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

public class dpu
extends dgp
implements cts {
    public static final MapCodec<dpu> c = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)cti.q.fieldOf("color").forGetter(dpu::b), dpu.u()).apply((Applicative)$$0, dpu::new));
    private final cti d;

    public MapCodec<dpu> a() {
        return c;
    }

    protected dpu(cti $$0, dtb.d $$1) {
        super($$1);
        this.d = $$0;
    }

    public cti b() {
        return this.d;
    }

    @Override
    public bsy m() {
        return bsy.g;
    }

    @Override
    public jm<avo> n() {
        return avp.og;
    }
}

