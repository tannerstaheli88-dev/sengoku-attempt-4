/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.brigadier.ImmutableStringReader
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType
 *  com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  com.mojang.datafixers.util.Either
 */
import com.google.gson.JsonObject;
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.datafixers.util.Either;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;

public class fw<T>
implements ArgumentType<c<T>> {
    private static final Collection<String> a = Arrays.asList("foo", "foo:bar", "012", "#skeletons", "#minecraft:skeletons");
    private static final Dynamic2CommandExceptionType b = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("argument.resource_tag.not_found", $$0, $$1));
    private static final Dynamic3CommandExceptionType c = new Dynamic3CommandExceptionType(($$0, $$1, $$2) -> wz.b("argument.resource_tag.invalid_type", $$0, $$1, $$2));
    private final jo<T> d;
    final akq<? extends jz<T>> e;

    public fw(ep $$0, akq<? extends jz<T>> $$1) {
        this.e = $$1;
        this.d = $$0.b($$1);
    }

    public static <T> fw<T> a(ep $$0, akq<? extends jz<T>> $$1) {
        return new fw<T>($$0, $$1);
    }

    public static <T> c<T> a(CommandContext<et> $$0, String $$1, akq<jz<T>> $$2) throws CommandSyntaxException {
        c $$3 = (c)$$0.getArgument($$1, c.class);
        Optional<c<T>> $$4 = $$3.a($$2);
        return $$4.orElseThrow(() -> (CommandSyntaxException)((Object)((Object)$$3.a().map($$1 -> {
            akq $$2 = $$1.h();
            return fs.b.create((Object)$$2.a(), (Object)$$2.b(), (Object)$$2.a());
        }, $$1 -> {
            awu $$2 = $$1.g();
            return c.create((Object)$$2.b(), $$2.a(), (Object)$$2.a());
        }))));
    }

    public c<T> a(StringReader $$0) throws CommandSyntaxException {
        if ($$0.canRead() && $$0.peek() == '#') {
            int $$1 = $$0.getCursor();
            try {
                $$0.skip();
                akr $$2 = akr.a($$0);
                awu $$3 = awu.a(this.e, $$2);
                jq.c $$4 = this.d.a($$3).orElseThrow(() -> b.createWithContext((ImmutableStringReader)$$0, (Object)$$2, (Object)this.e.a()));
                return new d($$4);
            }
            catch (CommandSyntaxException $$5) {
                $$0.setCursor($$1);
                throw $$5;
            }
        }
        akr $$6 = akr.a($$0);
        akq $$7 = akq.a(this.e, $$6);
        jm.c $$8 = this.d.a($$7).orElseThrow(() -> fs.a.createWithContext((ImmutableStringReader)$$0, (Object)$$6, (Object)this.e.a()));
        return new b($$8);
    }

    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> $$0, SuggestionsBuilder $$1) {
        ey.a(this.d.e().map(awu::b), $$1, "#");
        return ey.a(this.d.c().map(akq::a), $$1);
    }

    public Collection<String> getExamples() {
        return a;
    }

    public /* synthetic */ Object parse(StringReader stringReader) throws CommandSyntaxException {
        return this.a(stringReader);
    }

    public static interface c<T>
    extends Predicate<jm<T>> {
        public Either<jm.c<T>, jq.c<T>> a();

        public <E> Optional<c<E>> a(akq<? extends jz<E>> var1);

        public String b();
    }

    record d<T>(jq.c<T> a) implements c<T>
    {
        private final jq.c<T> a;

        @Override
        public Either<jm.c<T>, jq.c<T>> a() {
            return Either.right(this.a);
        }

        @Override
        public <E> Optional<c<E>> a(akq<? extends jz<E>> $$0) {
            return this.a.g().c($$0) ? Optional.of(this) : Optional.empty();
        }

        public boolean a(jm<T> $$0) {
            return this.a.a($$0);
        }

        @Override
        public String b() {
            return "#" + String.valueOf(this.a.g().b());
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{d.class, "tag", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{d.class, "tag", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{d.class, "tag", "a"}, this, $$0);
        }

        public jq.c<T> c() {
            return this.a;
        }

        @Override
        public /* synthetic */ boolean test(Object object) {
            return this.a((jm)object);
        }
    }

    record b<T>(jm.c<T> a) implements c<T>
    {
        private final jm.c<T> a;

        @Override
        public Either<jm.c<T>, jq.c<T>> a() {
            return Either.left(this.a);
        }

        @Override
        public <E> Optional<c<E>> a(akq<? extends jz<E>> $$0) {
            return this.a.h().c($$0) ? Optional.of(this) : Optional.empty();
        }

        public boolean a(jm<T> $$0) {
            return $$0.equals(this.a);
        }

        @Override
        public String b() {
            return this.a.h().a().toString();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "value", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "value", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "value", "a"}, this, $$0);
        }

        public jm.c<T> c() {
            return this.a;
        }

        @Override
        public /* synthetic */ boolean test(Object object) {
            return this.a((jm)object);
        }
    }

    public static class fw$a<T>
    implements io<fw<T>, a> {
        @Override
        public void a(a $$0, vw $$1) {
            $$1.b($$0.b);
        }

        @Override
        public a a(vw $$0) {
            return new a($$0.r());
        }

        @Override
        public void a(a $$0, JsonObject $$1) {
            $$1.addProperty("registry", $$0.b.a().toString());
        }

        @Override
        public a a(fw<T> $$0) {
            return new a($$0.e);
        }

        @Override
        public /* synthetic */ io.a b(vw vw2) {
            return this.a(vw2);
        }

        public final class a
        implements io.a<fw<T>> {
            final akq<? extends jz<T>> b;

            a(akq<? extends jz<T>> $$1) {
                this.b = $$1;
            }

            public fw<T> a(ep $$0) {
                return new fw($$0, this.b);
            }

            @Override
            public io<fw<T>, ?> a() {
                return a.this;
            }

            @Override
            public /* synthetic */ ArgumentType b(ep ep2) {
                return this.a(ep2);
            }
        }
    }
}

