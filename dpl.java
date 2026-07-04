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

public class dpl
extends dom
implements dpe {
    public static final MapCodec<dpl> m = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)dtr.a.fieldOf("block_set_type").forGetter(dom::m), (App)dpe.a.e.fieldOf("weathering_state").forGetter(dpl::n), dpl.u()).apply((Applicative)$$0, dpl::new));
    private final dpe.a n;

    public MapCodec<dpl> a() {
        return m;
    }

    protected dpl(dtr $$0, dpe.a $$1, dtb.d $$2) {
        super($$0, $$2);
        this.n = $$1;
    }

    @Override
    protected void b(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        this.a_($$0, $$1, $$2, $$3);
    }

    @Override
    protected boolean d_(dtc $$0) {
        return dpe.c($$0.b()).isPresent();
    }

    public dpe.a n() {
        return this.n;
    }

    @Override
    public /* synthetic */ Enum c() {
        return this.n();
    }
}

