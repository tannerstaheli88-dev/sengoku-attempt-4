/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 */
import com.mojang.brigadier.Message;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class gp
implements ArgumentType<gr> {
    private static final Collection<String> d = Arrays.asList("0 0 0", "~ ~ ~", "^ ^ ^", "^1 ^ ^-5", "~0.5 ~1 ~-5");
    public static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("argument.pos.unloaded"));
    public static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("argument.pos.outofworld"));
    public static final SimpleCommandExceptionType c = new SimpleCommandExceptionType((Message)wz.c("argument.pos.outofbounds"));

    public static gp a() {
        return new gp();
    }

    public static jd a(CommandContext<et> $$0, String $$1) throws CommandSyntaxException {
        aqu $$2 = ((et)$$0.getSource()).e();
        return gp.a($$0, $$2, $$1);
    }

    public static jd a(CommandContext<et> $$0, aqu $$1, String $$2) throws CommandSyntaxException {
        jd $$3 = gp.b($$0, $$2);
        if (!$$1.B($$3)) {
            throw a.create();
        }
        if (!$$1.k($$3)) {
            throw b.create();
        }
        return $$3;
    }

    public static jd b(CommandContext<et> $$0, String $$1) {
        return ((gr)$$0.getArgument($$1, gr.class)).c((et)$$0.getSource());
    }

    public static jd c(CommandContext<et> $$0, String $$1) throws CommandSyntaxException {
        jd $$2 = gp.b($$0, $$1);
        if (!dcw.l($$2)) {
            throw c.create();
        }
        return $$2;
    }

    public gr a(StringReader $$0) throws CommandSyntaxException {
        if ($$0.canRead() && $$0.peek() == '^') {
            return gs.a($$0);
        }
        return gy.a($$0);
    }

    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> $$0, SuggestionsBuilder $$1) {
        if ($$0.getSource() instanceof ey) {
            Collection<ey.b> $$4;
            String $$2 = $$1.getRemaining();
            if (!$$2.isEmpty() && $$2.charAt(0) == '^') {
                Set<ey.b> $$3 = Collections.singleton(ey.b.a);
            } else {
                $$4 = ((ey)$$0.getSource()).B();
            }
            return ey.a($$2, $$4, $$1, eu.a(this::a));
        }
        return Suggestions.empty();
    }

    public Collection<String> getExamples() {
        return d;
    }

    public /* synthetic */ Object parse(StringReader stringReader) throws CommandSyntaxException {
        return this.a(stringReader);
    }
}

