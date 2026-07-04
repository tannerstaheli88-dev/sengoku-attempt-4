/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.mojang.brigadier.ImmutableStringReader
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 */
import com.google.common.collect.ImmutableList;
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class ha {
    public static <T, C, P> bmp<List<T>> a(b<T, C, P> $$02) {
        bmf $$1 = bmf.a("top");
        bmf $$22 = bmf.a("type");
        bmf $$32 = bmf.a("any_type");
        bmf $$42 = bmf.a("element_type");
        bmf $$52 = bmf.a("tag_type");
        bmf $$6 = bmf.a("conditions");
        bmf $$7 = bmf.a("alternatives");
        bmf $$8 = bmf.a("term");
        bmf $$9 = bmf.a("negation");
        bmf $$10 = bmf.a("test");
        bmf $$11 = bmf.a("component_type");
        bmf $$12 = bmf.a("predicate_type");
        bmf<akr> $$13 = bmf.a("id");
        bmf $$14 = bmf.a("tag");
        bmh<StringReader> $$15 = new bmh<StringReader>();
        $$15.a($$1, bmo.b(bmo.a(bmo.a($$22), bmu.a('['), bmo.a(), bmo.a(bmo.a($$6)), bmu.a(']')), bmo.a($$22)), $$2 -> {
            ImmutableList.Builder $$3 = ImmutableList.builder();
            ((Optional)$$2.b($$22)).ifPresent(arg_0 -> ((ImmutableList.Builder)$$3).add(arg_0));
            List $$4 = (List)$$2.a($$6);
            if ($$4 != null) {
                $$3.addAll((Iterable)$$4);
            }
            return $$3.build();
        });
        $$15.a($$22, bmo.b(bmo.a($$42), bmo.a(bmu.a('#'), bmo.a(), bmo.a($$52)), bmo.a($$32)), $$2 -> Optional.ofNullable($$2.a($$42, $$52)));
        $$15.a($$32, bmu.a('*'), $$0 -> azs.a);
        $$15.a($$42, new c<T, C, P>($$13, $$02));
        $$15.a($$52, new e<T, C, P>($$13, $$02));
        $$15.a($$6, bmo.a(bmo.a($$7), bmo.a(bmo.a(bmu.a(','), bmo.a($$6)))), $$3 -> {
            Object $$4 = $$02.a((List)$$3.b($$7));
            return Optional.ofNullable((List)$$3.a($$6)).map($$1 -> ad.a($$4, $$1)).orElse(List.of($$4));
        });
        $$15.a($$7, bmo.a(bmo.a($$8), bmo.a(bmo.a(bmu.a('|'), bmo.a($$7)))), $$2 -> {
            Object $$3 = $$2.b($$8);
            return Optional.ofNullable((List)$$2.a($$7)).map($$1 -> ad.a($$3, $$1)).orElse(List.of($$3));
        });
        $$15.a($$8, bmo.b(bmo.a($$10), bmo.a(bmu.a('!'), bmo.a($$9))), $$2 -> $$2.b($$10, $$9));
        $$15.a($$9, bmo.a($$10), $$2 -> $$02.a($$2.b($$10)));
        $$15.a($$10, bmo.b(bmo.a(bmo.a($$11), bmu.a('='), bmo.a(), bmo.a($$14)), bmo.a(bmo.a($$12), bmu.a('~'), bmo.a(), bmo.a($$14)), bmo.a($$11)), ($$4, $$5) -> {
            Object $$6 = $$5.a($$12);
            try {
                if ($$6 != null) {
                    uy $$7 = (uy)$$5.b($$14);
                    return Optional.of($$02.b((ImmutableStringReader)$$4.b(), $$6, $$7));
                }
                Object $$8 = $$5.b($$11);
                uy $$9 = (uy)$$5.a($$14);
                return Optional.of($$9 != null ? $$02.a((ImmutableStringReader)$$4.b(), $$8, $$9) : $$02.a((ImmutableStringReader)$$4.b(), $$8));
            }
            catch (CommandSyntaxException $$10) {
                $$4.a().a($$4.c(), (Object)$$10);
                return Optional.empty();
            }
        });
        $$15.a($$11, new a<T, C, P>($$13, $$02));
        $$15.a($$12, new d<T, C, P>($$13, $$02));
        $$15.a($$14, bmv.a);
        $$15.a($$13, bmq.a);
        return new bmp<List<T>>($$15, $$1);
    }

    static class c<T, C, P>
    extends bmr<b<T, C, P>, T> {
        c(bmf<akr> $$0, b<T, C, P> $$1) {
            super($$0, $$1);
        }

        @Override
        protected T a(ImmutableStringReader $$0, akr $$1) throws Exception {
            return ((b)this.a).a($$0, $$1);
        }

        @Override
        public Stream<akr> a() {
            return ((b)this.a).a();
        }
    }

    public static interface b<T, C, P> {
        public T a(ImmutableStringReader var1, akr var2) throws CommandSyntaxException;

        public Stream<akr> a();

        public T b(ImmutableStringReader var1, akr var2) throws CommandSyntaxException;

        public Stream<akr> b();

        public C c(ImmutableStringReader var1, akr var2) throws CommandSyntaxException;

        public Stream<akr> c();

        public T a(ImmutableStringReader var1, C var2, uy var3) throws CommandSyntaxException;

        public T a(ImmutableStringReader var1, C var2);

        public P d(ImmutableStringReader var1, akr var2) throws CommandSyntaxException;

        public Stream<akr> d();

        public T b(ImmutableStringReader var1, P var2, uy var3) throws CommandSyntaxException;

        public T a(T var1);

        public T a(List<T> var1);
    }

    static class e<T, C, P>
    extends bmr<b<T, C, P>, T> {
        e(bmf<akr> $$0, b<T, C, P> $$1) {
            super($$0, $$1);
        }

        @Override
        protected T a(ImmutableStringReader $$0, akr $$1) throws Exception {
            return ((b)this.a).b($$0, $$1);
        }

        @Override
        public Stream<akr> a() {
            return ((b)this.a).b();
        }
    }

    static class a<T, C, P>
    extends bmr<b<T, C, P>, C> {
        a(bmf<akr> $$0, b<T, C, P> $$1) {
            super($$0, $$1);
        }

        @Override
        protected C a(ImmutableStringReader $$0, akr $$1) throws Exception {
            return ((b)this.a).c($$0, $$1);
        }

        @Override
        public Stream<akr> a() {
            return ((b)this.a).c();
        }
    }

    static class d<T, C, P>
    extends bmr<b<T, C, P>, P> {
        d(bmf<akr> $$0, b<T, C, P> $$1) {
            super($$0, $$1);
        }

        @Override
        protected P a(ImmutableStringReader $$0, akr $$1) throws Exception {
            return ((b)this.a).d($$0, $$1);
        }

        @Override
        public Stream<akr> a() {
            return ((b)this.a).d();
        }
    }
}

