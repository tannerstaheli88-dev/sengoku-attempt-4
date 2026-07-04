/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Optional;

public class efe
implements eei {
    public static final Codec<efe> a = RecordCodecBuilder.create($$02 -> $$02.group((App)egj.a.fieldOf("trunk_provider").forGetter($$0 -> $$0.b), (App)ehm.c.fieldOf("trunk_placer").forGetter($$0 -> $$0.d), (App)egj.a.fieldOf("foliage_provider").forGetter($$0 -> $$0.e), (App)efu.d.fieldOf("foliage_placer").forGetter($$0 -> $$0.f), (App)egg.d.optionalFieldOf("root_placer").forGetter($$0 -> $$0.g), (App)egj.a.fieldOf("dirt_provider").forGetter($$0 -> $$0.c), (App)efj.a.fieldOf("minimum_size").forGetter($$0 -> $$0.h), (App)eha.h.listOf().fieldOf("decorators").forGetter($$0 -> $$0.i), (App)Codec.BOOL.fieldOf("ignore_vines").orElse((Object)false).forGetter($$0 -> $$0.j), (App)Codec.BOOL.fieldOf("force_dirt").orElse((Object)false).forGetter($$0 -> $$0.k)).apply((Applicative)$$02, efe::new));
    public final egj b;
    public final egj c;
    public final ehm d;
    public final egj e;
    public final efu f;
    public final Optional<egg> g;
    public final efj h;
    public final List<eha> i;
    public final boolean j;
    public final boolean k;

    protected efe(egj $$0, ehm $$1, egj $$2, efu $$3, Optional<egg> $$4, egj $$5, efj $$6, List<eha> $$7, boolean $$8, boolean $$9) {
        this.b = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
        this.g = $$4;
        this.c = $$5;
        this.h = $$6;
        this.i = $$7;
        this.j = $$8;
        this.k = $$9;
    }

    public static class a {
        public final egj a;
        private final ehm c;
        public final egj b;
        private final efu d;
        private final Optional<egg> e;
        private egj f;
        private final efj g;
        private List<eha> h = ImmutableList.of();
        private boolean i;
        private boolean j;

        public a(egj $$0, ehm $$1, egj $$2, efu $$3, Optional<egg> $$4, efj $$5) {
            this.a = $$0;
            this.c = $$1;
            this.b = $$2;
            this.f = egj.a(dga.j);
            this.d = $$3;
            this.e = $$4;
            this.g = $$5;
        }

        public a(egj $$0, ehm $$1, egj $$2, efu $$3, efj $$4) {
            this($$0, $$1, $$2, $$3, Optional.empty(), $$4);
        }

        public a a(egj $$0) {
            this.f = $$0;
            return this;
        }

        public a a(List<eha> $$0) {
            this.h = $$0;
            return this;
        }

        public a a() {
            this.i = true;
            return this;
        }

        public a b() {
            this.j = true;
            return this;
        }

        public efe c() {
            return new efe(this.a, this.c, this.b, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
        }
    }
}

