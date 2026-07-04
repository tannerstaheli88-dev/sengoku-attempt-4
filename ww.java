/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  io.netty.buffer.ByteBuf
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.function.IntFunction;

public final class ww
extends Record {
    private final String c;
    private final List<a> d;
    private final xw e;
    public static final Codec<ww> a = RecordCodecBuilder.create($$0 -> $$0.group((App)Codec.STRING.fieldOf("translation_key").forGetter(ww::a), (App)ww$a.d.listOf().fieldOf("parameters").forGetter(ww::b), (App)xw.b.b.optionalFieldOf("style", (Object)xw.a).forGetter(ww::c)).apply((Applicative)$$0, ww::new));
    public static final yx<wk, ww> b = yx.a(yv.l, ww::a, ww$a.e.a(yv.a()), ww::b, xw.b.c, ww::c, ww::new);

    public ww(String $$0, List<a> $$1, xw $$2) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
    }

    public static ww a(String $$0) {
        return new ww($$0, List.of(ww$a.a, ww$a.c), xw.a);
    }

    public static ww b(String $$0) {
        xw $$1 = xw.a.a(n.h).b(true);
        return new ww($$0, List.of(ww$a.a, ww$a.c), $$1);
    }

    public static ww c(String $$0) {
        xw $$1 = xw.a.a(n.h).b(true);
        return new ww($$0, List.of(ww$a.b, ww$a.c), $$1);
    }

    public static ww d(String $$0) {
        return new ww($$0, List.of(ww$a.b, ww$a.a, ww$a.c), xw.a);
    }

    public wz a(wz $$0, wv.a $$1) {
        Object[] $$2 = this.b($$0, $$1);
        return wz.a(this.c, $$2).c(this.e);
    }

    private wz[] b(wz $$0, wv.a $$1) {
        wz[] $$2 = new wz[this.d.size()];
        for (int $$3 = 0; $$3 < $$2.length; ++$$3) {
            a $$4 = this.d.get($$3);
            $$2[$$3] = $$4.a($$0, $$1);
        }
        return $$2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ww.class, "translationKey;parameters;style", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ww.class, "translationKey;parameters;style", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ww.class, "translationKey;parameters;style", "c", "d", "e"}, this, $$0);
    }

    public String a() {
        return this.c;
    }

    public List<a> b() {
        return this.d;
    }

    public xw c() {
        return this.e;
    }

    public static final class ww$a
    extends Enum<ww$a>
    implements azk {
        public static final /* enum */ ww$a a = new ww$a(0, "sender", ($$0, $$1) -> $$1.b());
        public static final /* enum */ ww$a b = new ww$a(1, "target", ($$0, $$1) -> $$1.c().orElse(wy.a));
        public static final /* enum */ ww$a c = new ww$a(2, "content", ($$0, $$1) -> $$0);
        private static final IntFunction<ww$a> f;
        public static final Codec<ww$a> d;
        public static final yx<ByteBuf, ww$a> e;
        private final int g;
        private final String h;
        private final a i;
        private static final /* synthetic */ ww$a[] j;

        public static ww$a[] values() {
            return (ww$a[])j.clone();
        }

        public static ww$a valueOf(String $$0) {
            return Enum.valueOf(ww$a.class, $$0);
        }

        private ww$a(int $$0, String $$1, a $$2) {
            this.g = $$0;
            this.h = $$1;
            this.i = $$2;
        }

        public wz a(wz $$0, wv.a $$1) {
            return this.i.select($$0, $$1);
        }

        @Override
        public String c() {
            return this.h;
        }

        private static /* synthetic */ ww$a[] a() {
            return new ww$a[]{a, b, c};
        }

        static {
            j = ww$a.a();
            f = axe.a($$0 -> $$0.g, ww$a.values(), axe.a.a);
            d = azk.a(ww$a::values);
            e = yv.a(f, (T $$0) -> $$0.g);
        }

        public static interface a {
            public wz select(wz var1, wv.a var2);
        }
    }
}

