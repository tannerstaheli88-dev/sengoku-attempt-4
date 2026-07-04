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

public class dnr
extends dol
implements dfp {
    public static final MapCodec<dnr> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)cti.q.fieldOf("color").forGetter(dnr::b), dnr.u()).apply((Applicative)$$0, dnr::new));
    private final cti c;

    public MapCodec<dnr> a() {
        return a;
    }

    public dnr(cti $$0, dtb.d $$1) {
        super($$1);
        this.c = $$0;
    }

    @Override
    public cti b() {
        return this.c;
    }
}

