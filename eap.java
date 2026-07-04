/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

@Deprecated
public class eap
extends eaq {
    public static final MapCodec<eap> a = RecordCodecBuilder.mapCodec($$0 -> eap.a($$0).apply((Applicative)$$0, eap::new));

    public eap(kh $$0) {
        super($$0);
    }

    @Override
    protected boolean a(dtc $$0) {
        return $$0.e();
    }

    @Override
    public eag<?> a() {
        return eag.e;
    }
}

