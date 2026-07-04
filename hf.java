/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.ImmutableStringReader
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.Decoder
 */
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class hf
implements ArgumentType<d> {
    private static final Collection<String> a = Arrays.asList("stick", "minecraft:stick", "#stick", "#stick{foo:'bar'}");
    static final DynamicCommandExceptionType b = new DynamicCommandExceptionType($$0 -> wz.b("argument.item.id.invalid", $$0));
    static final DynamicCommandExceptionType c = new DynamicCommandExceptionType($$0 -> wz.b("arguments.item.tag.unknown", $$0));
    static final DynamicCommandExceptionType d = new DynamicCommandExceptionType($$0 -> wz.b("arguments.item.component.unknown", $$0));
    static final Dynamic2CommandExceptionType e = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("arguments.item.component.malformed", $$0, $$1));
    static final DynamicCommandExceptionType f = new DynamicCommandExceptionType($$0 -> wz.b("arguments.item.predicate.unknown", $$0));
    static final Dynamic2CommandExceptionType g = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("arguments.item.predicate.malformed", $$0, $$1));
    private static final akr h = akr.b("count");
    static final Map<akr, a> i = Stream.of(new a(h, $$0 -> true, (Decoder<? extends Predicate<cuq>>)dh.d.d.map($$0 -> $$1 -> $$0.d($$1.H())))).collect(Collectors.toUnmodifiableMap(a::a, $$0 -> $$0));
    static final Map<akr, c> j = Stream.of(new c(h, (Decoder<? extends Predicate<cuq>>)dh.d.d.map($$0 -> $$1 -> $$0.d($$1.H())))).collect(Collectors.toUnmodifiableMap(c::a, $$0 -> $$0));
    private final bmp<List<Predicate<cuq>>> k;

    public hf(ep $$0) {
        b $$1 = new b($$0);
        this.k = ha.a($$1);
    }

    public static hf a(ep $$0) {
        return new hf($$0);
    }

    public d a(StringReader $$0) throws CommandSyntaxException {
        return ad.a(this.k.a($$0))::test;
    }

    public static d a(CommandContext<et> $$0, String $$1) {
        return (d)$$0.getArgument($$1, d.class);
    }

    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> $$0, SuggestionsBuilder $$1) {
        return this.k.a($$1);
    }

    public Collection<String> getExamples() {
        return a;
    }

    public /* synthetic */ Object parse(StringReader stringReader) throws CommandSyntaxException {
        return this.a(stringReader);
    }

    static class b
    implements ha.b<Predicate<cuq>, a, c> {
        private final jo.b<cul> a;
        private final jo.b<kp<?>> b;
        private final jo.b<ct.a<?>> c;
        private final akp<uy> d;

        b(jo.a $$0) {
            this.a = $$0.b(lu.K);
            this.b = $$0.b(lu.aA);
            this.c = $$0.b(lu.aC);
            this.d = $$0.a(up.a);
        }

        public Predicate<cuq> e(ImmutableStringReader $$0, akr $$12) throws CommandSyntaxException {
            jm.c<cul> $$2 = this.a.a(akq.a(lu.K, $$12)).orElseThrow(() -> b.createWithContext($$0, (Object)$$12));
            return $$1 -> $$1.a($$2);
        }

        public Predicate<cuq> f(ImmutableStringReader $$0, akr $$12) throws CommandSyntaxException {
            jq $$2 = this.a.a(awu.a(lu.K, $$12)).orElseThrow(() -> c.createWithContext($$0, (Object)$$12));
            return $$1 -> $$1.a($$2);
        }

        public a g(ImmutableStringReader $$0, akr $$1) throws CommandSyntaxException {
            a $$2 = i.get($$1);
            if ($$2 != null) {
                return $$2;
            }
            kp $$3 = this.b.a(akq.a(lu.aA, $$1)).map(jm::a).orElseThrow(() -> d.createWithContext($$0, (Object)$$1));
            return hf$a.a($$0, $$1, $$3);
        }

        @Override
        public Predicate<cuq> a(ImmutableStringReader $$0, a $$1, uy $$2) throws CommandSyntaxException {
            return $$1.a($$0, this.d, $$2);
        }

        @Override
        public Predicate<cuq> a(ImmutableStringReader $$0, a $$1) {
            return $$1.b;
        }

        public c h(ImmutableStringReader $$0, akr $$1) throws CommandSyntaxException {
            c $$2 = j.get($$1);
            if ($$2 != null) {
                return $$2;
            }
            return this.c.a(akq.a(lu.aC, $$1)).map(c::new).orElseThrow(() -> f.createWithContext($$0, (Object)$$1));
        }

        @Override
        public Predicate<cuq> a(ImmutableStringReader $$0, c $$1, uy $$2) throws CommandSyntaxException {
            return $$1.a($$0, this.d, $$2);
        }

        @Override
        public Stream<akr> a() {
            return this.a.c().map(akq::a);
        }

        @Override
        public Stream<akr> b() {
            return this.a.e().map(awu::b);
        }

        @Override
        public Stream<akr> c() {
            return Stream.concat(i.keySet().stream(), this.b.b().filter($$0 -> !((kp)$$0.a()).d()).map($$0 -> $$0.h().a()));
        }

        @Override
        public Stream<akr> d() {
            return Stream.concat(j.keySet().stream(), this.c.c().map(akq::a));
        }

        @Override
        public Predicate<cuq> a(Predicate<cuq> $$0) {
            return $$0.negate();
        }

        public Predicate<cuq> b(List<Predicate<cuq>> $$0) {
            return ad.b($$0);
        }

        @Override
        public /* synthetic */ Object a(List list) {
            return this.b(list);
        }

        @Override
        public /* synthetic */ Object b(ImmutableStringReader immutableStringReader, Object object, uy uy2) throws CommandSyntaxException {
            return this.a(immutableStringReader, (c)object, uy2);
        }

        @Override
        public /* synthetic */ Object d(ImmutableStringReader immutableStringReader, akr akr2) throws CommandSyntaxException {
            return this.h(immutableStringReader, akr2);
        }

        @Override
        public /* synthetic */ Object c(ImmutableStringReader immutableStringReader, akr akr2) throws CommandSyntaxException {
            return this.g(immutableStringReader, akr2);
        }

        @Override
        public /* synthetic */ Object b(ImmutableStringReader immutableStringReader, akr akr2) throws CommandSyntaxException {
            return this.f(immutableStringReader, akr2);
        }

        @Override
        public /* synthetic */ Object a(ImmutableStringReader immutableStringReader, akr akr2) throws CommandSyntaxException {
            return this.e(immutableStringReader, akr2);
        }
    }

    public static interface d
    extends Predicate<cuq> {
    }

    static final class a
    extends Record {
        private final akr a;
        final Predicate<cuq> b;
        private final Decoder<? extends Predicate<cuq>> c;

        a(akr $$0, Predicate<cuq> $$1, Decoder<? extends Predicate<cuq>> $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        public static <T> a a(ImmutableStringReader $$0, akr $$12, kp<T> $$2) throws CommandSyntaxException {
            Codec<T> $$3 = $$2.b();
            if ($$3 == null) {
                throw d.createWithContext($$0, (Object)$$12);
            }
            return new a($$12, $$1 -> $$1.b($$2), (Decoder<? extends Predicate<cuq>>)$$3.map($$1 -> $$2 -> {
                Object $$3 = $$2.a($$2);
                return Objects.equals($$1, $$3);
            }));
        }

        public Predicate<cuq> a(ImmutableStringReader $$0, akp<uy> $$12, uy $$2) throws CommandSyntaxException {
            DataResult $$3 = this.c.parse($$12, (Object)$$2);
            return (Predicate)$$3.getOrThrow($$1 -> e.createWithContext($$0, (Object)this.a.toString(), $$1));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "id;presenceChecker;valueChecker", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "id;presenceChecker;valueChecker", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "id;presenceChecker;valueChecker", "a", "b", "c"}, this, $$0);
        }

        public akr a() {
            return this.a;
        }

        public Predicate<cuq> b() {
            return this.b;
        }

        public Decoder<? extends Predicate<cuq>> c() {
            return this.c;
        }
    }

    record c(akr a, Decoder<? extends Predicate<cuq>> b) {
        public c(jm.c<ct.a<?>> $$02) {
            this($$02.h().a(), (Decoder<? extends Predicate<cuq>>)$$02.a().a().map($$0 -> $$0::a));
        }

        public Predicate<cuq> a(ImmutableStringReader $$0, akp<uy> $$12, uy $$2) throws CommandSyntaxException {
            DataResult $$3 = this.b.parse($$12, (Object)$$2);
            return (Predicate)$$3.getOrThrow($$1 -> g.createWithContext($$0, (Object)this.a.toString(), $$1));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "id;type", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "id;type", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "id;type", "a", "b"}, this, $$0);
        }
    }
}

