/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;

public final class dpy
extends Record {
    final List<b> d;
    static final Logger e = LogUtils.getLogger();
    public static final dpy a = new dpy(List.of());
    public static final Codec<dpy> b = dpy$b.a.listOf().xmap(dpy::new, dpy::b);
    public static final yx<wk, dpy> c = dpy$b.b.a(yv.a()).a(dpy::new, dpy::b);

    public dpy(List<b> $$0) {
        this.d = $$0;
    }

    public dpy a() {
        return new dpy(List.copyOf(this.d.subList(0, this.d.size() - 1)));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dpy.class, "layers", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dpy.class, "layers", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dpy.class, "layers", "d"}, this, $$0);
    }

    public List<b> b() {
        return this.d;
    }

    public static final class b
    extends Record {
        private final jm<dpx> c;
        private final cti d;
        public static final Codec<b> a = RecordCodecBuilder.create($$0 -> $$0.group((App)dpx.c.fieldOf("pattern").forGetter(b::b), (App)cti.q.fieldOf("color").forGetter(b::c)).apply((Applicative)$$0, b::new));
        public static final yx<wk, b> b = yx.a(dpx.d, b::b, cti.r, b::c, b::new);

        public b(jm<dpx> $$0, cti $$1) {
            this.c = $$0;
            this.d = $$1;
        }

        public xn a() {
            String $$0 = this.c.a().b();
            return wz.c($$0 + "." + this.d.b());
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "pattern;color", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "pattern;color", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "pattern;color", "c", "d"}, this, $$0);
        }

        public jm<dpx> b() {
            return this.c;
        }

        public cti c() {
            return this.d;
        }
    }

    public static class a {
        private final ImmutableList.Builder<b> a = ImmutableList.builder();

        @Deprecated
        public a a(jn<dpx> $$0, akq<dpx> $$1, cti $$2) {
            Optional<jm.c<dpx>> $$3 = $$0.a($$1);
            if ($$3.isEmpty()) {
                e.warn("Unable to find banner pattern with id: '{}'", (Object)$$1.a());
                return this;
            }
            return this.a((jm<dpx>)$$3.get(), $$2);
        }

        public a a(jm<dpx> $$0, cti $$1) {
            return this.a(new b($$0, $$1));
        }

        public a a(b $$0) {
            this.a.add((Object)$$0);
            return this;
        }

        public a a(dpy $$0) {
            this.a.addAll($$0.d);
            return this;
        }

        public dpy a() {
            return new dpy((List<b>)this.a.build());
        }
    }
}

