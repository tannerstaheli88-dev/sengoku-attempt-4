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

public class dnu
extends dmz {
    public static final MapCodec<dnu> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)dup.a.fieldOf("wood_type").forGetter(dmz::d), dnu.u()).apply((Applicative)$$0, dnu::new));
    public static final duc b = dts.ba;

    public MapCodec<dnu> a() {
        return a;
    }

    public dnu(dup $$0, dtb.d $$1) {
        super($$0, $$1.a($$0.d()));
        this.k((dtc)((dtc)((dtc)this.E.b()).a(b, 0)).a(f, false));
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        return $$1.a_($$2.e()).e();
    }

    @Override
    public dtc a(cyd $$0) {
        epe $$1 = $$0.q().b_($$0.a());
        return (dtc)((dtc)this.o().a(b, dui.a($$0.i() + 180.0f))).a(f, $$1.a() == epf.c);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$1 == ji.a && !this.a($$0, $$3, $$4)) {
            return dga.a.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    public float g(dtc $$0) {
        return dui.b($$0.c(b));
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(b, $$1.a($$0.c(b), 16));
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        return (dtc)$$0.a(b, $$1.a($$0.c(b), 16));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(b, f);
    }
}

