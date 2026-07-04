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

public class dlw
extends dfm {
    public static final MapCodec<dlw> e = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)dtr.a.fieldOf("block_set_type").forGetter($$0 -> $$0.d), dlw.u()).apply((Applicative)$$02, dlw::new));
    public static final dtt f = dts.w;

    public MapCodec<dlw> a() {
        return e;
    }

    protected dlw(dtr $$0, dtb.d $$1) {
        super($$1, $$0);
        this.k((dtc)((dtc)this.E.b()).a(f, false));
    }

    @Override
    protected int g(dtc $$0) {
        return $$0.c(f) != false ? 15 : 0;
    }

    @Override
    protected dtc a(dtc $$0, int $$1) {
        return (dtc)$$0.a(f, $$1 > 0);
    }

    @Override
    protected int b(dcw $$0, jd $$1) {
        Class<bsr> $$2 = switch (this.d.f()) {
            default -> throw new MatchException(null, null);
            case dtr.a.a -> bsr.class;
            case dtr.a.b -> btn.class;
        };
        return dlw.a($$0, c.a($$1), $$2) > 0 ? 15 : 0;
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{f});
    }
}

