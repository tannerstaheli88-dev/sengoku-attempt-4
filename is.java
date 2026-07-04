/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 */
import com.google.common.collect.Maps;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class is {
    private static final Map<akr, SuggestionProvider<ey>> e = Maps.newHashMap();
    private static final akr f = akr.b("ask_server");
    public static final SuggestionProvider<ey> a = is.a(f, (SuggestionProvider<ey>)((SuggestionProvider)($$0, $$1) -> ((ey)$$0.getSource()).a($$0)));
    public static final SuggestionProvider<et> b = is.a(akr.b("all_recipes"), (SuggestionProvider<ey>)((SuggestionProvider)($$0, $$1) -> ey.a(((ey)$$0.getSource()).t(), $$1)));
    public static final SuggestionProvider<et> c = is.a(akr.b("available_sounds"), (SuggestionProvider<ey>)((SuggestionProvider)($$0, $$1) -> ey.a(((ey)$$0.getSource()).s(), $$1)));
    public static final SuggestionProvider<et> d = is.a(akr.b("summonable_entities"), (SuggestionProvider<ey>)((SuggestionProvider)($$02, $$12) -> ey.a(lt.f.t().filter($$1 -> $$1.a(((ey)$$02.getSource()).w()) && $$1.c()), $$12, bsx::a, $$0 -> wz.c(ad.a("entity", bsx.a($$0))))));

    public static <S extends ey> SuggestionProvider<S> a(akr $$0, SuggestionProvider<ey> $$1) {
        if (e.containsKey($$0)) {
            throw new IllegalArgumentException("A command suggestion provider is already registered with the name " + String.valueOf($$0));
        }
        e.put($$0, $$1);
        return new a($$0, $$1);
    }

    public static SuggestionProvider<ey> a(akr $$0) {
        return e.getOrDefault($$0, a);
    }

    public static akr a(SuggestionProvider<ey> $$0) {
        if ($$0 instanceof a) {
            return ((a)$$0).b;
        }
        return f;
    }

    public static SuggestionProvider<ey> b(SuggestionProvider<ey> $$0) {
        if ($$0 instanceof a) {
            return $$0;
        }
        return a;
    }

    protected static class a
    implements SuggestionProvider<ey> {
        private final SuggestionProvider<ey> a;
        final akr b;

        public a(akr $$0, SuggestionProvider<ey> $$1) {
            this.a = $$1;
            this.b = $$0;
        }

        public CompletableFuture<Suggestions> getSuggestions(CommandContext<ey> $$0, SuggestionsBuilder $$1) throws CommandSyntaxException {
            return this.a.getSuggestions($$0, $$1);
        }
    }
}

