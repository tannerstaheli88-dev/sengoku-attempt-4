/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 */
import com.google.gson.JsonObject;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class ft<T>
implements ArgumentType<akq<T>> {
    private static final Collection<String> a = Arrays.asList("foo", "foo:bar", "012");
    private static final DynamicCommandExceptionType b = new DynamicCommandExceptionType($$0 -> wz.b("commands.place.feature.invalid", $$0));
    private static final DynamicCommandExceptionType c = new DynamicCommandExceptionType($$0 -> wz.b("commands.place.structure.invalid", $$0));
    private static final DynamicCommandExceptionType d = new DynamicCommandExceptionType($$0 -> wz.b("commands.place.jigsaw.invalid", $$0));
    final akq<? extends jz<T>> e;

    public ft(akq<? extends jz<T>> $$0) {
        this.e = $$0;
    }

    public static <T> ft<T> a(akq<? extends jz<T>> $$0) {
        return new ft<T>($$0);
    }

    private static <T> akq<T> a(CommandContext<et> $$0, String $$1, akq<jz<T>> $$2, DynamicCommandExceptionType $$3) throws CommandSyntaxException {
        akq $$4 = (akq)$$0.getArgument($$1, akq.class);
        Optional<akq<T>> $$5 = $$4.d($$2);
        return $$5.orElseThrow(() -> $$3.create((Object)$$4));
    }

    private static <T> jz<T> a(CommandContext<et> $$0, akq<? extends jz<T>> $$1) {
        return ((et)$$0.getSource()).l().bc().d($$1);
    }

    private static <T> jm.c<T> b(CommandContext<et> $$0, String $$1, akq<jz<T>> $$2, DynamicCommandExceptionType $$3) throws CommandSyntaxException {
        akq $$4 = ft.a($$0, $$1, $$2, $$3);
        return ft.a($$0, $$2).b($$4).orElseThrow(() -> $$3.create((Object)$$4.a()));
    }

    public static jm.c<ebq<?, ?>> a(CommandContext<et> $$0, String $$1) throws CommandSyntaxException {
        return ft.b($$0, $$1, lu.aI, b);
    }

    public static jm.c<ejr> b(CommandContext<et> $$0, String $$1) throws CommandSyntaxException {
        return ft.b($$0, $$1, lu.aR, c);
    }

    public static jm.c<elb> c(CommandContext<et> $$0, String $$1) throws CommandSyntaxException {
        return ft.b($$0, $$1, lu.aU, d);
    }

    public akq<T> a(StringReader $$0) throws CommandSyntaxException {
        akr $$1 = akr.a($$0);
        return akq.a(this.e, $$1);
    }

    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> $$0, SuggestionsBuilder $$1) {
        Object object = $$0.getSource();
        if (object instanceof ey) {
            ey $$2 = (ey)object;
            return $$2.a(this.e, ey.a.b, $$1, $$0);
        }
        return $$1.buildFuture();
    }

    public Collection<String> getExamples() {
        return a;
    }

    public /* synthetic */ Object parse(StringReader stringReader) throws CommandSyntaxException {
        return this.a(stringReader);
    }

    public static class ft$a<T>
    implements io<ft<T>, a> {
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
        public a a(ft<T> $$0) {
            return new a($$0.e);
        }

        @Override
        public /* synthetic */ io.a b(vw vw2) {
            return this.a(vw2);
        }

        public final class a
        implements io.a<ft<T>> {
            final akq<? extends jz<T>> b;

            a(akq<? extends jz<T>> $$1) {
                this.b = $$1;
            }

            public ft<T> a(ep $$0) {
                return new ft(this.b);
            }

            @Override
            public io<ft<T>, ?> a() {
                return a.this;
            }

            @Override
            public /* synthetic */ ArgumentType b(ep ep2) {
                return this.a(ep2);
            }
        }
    }
}

