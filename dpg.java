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

public class dpg
extends die
implements dpe {
    public static final MapCodec<dpg> l = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)dtr.a.fieldOf("block_set_type").forGetter(die::b), (App)dpe.a.e.fieldOf("weathering_state").forGetter(dpg::m), dpg.u()).apply((Applicative)$$0, dpg::new));
    private final dpe.a m;

    public MapCodec<dpg> a() {
        return l;
    }

    protected dpg(dtr $$0, dpe.a $$1, dtb.d $$2) {
        super($$0, $$2);
        this.m = $$1;
    }

    @Override
    protected void b(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        if ($$0.c(die.f) == dty.b) {
            this.a_($$0, $$1, $$2, $$3);
        }
    }

    @Override
    protected boolean d_(dtc $$0) {
        return dpe.c($$0.b()).isPresent();
    }

    public dpe.a m() {
        return this.m;
    }

    @Override
    public /* synthetic */ Enum c() {
        return this.m();
    }
}

