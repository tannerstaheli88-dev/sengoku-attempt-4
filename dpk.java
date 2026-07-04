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

public class dpk
extends dnt
implements dpe {
    public static final MapCodec<dpk> I = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)dpe.a.e.fieldOf("weathering_state").forGetter(dgz::c), (App)dtc.b.fieldOf("base_state").forGetter($$0 -> $$0.H), dpk.u()).apply((Applicative)$$02, dpk::new));
    private final dpe.a J;

    public MapCodec<dpk> a() {
        return I;
    }

    public dpk(dpe.a $$0, dtc $$1, dtb.d $$2) {
        super($$1, $$2);
        this.J = $$0;
    }

    @Override
    protected void b(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        this.a_($$0, $$1, $$2, $$3);
    }

    @Override
    protected boolean d_(dtc $$0) {
        return dpe.c($$0.b()).isPresent();
    }

    public dpe.a m() {
        return this.J;
    }

    @Override
    public /* synthetic */ Enum c() {
        return this.m();
    }
}

