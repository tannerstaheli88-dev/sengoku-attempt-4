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

public class dho
extends dfg {
    public static final MapCodec<dho> b = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)dhn.a.forGetter($$0 -> $$0.c), dho.u()).apply((Applicative)$$02, dho::new));
    private final dfy c;

    public MapCodec<dho> a() {
        return b;
    }

    protected dho(dfy $$0, dtb.d $$1) {
        super($$1);
        this.c = $$0;
    }

    @Override
    protected void b(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        this.a($$0, (dcx)$$1, $$2);
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        if (!dho.e($$0, $$1, $$2)) {
            $$1.a($$2, (dtc)this.c.o().a(d, false), 2);
        }
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$1 == ji.a && !$$0.a($$3, $$4)) {
            return dga.a.o();
        }
        this.a($$0, $$3, $$4);
        if ($$0.c(d).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }
}

