/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  org.apache.commons.lang3.mutable.MutableObject
 */
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import org.apache.commons.lang3.mutable.MutableObject;

public class ess
extends ete {
    public static final MapCodec<ess> a = RecordCodecBuilder.mapCodec($$02 -> ess.a($$02).and($$02.group((App)evr.a.fieldOf("source").forGetter($$0 -> $$0.b), (App)ess$b.a.listOf().fieldOf("ops").forGetter($$0 -> $$0.c))).apply((Applicative)$$02, ess::new));
    private final evq b;
    private final List<b> c;

    ess(List<evc> $$0, evq $$1, List<b> $$2) {
        super($$0);
        this.b = $$1;
        this.c = List.copyOf($$2);
    }

    public etg<ess> b() {
        return eth.C;
    }

    @Override
    public Set<euk<?>> a() {
        return this.b.b();
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        uy $$22 = this.b.a($$1);
        if ($$22 == null) {
            return $$0;
        }
        MutableObject $$3 = new MutableObject();
        Supplier<uy> $$4 = () -> {
            if ($$3.getValue() == null) {
                $$3.setValue((Object)$$0.a(kq.b, cxh.a).c());
            }
            return (uy)$$3.getValue();
        };
        this.c.forEach($$2 -> $$2.a($$4, $$22));
        ub $$5 = (ub)$$3.getValue();
        if ($$5 != null) {
            cxh.a(kq.b, $$0, $$5);
        }
        return $$0;
    }

    @Deprecated
    public static a a(evq $$0) {
        return new a($$0);
    }

    public static a a(err.b $$0) {
        return new a(evo.a($$0));
    }

    public static class a
    extends ete.a<a> {
        private final evq a;
        private final List<b> b = Lists.newArrayList();

        a(evq $$0) {
            this.a = $$0;
        }

        public a a(String $$0, String $$1, c $$2) {
            try {
                this.b.add(new b(fl.g.a($$0), fl.g.a($$1), $$2));
            }
            catch (CommandSyntaxException $$3) {
                throw new IllegalArgumentException($$3);
            }
            return this;
        }

        public a a(String $$0, String $$1) {
            return this.a($$0, $$1, ess$c.a);
        }

        protected a a() {
            return this;
        }

        @Override
        public etf b() {
            return new ess(this.g(), this.a, this.b);
        }

        @Override
        protected /* synthetic */ ete.a c() {
            return this.a();
        }
    }

    static final class b
    extends Record {
        private final fl.g b;
        private final fl.g c;
        private final c d;
        public static final Codec<b> a = RecordCodecBuilder.create($$0 -> $$0.group((App)fl.g.a.fieldOf("source").forGetter(b::a), (App)fl.g.a.fieldOf("target").forGetter(b::b), (App)ess$c.d.fieldOf("op").forGetter(b::c)).apply((Applicative)$$0, b::new));

        b(fl.g $$0, fl.g $$1, c $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public void a(Supplier<uy> $$0, uy $$1) {
            try {
                List<uy> $$2 = this.b.a($$1);
                if (!$$2.isEmpty()) {
                    this.d.a($$0.get(), this.c, $$2);
                }
            }
            catch (CommandSyntaxException commandSyntaxException) {
                // empty catch block
            }
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "sourcePath;targetPath;op", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "sourcePath;targetPath;op", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "sourcePath;targetPath;op", "b", "c", "d"}, this, $$0);
        }

        public fl.g a() {
            return this.b;
        }

        public fl.g b() {
            return this.c;
        }

        public c c() {
            return this.d;
        }
    }

    public static abstract sealed class c
    extends Enum<c>
    implements azk {
        public static final /* enum */ c a = new c("replace"){

            @Override
            public void a(uy $$0, fl.g $$1, List<uy> $$2) throws CommandSyntaxException {
                $$1.a($$0, (uy)Iterables.getLast($$2));
            }
        };
        public static final /* enum */ c b = new c("append"){

            @Override
            public void a(uy $$0, fl.g $$1, List<uy> $$2) throws CommandSyntaxException {
                List<uy> $$3 = $$1.a($$0, uh::new);
                $$3.forEach($$12 -> {
                    if ($$12 instanceof uh) {
                        $$2.forEach($$1 -> ((uh)$$12).add($$1.d()));
                    }
                });
            }
        };
        public static final /* enum */ c c = new c("merge"){

            @Override
            public void a(uy $$0, fl.g $$1, List<uy> $$2) throws CommandSyntaxException {
                List<uy> $$3 = $$1.a($$0, ub::new);
                $$3.forEach($$12 -> {
                    if ($$12 instanceof ub) {
                        $$2.forEach($$1 -> {
                            if ($$1 instanceof ub) {
                                ((ub)$$12).a((ub)$$1);
                            }
                        });
                    }
                });
            }
        };
        public static final Codec<c> d;
        private final String e;
        private static final /* synthetic */ c[] f;

        public static c[] values() {
            return (c[])f.clone();
        }

        public static c valueOf(String $$0) {
            return Enum.valueOf(c.class, $$0);
        }

        public abstract void a(uy var1, fl.g var2, List<uy> var3) throws CommandSyntaxException;

        c(String $$0) {
            this.e = $$0;
        }

        @Override
        public String c() {
            return this.e;
        }

        private static /* synthetic */ c[] a() {
            return new c[]{a, b, c};
        }

        static {
            f = ess$c.a();
            d = azk.a(c::values);
        }
    }
}

