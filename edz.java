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

public final class edz
extends Record
implements eei {
    private final List<a> b;
    private final ji c;
    private final eaf d;
    private final boolean e;
    public static final Codec<edz> a = RecordCodecBuilder.create($$0 -> $$0.group((App)edz$a.a.listOf().fieldOf("layers").forGetter(edz::a), (App)ji.g.fieldOf("direction").forGetter(edz::b), (App)eaf.b.fieldOf("allowed_placement").forGetter(edz::c), (App)Codec.BOOL.fieldOf("prioritize_tip").forGetter(edz::d)).apply((Applicative)$$0, edz::new));

    public edz(List<a> $$0, ji $$1, eaf $$2, boolean $$3) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
    }

    public static a a(bpw $$0, egj $$1) {
        return new a($$0, $$1);
    }

    public static edz b(bpw $$0, egj $$1) {
        return new edz(List.of(edz.a($$0, $$1)), ji.b, eaf.c, false);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{edz.class, "layers;direction;allowedPlacement;prioritizeTip", "b", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{edz.class, "layers;direction;allowedPlacement;prioritizeTip", "b", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{edz.class, "layers;direction;allowedPlacement;prioritizeTip", "b", "c", "d", "e"}, this, $$0);
    }

    public List<a> a() {
        return this.b;
    }

    public ji b() {
        return this.c;
    }

    public eaf c() {
        return this.d;
    }

    public boolean d() {
        return this.e;
    }

    public static final class a
    extends Record {
        private final bpw b;
        private final egj c;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bpw.d.fieldOf("height").forGetter(a::a), (App)egj.a.fieldOf("provider").forGetter(a::b)).apply((Applicative)$$0, a::new));

        public a(bpw $$0, egj $$1) {
            this.b = $$0;
            this.c = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "height;state", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "height;state", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "height;state", "b", "c"}, this, $$0);
        }

        public bpw a() {
            return this.b;
        }

        public egj b() {
            return this.c;
        }
    }
}

