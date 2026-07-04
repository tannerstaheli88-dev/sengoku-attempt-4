/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.brigadier.ImmutableStringReader
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 */
import com.google.gson.JsonObject;
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.function.Supplier;
import net.minecraft.server.MinecraftServer;

public class fy
implements ArgumentType<b> {
    public static final SuggestionProvider<et> a = ($$0, $$12) -> {
        StringReader $$2 = new StringReader($$12.getInput());
        $$2.setCursor($$12.getStart());
        hj $$3 = new hj($$2, hj.a((et)$$0.getSource()));
        try {
            $$3.t();
        }
        catch (CommandSyntaxException commandSyntaxException) {
            // empty catch block
        }
        return $$3.a($$12, $$1 -> ey.b(((et)$$0.getSource()).q(), $$1));
    };
    private static final Collection<String> b = Arrays.asList("Player", "0123", "*", "@e");
    private static final SimpleCommandExceptionType c = new SimpleCommandExceptionType((Message)wz.c("argument.scoreHolder.empty"));
    final boolean d;

    public fy(boolean $$0) {
        this.d = $$0;
    }

    public static eyf a(CommandContext<et> $$0, String $$1) throws CommandSyntaxException {
        return fy.b($$0, $$1).iterator().next();
    }

    public static Collection<eyf> b(CommandContext<et> $$0, String $$1) throws CommandSyntaxException {
        return fy.a($$0, $$1, Collections::emptyList);
    }

    public static Collection<eyf> c(CommandContext<et> $$0, String $$1) throws CommandSyntaxException {
        return fy.a($$0, $$1, ((et)$$0.getSource()).l().aK()::e);
    }

    public static Collection<eyf> a(CommandContext<et> $$0, String $$1, Supplier<Collection<eyf>> $$2) throws CommandSyntaxException {
        Collection<eyf> $$3 = ((b)$$0.getArgument($$1, b.class)).getNames((et)$$0.getSource(), $$2);
        if ($$3.isEmpty()) {
            throw fg.d.create();
        }
        return $$3;
    }

    public static fy a() {
        return new fy(false);
    }

    public static fy b() {
        return new fy(true);
    }

    public b a(StringReader $$0) throws CommandSyntaxException {
        return this.a($$0, true);
    }

    public <S> b a(StringReader $$0, S $$1) throws CommandSyntaxException {
        return this.a($$0, hj.a($$1));
    }

    private b a(StringReader $$02, boolean $$12) throws CommandSyntaxException {
        if ($$02.canRead() && $$02.peek() == '@') {
            hj $$22 = new hj($$02, $$12);
            hi $$32 = $$22.t();
            if (!this.d && $$32.a() > 1) {
                throw fg.a.createWithContext((ImmutableStringReader)$$02);
            }
            return new c($$32);
        }
        int $$4 = $$02.getCursor();
        while ($$02.canRead() && $$02.peek() != ' ') {
            $$02.skip();
        }
        String $$5 = $$02.getString().substring($$4, $$02.getCursor());
        if ($$5.equals("*")) {
            return ($$0, $$1) -> {
                Collection $$2 = (Collection)$$1.get();
                if ($$2.isEmpty()) {
                    throw c.create();
                }
                return $$2;
            };
        }
        List<eyf> $$6 = List.of(eyf.c($$5));
        if ($$5.startsWith("#")) {
            return ($$1, $$2) -> $$6;
        }
        try {
            UUID $$7 = UUID.fromString($$5);
            return ($$2, $$3) -> {
                MinecraftServer $$4 = $$2.l();
                bsr $$5 = null;
                ArrayList<bsr> $$6 = null;
                for (aqu $$7 : $$4.K()) {
                    bsr $$8 = $$7.a($$7);
                    if ($$8 == null) continue;
                    if ($$5 == null) {
                        $$5 = $$8;
                        continue;
                    }
                    if ($$6 == null) {
                        $$6 = new ArrayList<bsr>();
                        $$6.add($$5);
                    }
                    $$6.add($$8);
                }
                if ($$6 != null) {
                    return $$6;
                }
                if ($$5 != null) {
                    return List.of($$5);
                }
                return $$6;
            };
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return ($$2, $$3) -> {
                MinecraftServer $$4 = $$2.l();
                aqv $$5 = $$4.ah().a($$5);
                if ($$5 != null) {
                    return List.of($$5);
                }
                return $$6;
            };
        }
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
    public static interface b {
        public Collection<eyf> getNames(et var1, Supplier<Collection<eyf>> var2) throws CommandSyntaxException;
    }

    public static class c
    implements b {
        private final hi a;

        public c(hi $$0) {
            this.a = $$0;
        }

        @Override
        public Collection<eyf> getNames(et $$0, Supplier<Collection<eyf>> $$1) throws CommandSyntaxException {
            List<? extends bsr> $$2 = this.a.b($$0);
            if ($$2.isEmpty()) {
                throw fg.d.create();
            }
            return List.copyOf($$2);
        }
    }

    public static class fy$a
    implements io<fy, a> {
        private static final byte a = 1;

        @Override
        public void a(a $$0, vw $$1) {
            int $$2 = 0;
            if ($$0.b) {
                $$2 |= 1;
            }
            $$1.k($$2);
        }

        @Override
        public a a(vw $$0) {
            byte $$1 = $$0.readByte();
            boolean $$2 = ($$1 & 1) != 0;
            return new a($$2);
        }

        @Override
        public void a(a $$0, JsonObject $$1) {
            $$1.addProperty("amount", $$0.b ? "multiple" : "single");
        }

        @Override
        public a a(fy $$0) {
            return new a($$0.d);
        }

        @Override
        public /* synthetic */ io.a b(vw vw2) {
            return this.a(vw2);
        }

        public final class a
        implements io.a<fy> {
            final boolean b;

            a(boolean $$1) {
                this.b = $$1;
            }

            public fy a(ep $$0) {
                return new fy(this.b);
            }

            @Override
            public io<fy, ?> a() {
                return a.this;
            }

            @Override
            public /* synthetic */ ArgumentType b(ep ep2) {
                return this.a(ep2);
            }
        }
    }
}

