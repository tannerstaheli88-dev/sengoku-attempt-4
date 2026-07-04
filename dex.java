/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import javax.annotation.Nullable;

public class dex
extends dew
implements dna {
    public static final MapCodec<dex> b = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)Codec.FLOAT.fieldOf("height").forGetter($$0 -> Float.valueOf($$0.k)), (App)Codec.FLOAT.fieldOf("aabb_offset").forGetter($$0 -> Float.valueOf($$0.l)), dex.u()).apply((Applicative)$$02, dex::new));
    public static final dtt c = dts.C;
    public static final dtw d = dts.P;
    private final float k;
    private final float l;
    protected final exv e;
    protected final exv f;
    protected final exv g;
    protected final exv h;
    protected final exv i;
    protected final exv j;

    public MapCodec<dex> a() {
        return b;
    }

    public dex(float $$0, float $$1, dtb.d $$2) {
        super($$2);
        this.k((dtc)((dtc)this.o().a(c, false)).a(d, ji.b));
        this.i = dfy.a($$1, 0.0, $$1, 16.0f - $$1, $$0, 16.0f - $$1);
        this.j = dfy.a($$1, 16.0f - $$0, $$1, 16.0f - $$1, 16.0, 16.0f - $$1);
        this.e = dfy.a($$1, $$1, 16.0f - $$0, 16.0f - $$1, 16.0f - $$1, 16.0);
        this.f = dfy.a($$1, $$1, 0.0, 16.0f - $$1, 16.0f - $$1, $$0);
        this.g = dfy.a(0.0, $$1, $$1, $$0, 16.0f - $$1, 16.0f - $$1);
        this.h = dfy.a(16.0f - $$0, $$1, $$1, 16.0, 16.0f - $$1, 16.0f - $$1);
        this.k = $$0;
        this.l = $$1;
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        ji $$4 = $$0.c(d);
        switch ($$4) {
            case c: {
                return this.e;
            }
            case d: {
                return this.f;
            }
            case f: {
                return this.g;
            }
            case e: {
                return this.h;
            }
            case a: {
                return this.j;
            }
        }
        return this.i;
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        ji $$3 = $$0.c(d);
        jd $$4 = $$2.a($$3.g());
        return $$1.a_($$4).d($$1, $$4, $$3);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(c).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        if ($$1 == $$0.c(d).g() && !$$0.a($$3, $$4)) {
            return dga.a.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        dcw $$1 = $$0.q();
        jd $$2 = $$0.a();
        return (dtc)((dtc)this.o().a(c, $$1.b_($$2).a() == epf.c)).a(d, $$0.k());
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(d, $$1.a($$0.c(d)));
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        return $$0.a($$1.a($$0.c(d)));
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(c).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(c, d);
    }
}

