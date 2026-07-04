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

public class emz
extends enq {
    public static final MapCodec<emz> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)dyy.a.g.fieldOf("heightmap").orElse((Object)dyy.a.a).forGetter($$0 -> $$0.b), (App)Codec.INT.fieldOf("offset").orElse((Object)0).forGetter($$0 -> $$0.c)).apply((Applicative)$$02, emz::new));
    private final dyy.a b;
    private final int c;

    public emz(dyy.a $$0, int $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    @Nullable
    public ent.c a(dcz $$0, jd $$1, jd $$2, ent.c $$3, ent.c $$4, enp $$5) {
        dyy.a $$9;
        if ($$0 instanceof aqu) {
            if (this.b == dyy.a.a) {
                dyy.a $$6 = dyy.a.b;
            } else if (this.b == dyy.a.c) {
                dyy.a $$7 = dyy.a.d;
            } else {
                dyy.a $$8 = this.b;
            }
        } else {
            $$9 = this.b;
        }
        jd $$10 = $$4.a();
        int $$11 = $$0.a($$9, $$10.u(), $$10.w()) + this.c;
        int $$12 = $$3.a().v();
        return new ent.c(new jd($$10.u(), $$11 + $$12, $$10.w()), $$4.b(), $$4.c());
    }

    @Override
    protected ens<?> a() {
        return ens.g;
    }
}

