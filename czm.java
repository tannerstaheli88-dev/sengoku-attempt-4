/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class czm<T extends cyh>
implements cze<T> {
    private final cyh.a<T> x;
    private final MapCodec<T> y;
    private final yx<wk, T> z;

    public czm(cyh.a<T> $$0, int $$1) {
        this.x = $$0;
        this.y = RecordCodecBuilder.mapCodec($$2 -> $$2.group((App)Codec.STRING.optionalFieldOf("group", (Object)"").forGetter($$0 -> $$0.c), (App)cyn.d.fieldOf("category").orElse((Object)cyn.c).forGetter($$0 -> $$0.b), (App)cyw.d.fieldOf("ingredient").forGetter($$0 -> $$0.d), (App)cuq.e.fieldOf("result").forGetter($$0 -> $$0.e), (App)Codec.FLOAT.fieldOf("experience").orElse((Object)Float.valueOf(0.0f)).forGetter($$0 -> Float.valueOf($$0.f)), (App)Codec.INT.fieldOf("cookingtime").orElse((Object)$$1).forGetter($$0 -> $$0.g)).apply((Applicative)$$2, $$0::create));
        this.z = yx.a(this::a, this::a);
    }

    @Override
    public MapCodec<T> a() {
        return this.y;
    }

    @Override
    public yx<wk, T> b() {
        return this.z;
    }

    private T a(wk $$0) {
        String $$1 = $$0.p();
        cyn $$2 = $$0.b(cyn.class);
        cyw $$3 = (cyw)cyw.b.decode($$0);
        cuq $$4 = (cuq)cuq.i.decode($$0);
        float $$5 = $$0.readFloat();
        int $$6 = $$0.l();
        return this.x.create($$1, $$2, $$3, $$4, $$5, $$6);
    }

    private void a(wk $$0, T $$1) {
        $$0.a(((cyh)$$1).c);
        $$0.a(((cyh)$$1).f());
        cyw.b.encode($$0, ((cyh)$$1).d);
        cuq.i.encode($$0, ((cyh)$$1).e);
        $$0.a(((cyh)$$1).f);
        $$0.c(((cyh)$$1).g);
    }

    public cyh a(String $$0, cyn $$1, cyw $$2, cuq $$3, float $$4, int $$5) {
        return this.x.create($$0, $$1, $$2, $$3, $$4, $$5);
    }
}

