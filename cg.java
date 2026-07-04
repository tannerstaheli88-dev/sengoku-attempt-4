/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

public class cg
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, cmw $$1, cuq $$2) {
        int $$3 = 0;
        int $$4 = 0;
        int $$5 = 0;
        for (int $$6 = 0; $$6 < $$1.b(); ++$$6) {
            cuq $$7 = $$1.a($$6);
            if ($$7.e()) {
                ++$$4;
                continue;
            }
            ++$$5;
            if ($$7.H() < $$7.j()) continue;
            ++$$3;
        }
        this.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    private void a(aqv $$0, cmw $$1, cuq $$2, int $$3, int $$4, int $$52) {
        this.a($$0, (T $$5) -> $$5.a($$1, $$2, $$3, $$4, $$52));
    }

    public static final class cg$a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final a c;
        private final List<cs> d;
        public static final Codec<cg$a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(cg$a::a), (App)a.a.optionalFieldOf("slots", (Object)a.b).forGetter(cg$a::b), (App)cs.a.listOf().optionalFieldOf("items", List.of()).forGetter(cg$a::c)).apply((Applicative)$$0, cg$a::new));

        public cg$a(Optional<bg> $$0, a $$1, List<cs> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public static ao<cg$a> a(cs.a ... $$0) {
            return cg$a.a((cs[])Stream.of($$0).map(cs.a::b).toArray(cs[]::new));
        }

        public static ao<cg$a> a(cs ... $$0) {
            return an.f.a(new cg$a(Optional.empty(), a.b, List.of($$0)));
        }

        public static ao<cg$a> a(dcv ... $$0) {
            cs[] $$1 = new cs[$$0.length];
            for (int $$2 = 0; $$2 < $$0.length; ++$$2) {
                $$1[$$2] = new cs(Optional.of(jq.a($$0[$$2].r().o())), dh.d.c, ko.c, Map.of());
            }
            return cg$a.a($$1);
        }

        public boolean a(cmw $$0, cuq $$12, int $$2, int $$3, int $$4) {
            if (!this.c.a($$2, $$3, $$4)) {
                return false;
            }
            if (this.d.isEmpty()) {
                return true;
            }
            if (this.d.size() == 1) {
                return !$$12.e() && this.d.get(0).a($$12);
            }
            ObjectArrayList $$5 = new ObjectArrayList(this.d);
            int $$6 = $$0.b();
            for (int $$7 = 0; $$7 < $$6; ++$$7) {
                if ($$5.isEmpty()) {
                    return true;
                }
                cuq $$8 = $$0.a($$7);
                if ($$8.e()) continue;
                $$5.removeIf($$1 -> $$1.a($$8));
            }
            return $$5.isEmpty();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{cg$a.class, "player;slots;items", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cg$a.class, "player;slots;items", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cg$a.class, "player;slots;items", "b", "c", "d"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public a b() {
            return this.c;
        }

        public List<cs> c() {
            return this.d;
        }

        public static final class a
        extends Record {
            private final dh.d c;
            private final dh.d d;
            private final dh.d e;
            public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)dh.d.d.optionalFieldOf("occupied", (Object)dh.d.c).forGetter(a::a), (App)dh.d.d.optionalFieldOf("full", (Object)dh.d.c).forGetter(a::b), (App)dh.d.d.optionalFieldOf("empty", (Object)dh.d.c).forGetter(a::c)).apply((Applicative)$$0, a::new));
            public static final a b = new a(dh.d.c, dh.d.c, dh.d.c);

            public a(dh.d $$0, dh.d $$1, dh.d $$2) {
                this.c = $$0;
                this.d = $$1;
                this.e = $$2;
            }

            public boolean a(int $$0, int $$1, int $$2) {
                if (!this.d.d($$0)) {
                    return false;
                }
                if (!this.e.d($$1)) {
                    return false;
                }
                return this.c.d($$2);
            }

            @Override
            public final String toString() {
                return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "occupied;full;empty", "c", "d", "e"}, this);
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "occupied;full;empty", "c", "d", "e"}, this);
            }

            @Override
            public final boolean equals(Object $$0) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "occupied;full;empty", "c", "d", "e"}, this, $$0);
            }

            public dh.d a() {
                return this.c;
            }

            public dh.d b() {
                return this.d;
            }

            public dh.d c() {
                return this.e;
            }
        }
    }
}

