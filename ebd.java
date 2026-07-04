/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.serialization.Codec
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import java.util.function.Function;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class ebd
extends ebb {
    public ebd(Codec<eba> $$0) {
        super($$0);
        this.h = ImmutableSet.of((Object)epf.e, (Object)epf.c);
    }

    @Override
    protected int a() {
        return 10;
    }

    @Override
    protected float a(ayw $$0) {
        return ($$0.i() * 2.0f + $$0.i()) * 2.0f;
    }

    @Override
    protected double b() {
        return 5.0;
    }

    @Override
    protected boolean a(eaz $$0, eba $$1, duy $$2, Function<jd, jm<ddw>> $$3, dux $$4, jd.a $$5, jd.a $$6, dyk $$7, MutableBoolean $$8) {
        if (this.a($$1, $$2.a_($$5))) {
            dtc $$10;
            if ($$5.v() <= $$0.a() + 31) {
                dtc $$9 = g.g();
            } else {
                $$10 = e;
            }
            $$2.a($$5, $$10, false);
            return true;
        }
        return false;
    }
}

