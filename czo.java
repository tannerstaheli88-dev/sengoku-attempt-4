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

public abstract class czo
implements cyz<czp> {
    protected final cyw a;
    protected final cuq b;
    private final czf<?> d;
    private final cze<?> e;
    protected final String c;

    public czo(czf<?> $$0, cze<?> $$1, String $$2, cyw $$3, cuq $$4) {
        this.d = $$0;
        this.e = $$1;
        this.c = $$2;
        this.a = $$3;
        this.b = $$4;
    }

    @Override
    public czf<?> e() {
        return this.d;
    }

    @Override
    public cze<?> at_() {
        return this.e;
    }

    @Override
    public String c() {
        return this.c;
    }

    @Override
    public cuq a(jo.a $$0) {
        return this.b;
    }

    @Override
    public jv<cyw> a() {
        jv<cyw> $$0 = jv.a();
        $$0.add(this.a);
        return $$0;
    }

    @Override
    public boolean a(int $$0, int $$1) {
        return true;
    }

    @Override
    public cuq a(czp $$0, jo.a $$1) {
        return this.b.s();
    }

    public static interface a<T extends czo> {
        public T create(String var1, cyw var2, cuq var3);
    }

    public static class b<T extends czo>
    implements cze<T> {
        final a<T> x;
        private final MapCodec<T> y;
        private final yx<wk, T> z;

        protected b(a<T> $$02) {
            this.x = $$02;
            this.y = RecordCodecBuilder.mapCodec($$1 -> $$1.group((App)Codec.STRING.optionalFieldOf("group", (Object)"").forGetter($$0 -> $$0.c), (App)cyw.d.fieldOf("ingredient").forGetter($$0 -> $$0.a), (App)cuq.d.fieldOf("result").forGetter($$0 -> $$0.b)).apply((Applicative)$$1, $$02::create));
            this.z = yx.a(yv.l, $$0 -> $$0.c, cyw.b, $$0 -> $$0.a, cuq.i, $$0 -> $$0.b, $$02::create);
        }

        @Override
        public MapCodec<T> a() {
            return this.y;
        }

        @Override
        public yx<wk, T> b() {
            return this.z;
        }
    }
}

