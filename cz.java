/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

public class cz
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    @Override
    public void a(aqv $$0, Collection<bsr> $$1) {
        ArrayList $$22 = Lists.newArrayList();
        HashSet $$3 = Sets.newHashSet();
        for (bsr $$4 : $$1) {
            $$3.add($$4.am());
            $$22.add(bv.b($$0, $$4));
        }
        this.a($$0, (T $$2) -> $$2.a($$22, $$3.size()));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final List<bg> c;
        private final dh.d d;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)bv.b.listOf().optionalFieldOf("victims", List.of()).forGetter(a::b), (App)dh.d.d.optionalFieldOf("unique_entity_types", (Object)dh.d.c).forGetter(a::c)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, List<bg> $$1, dh.d $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public static ao<a> a(bv.a ... $$0) {
            return an.H.a(new a(Optional.empty(), bv.a($$0), dh.d.c));
        }

        public static ao<a> a(dh.d $$0) {
            return an.H.a(new a(Optional.empty(), List.of(), $$0));
        }

        public boolean a(Collection<err> $$0, int $$1) {
            if (!this.c.isEmpty()) {
                ArrayList $$2 = Lists.newArrayList($$0);
                for (bg $$3 : this.c) {
                    boolean $$4 = false;
                    Iterator $$5 = $$2.iterator();
                    while ($$5.hasNext()) {
                        err $$6 = (err)$$5.next();
                        if (!$$3.a($$6)) continue;
                        $$5.remove();
                        $$4 = true;
                        break;
                    }
                    if ($$4) continue;
                    return false;
                }
            }
            return this.d.d($$1);
        }

        @Override
        public void a(bh $$0) {
            dv.a.super.a($$0);
            $$0.a(this.c, ".victims");
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;victims;uniqueEntityTypes", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;victims;uniqueEntityTypes", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;victims;uniqueEntityTypes", "b", "c", "d"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public List<bg> b() {
            return this.c;
        }

        public dh.d c() {
            return this.d;
        }
    }
}

