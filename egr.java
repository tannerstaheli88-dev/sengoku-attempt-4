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
import java.util.List;

public final class egr
extends Record {
    private final egj b;
    private final List<a> c;
    public static final Codec<egr> a = RecordCodecBuilder.create($$0 -> $$0.group((App)egj.a.fieldOf("fallback").forGetter(egr::a), (App)egr$a.a.listOf().fieldOf("rules").forGetter(egr::b)).apply((Applicative)$$0, egr::new));

    public egr(egj $$0, List<a> $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    public static egr a(egj $$0) {
        return new egr($$0, List.of());
    }

    public static egr a(dfy $$0) {
        return egr.a(egj.a($$0));
    }

    public dtc a(dds $$0, ayw $$1, jd $$2) {
        for (a $$3 : this.c) {
            if (!$$3.a().test($$0, $$2)) continue;
            return $$3.b().a($$1, $$2);
        }
        return this.b.a($$1, $$2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{egr.class, "fallback;rules", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{egr.class, "fallback;rules", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{egr.class, "fallback;rules", "b", "c"}, this, $$0);
    }

    public egj a() {
        return this.b;
    }

    public List<a> b() {
        return this.c;
    }

    public static final class a
    extends Record {
        private final eaf b;
        private final egj c;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)eaf.b.fieldOf("if_true").forGetter(a::a), (App)egj.a.fieldOf("then").forGetter(a::b)).apply((Applicative)$$0, a::new));

        public a(eaf $$0, egj $$1) {
            this.b = $$0;
            this.c = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "ifTrue;then", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "ifTrue;then", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "ifTrue;then", "b", "c"}, this, $$0);
        }

        public eaf a() {
            return this.b;
        }

        public egj b() {
            return this.c;
        }
    }
}

