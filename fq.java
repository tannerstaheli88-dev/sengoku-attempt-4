/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.ImmutableStringReader
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 */
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class fq
implements ArgumentType<lk> {
    private static final Collection<String> c = Arrays.asList("foo", "foo:bar", "particle{foo:bar}");
    public static final DynamicCommandExceptionType a = new DynamicCommandExceptionType($$0 -> wz.b("particle.notFound", $$0));
    public static final DynamicCommandExceptionType b = new DynamicCommandExceptionType($$0 -> wz.b("particle.invalidOptions", $$0));
    private final jo.a d;

    public fq(ep $$0) {
        this.d = $$0;
    }

    public static fq a(ep $$0) {
        return new fq($$0);
    }

    public static lk a(CommandContext<et> $$0, String $$1) {
        return (lk)$$0.getArgument($$1, lk.class);
    }

    public lk a(StringReader $$0) throws CommandSyntaxException {
        return fq.a($$0, this.d);
    }

    public Collection<String> getExamples() {
        return c;
    }

    public static lk a(StringReader $$0, jo.a $$1) throws CommandSyntaxException {
        ll<?> $$2 = fq.a($$0, $$1.b(lu.Y));
        return fq.a($$0, $$2, $$1);
    }

    private static ll<?> a(StringReader $$0, jo<ll<?>> $$1) throws CommandSyntaxException {
        akr $$2 = akr.a($$0);
        akq<ll<?>> $$3 = akq.a(lu.Y, $$2);
        return $$1.a($$3).orElseThrow(() -> a.createWithContext((ImmutableStringReader)$$0, (Object)$$2)).a();
    }

    private static <T extends lk> T a(StringReader $$0, ll<T> $$1, jo.a $$2) throws CommandSyntaxException {
        ub $$4;
        if ($$0.canRead() && $$0.peek() == '{') {
            ub $$3 = new uz($$0).f();
        } else {
            $$4 = new ub();
        }
        return (T)((lk)$$1.c().codec().parse($$2.a(up.a), (Object)$$4).getOrThrow(arg_0 -> ((DynamicCommandExceptionType)b).create(arg_0)));
    }

    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> $$0, SuggestionsBuilder $$1) {
        jo.b<ll<?>> $$2 = this.d.b(lu.Y);
        return ey.a($$2.c().map(akq::a), $$1);
    }

    public /* synthetic */ Object parse(StringReader stringReader) throws CommandSyntaxException {
        return this.a(stringReader);
    }
}

