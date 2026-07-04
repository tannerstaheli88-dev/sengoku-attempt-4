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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

public class ds
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, akr $$1, List<cuq> $$22) {
        this.a($$0, (T $$2) -> $$2.b($$1, $$22));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final akr c;
        private final List<cs> d;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)akr.a.fieldOf("recipe_id").forGetter(a::b), (App)cs.a.listOf().optionalFieldOf("ingredients", List.of()).forGetter(a::c)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, akr $$1, List<cs> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public static ao<a> a(akr $$0, List<cs.a> $$1) {
            return an.ac.a(new a(Optional.empty(), $$0, $$1.stream().map(cs.a::b).toList()));
        }

        public static ao<a> a(akr $$0) {
            return an.ac.a(new a(Optional.empty(), $$0, List.of()));
        }

        public static ao<a> b(akr $$0) {
            return an.ad.a(new a(Optional.empty(), $$0, List.of()));
        }

        boolean b(akr $$0, List<cuq> $$1) {
            if (!$$0.equals(this.c)) {
                return false;
            }
            ArrayList<cuq> $$2 = new ArrayList<cuq>($$1);
            for (cs $$3 : this.d) {
                boolean $$4 = false;
                Iterator $$5 = $$2.iterator();
                while ($$5.hasNext()) {
                    if (!$$3.a((cuq)$$5.next())) continue;
                    $$5.remove();
                    $$4 = true;
                    break;
                }
                if ($$4) continue;
                return false;
            }
            return true;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;recipeId;ingredients", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;recipeId;ingredients", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;recipeId;ingredients", "b", "c", "d"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public akr b() {
            return this.c;
        }

        public List<cs> c() {
            return this.d;
        }
    }
}

