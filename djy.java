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

public class djy
extends djx {
    public static final MapCodec<djy> b = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)lt.e.r().fieldOf("host").forGetter(djx::b), djy.u()).apply((Applicative)$$0, djy::new));

    public MapCodec<djy> a() {
        return b;
    }

    public djy(dfy $$0, dtb.d $$1) {
        super($$0, $$1);
        this.k((dtc)this.o().a(dml.i, ji.a.b));
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        return dml.b($$0, $$1);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{dml.i});
    }

    @Override
    public dtc a(cyd $$0) {
        return (dtc)this.o().a(dml.i, $$0.k().o());
    }
}

