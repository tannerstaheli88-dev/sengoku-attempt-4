/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.GameProfile
 *  com.mojang.brigadier.ImmutableStringReader
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 */
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class fi
implements ArgumentType<a> {
    private static final Collection<String> b = Arrays.asList("Player", "0123", "dd12be42-52a9-4a91-a8a1-11c01849e498", "@e");
    public static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("argument.player.unknown"));

    public static Collection<GameProfile> a(CommandContext<et> $$0, String $$1) throws CommandSyntaxException {
        return ((a)$$0.getArgument($$1, a.class)).getNames((et)$$0.getSource());
    }

    public static fi a() {
        return new fi();
    }

    public <S> a a(StringReader $$0, S $$1) throws CommandSyntaxException {
        return fi.a($$0, hj.a($$1));
    }

    public a a(StringReader $$0) throws CommandSyntaxException {
        return fi.a($$0, true);
    }

    private static a a(StringReader $$0, boolean $$12) throws CommandSyntaxException {
        if ($$0.canRead() && $$0.peek() == '@') {
            hj $$2 = new hj($$0, $$12);
            hi $$3 = $$2.t();
            if ($$3.b()) {
                throw fg.c.createWithContext((ImmutableStringReader)$$0);
            }
            return new b($$3);
        }
        int $$4 = $$0.getCursor();
        while ($$0.canRead() && $$0.peek() != ' ') {
            $$0.skip();
        }
        String $$5 = $$0.getString().substring($$4, $$0.getCursor());
        return $$1 -> {
            Optional<GameProfile> $$2 = $$1.l().au().a($$5);
            return Collections.singleton($$2.orElseThrow(() -> ((SimpleCommandExceptionType)a).create()));
        };
    }

    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> $$0, SuggestionsBuilder $$12) {
        Object object = $$0.getSource();
        if (object instanceof ey) {
            ey $$2 = (ey)object;
            StringReader $$3 = new StringReader($$12.getInput());
            $$3.setCursor($$12.getStart());
            hj $$4 = new hj($$3, hj.a($$2));
            try {
                $$4.t();
            }
            catch (CommandSyntaxException commandSyntaxException) {
                // empty catch block
            }
            return $$4.a($$12, $$1 -> ey.b($$2.q(), $$1));
        }
        return Suggestions.empty();
    }

    public Collection<String> getExamples() {
        return b;
    }

    public /* synthetic */ Object parse(StringReader stringReader, Object object) throws CommandSyntaxException {
        return this.a(stringReader, object);
    }

    public /* synthetic */ Object parse(StringReader stringReader) throws CommandSyntaxException {
        return this.a(stringReader);
    }

    @FunctionalInterface
    public static interface a {
        public Collection<GameProfile> getNames(et var1) throws CommandSyntaxException;
    }

    public static class b
    implements a {
        private final hi a;

        public b(hi $$0) {
            this.a = $$0;
        }

        @Override
        public Collection<GameProfile> getNames(et $$0) throws CommandSyntaxException {
            List<aqv> $$1 = this.a.d($$0);
            if ($$1.isEmpty()) {
                throw fg.e.create();
            }
            ArrayList $$2 = Lists.newArrayList();
            for (aqv $$3 : $$1) {
                $$2.add($$3.fX());
            }
            return $$2;
        }
    }
}

