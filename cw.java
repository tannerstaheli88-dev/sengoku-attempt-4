/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Arrays;
import java.util.Optional;

public class cw
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, jd $$12, cuq $$2) {
        aqu $$3 = $$0.A();
        dtc $$4 = $$3.a_($$12);
        eru $$5 = new eru.a($$3).a(eun.f, $$12.b()).a(eun.a, $$0).a(eun.g, $$4).a(eun.i, $$2).a(eum.o);
        err $$6 = new err.a($$5).a(Optional.empty());
        this.a($$0, (T $$1) -> $$1.a($$6));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final Optional<bg> c;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)bg.a.optionalFieldOf("location").forGetter(a::b)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, Optional<bg> $$1) {
            this.b = $$0;
            this.c = $$1;
        }

        public static ao<a> a(dfy $$0) {
            bg $$1 = bg.a(evb.a($$0).build());
            return an.z.a(new a(Optional.empty(), Optional.of($$1)));
        }

        public static ao<a> a(evc.a ... $$0) {
            bg $$1 = bg.a((evc[])Arrays.stream($$0).map(evc.a::build).toArray(evc[]::new));
            return an.z.a(new a(Optional.empty(), Optional.of($$1)));
        }

        private static a c(df.a $$0, cs.a $$1) {
            bg $$2 = bg.a(eva.a($$0).build(), evj.a($$1).build());
            return new a(Optional.empty(), Optional.of($$2));
        }

        public static ao<a> a(df.a $$0, cs.a $$1) {
            return an.N.a(cw$a.c($$0, $$1));
        }

        public static ao<a> b(df.a $$0, cs.a $$1) {
            return an.aa.a(cw$a.c($$0, $$1));
        }

        public boolean a(err $$0) {
            return this.c.isEmpty() || this.c.get().a($$0);
        }

        @Override
        public void a(bh $$0) {
            dv.a.super.a($$0);
            this.c.ifPresent($$1 -> $$0.a((bg)$$1, eum.o, ".location"));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;location", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;location", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;location", "b", "c"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public Optional<bg> b() {
            return this.c;
        }
    }
}

