/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.ParseResults
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.context.CommandContextBuilder
 *  com.mojang.brigadier.context.ContextChain
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 *  com.mojang.brigadier.tree.CommandNode
 *  com.mojang.brigadier.tree.RootCommandNode
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Maps;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.CommandContextBuilder;
import com.mojang.brigadier.context.ContextChain;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import com.mojang.logging.LogUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;

public class eu {
    private static final ThreadLocal<hs<et>> f = new ThreadLocal();
    private static final Logger g = LogUtils.getLogger();
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    private final CommandDispatcher<et> h = new CommandDispatcher();

    public eu(a $$0, ep $$1) {
        aly.a(this.h);
        alz.a(this.h, $$1);
        amt.a(this.h, $$1);
        amd.a(this.h, $$1);
        amf.a(this.h, $$1);
        amg.a(this.h, $$1);
        amh.a(this.h, $$1);
        aph.a(this.h);
        ami.a(this.h);
        amk.a(this.h);
        amo.a(this.h);
        amp.a(this.h);
        amq.a(this.h, $$1);
        amr.a(this.h);
        ams.a(this.h, $$1);
        amu.a(this.h);
        amw.a(this.h, $$1);
        amv.a(this.h, $$1);
        amx.a(this.h);
        amy.a(this.h);
        amz.a(this.h);
        ana.a(this.h);
        anb.a(this.h, $$1);
        anc.a(this.h);
        and.a(this.h, $$1);
        anf.a(this.h);
        ang.a(this.h);
        anh.a(this.h);
        ani.a(this.h, $$1);
        anj.a(this.h, $$1);
        ank.a(this.h);
        ano.a(this.h, $$1);
        anq.a(this.h);
        anr.a(this.h);
        anu.a(this.h);
        anw.a(this.h);
        anv.a(this.h);
        anx.a(this.h);
        any.a(this.h);
        aoc.a(this.h);
        aod.a(this.h);
        aoe.a(this.h, $$1);
        aof.a(this.h, $$0 != eu$a.c);
        aoh.a(this.h, $$1);
        aoj.a(this.h);
        aok.a(this.h);
        aom.a(this.h);
        aon.a(this.h);
        aop.a(this.h);
        aoq.a(this.h, $$1);
        aor.a(this.h);
        aos.a(this.h, $$1);
        aot.a(this.h);
        aou.a(this.h);
        aov.a(this.h, $$1);
        aow.a(this.h);
        aox.a(this.h);
        aoy.a(this.h, $$1);
        apa.a(this.h);
        apc.a(this.h);
        ape.a(this.h);
        if (bnl.f.d()) {
            ane.a(this.h);
        }
        if (ab.aV) {
            tp.a(this.h);
            ant.a(this.h, $$1);
            amn.a(this.h);
            amm.a(this.h);
            apb.a(this.h);
            aol.a(this.h);
            aog.a(this.h);
            if ($$0.e) {
                aml.a(this.h);
            }
        }
        if ($$0.e) {
            ama.a(this.h);
            amb.a(this.h);
            amc.a(this.h);
            amj.a(this.h);
            anl.a(this.h);
            anm.a(this.h);
            ann.a(this.h);
            anp.a(this.h);
            anz.a(this.h);
            aoa.a(this.h);
            aob.a(this.h);
            aoi.a(this.h);
            aoo.a(this.h);
            aoz.a(this.h);
            apd.a(this.h);
        }
        if ($$0.d) {
            ans.a(this.h);
        }
        this.h.setConsumer(ev.b_());
    }

    public static <S> ParseResults<S> a(ParseResults<S> $$0, UnaryOperator<S> $$1) {
        CommandContextBuilder $$2 = $$0.getContext();
        CommandContextBuilder $$3 = $$2.withSource($$1.apply($$2.getSource()));
        return new ParseResults($$3, $$0.getReader(), $$0.getExceptions());
    }

    public void a(et $$0, String $$1) {
        $$1 = $$1.startsWith("/") ? $$1.substring(1) : $$1;
        this.a((ParseResults<et>)this.h.parse($$1, (Object)$$0), $$1);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(ParseResults<et> $$0, String $$12) {
        et $$2 = (et)$$0.getContext().getSource();
        $$2.l().aT().a(() -> "/" + $$12);
        ContextChain<et> $$32 = eu.a($$0, $$12, $$2);
        try {
            if ($$32 != null) {
                eu.a($$2, (hs<et> $$3) -> hs.a($$3, $$12, $$32, $$2, eq.a));
            }
        }
        catch (Exception $$4) {
            xn $$5 = wz.b($$4.getMessage() == null ? $$4.getClass().getName() : $$4.getMessage());
            if (g.isDebugEnabled()) {
                g.error("Command exception: /{}", (Object)$$12, (Object)$$4);
                StackTraceElement[] $$6 = $$4.getStackTrace();
                for (int $$7 = 0; $$7 < Math.min($$6.length, 3); ++$$7) {
                    $$5.f("\n\n").f($$6[$$7].getMethodName()).f("\n ").f($$6[$$7].getFileName()).f(":").f(String.valueOf($$6[$$7].getLineNumber()));
                }
            }
            $$2.b(wz.c("command.failed").a($$1 -> $$1.a(new xf(xf.a.a, $$5))));
            if (ab.aV) {
                $$2.b(wz.b(ad.c($$4)));
                g.error("'/{}' threw an exception", (Object)$$12, (Object)$$4);
            }
        }
        finally {
            $$2.l().aT().c();
        }
    }

    @Nullable
    private static ContextChain<et> a(ParseResults<et> $$0, String $$12, et $$2) {
        try {
            eu.a($$0);
            return (ContextChain)ContextChain.tryFlatten((CommandContext)$$0.getContext().build($$12)).orElseThrow(() -> CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownCommand().createWithContext($$0.getReader()));
        }
        catch (CommandSyntaxException $$3) {
            $$2.b(xc.a($$3.getRawMessage()));
            if ($$3.getInput() != null && $$3.getCursor() >= 0) {
                int $$4 = Math.min($$3.getInput().length(), $$3.getCursor());
                xn $$5 = wz.i().a(n.h).a($$1 -> $$1.a(new wx(wx.a.d, "/" + $$12)));
                if ($$4 > 10) {
                    $$5.b(wy.u);
                }
                $$5.f($$3.getInput().substring(Math.max(0, $$4 - 10), $$4));
                if ($$4 < $$3.getInput().length()) {
                    xn $$6 = wz.b($$3.getInput().substring($$4)).a(n.m, n.t);
                    $$5.b($$6);
                }
                $$5.b(wz.c("command.context.here").a(n.m, n.u));
                $$2.b($$5);
            }
            return null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void a(et $$0, Consumer<hs<et>> $$1) {
        block9: {
            boolean $$4;
            MinecraftServer $$2 = $$0.l();
            hs<et> $$3 = f.get();
            boolean bl2 = $$4 = $$3 == null;
            if ($$4) {
                int $$5 = Math.max(1, $$2.aM().c(dcs.x));
                int $$6 = $$2.aM().c(dcs.y);
                try (hs $$7 = new hs($$5, $$6, $$2.aT());){
                    f.set($$7);
                    $$1.accept($$7);
                    $$7.a();
                    break block9;
                }
                finally {
                    f.set(null);
                }
            }
            $$1.accept($$3);
        }
    }

    public void a(aqv $$0) {
        HashMap $$1 = Maps.newHashMap();
        RootCommandNode $$2 = new RootCommandNode();
        $$1.put(this.h.getRoot(), $$2);
        this.a((CommandNode<et>)this.h.getRoot(), (CommandNode<ey>)$$2, $$0.dg(), $$1);
        $$0.c.b(new acn((RootCommandNode<ey>)$$2));
    }

    private void a(CommandNode<et> $$02, CommandNode<ey> $$1, et $$2, Map<CommandNode<et>, CommandNode<ey>> $$3) {
        for (CommandNode $$4 : $$02.getChildren()) {
            RequiredArgumentBuilder $$6;
            if (!$$4.canUse((Object)$$2)) continue;
            ArgumentBuilder $$5 = $$4.createBuilder();
            $$5.requires($$0 -> true);
            if ($$5.getCommand() != null) {
                $$5.executes($$0 -> 0);
            }
            if ($$5 instanceof RequiredArgumentBuilder && ($$6 = (RequiredArgumentBuilder)$$5).getSuggestionsProvider() != null) {
                $$6.suggests(is.b((SuggestionProvider<ey>)$$6.getSuggestionsProvider()));
            }
            if ($$5.getRedirect() != null) {
                $$5.redirect($$3.get($$5.getRedirect()));
            }
            CommandNode $$7 = $$5.build();
            $$3.put((CommandNode<et>)$$4, (CommandNode<ey>)$$7);
            $$1.addChild($$7);
            if ($$4.getChildren().isEmpty()) continue;
            this.a((CommandNode<et>)$$4, (CommandNode<ey>)$$7, $$2, $$3);
        }
    }

    public static LiteralArgumentBuilder<et> a(String $$0) {
        return LiteralArgumentBuilder.literal((String)$$0);
    }

    public static <T> RequiredArgumentBuilder<et, T> a(String $$0, ArgumentType<T> $$1) {
        return RequiredArgumentBuilder.argument((String)$$0, $$1);
    }

    public static Predicate<String> a(b $$0) {
        return $$1 -> {
            try {
                $$0.parse(new StringReader($$1));
                return true;
            }
            catch (CommandSyntaxException $$2) {
                return false;
            }
        };
    }

    public CommandDispatcher<et> a() {
        return this.h;
    }

    public static <S> void a(ParseResults<S> $$0) throws CommandSyntaxException {
        CommandSyntaxException $$1 = eu.b($$0);
        if ($$1 != null) {
            throw $$1;
        }
    }

    @Nullable
    public static <S> CommandSyntaxException b(ParseResults<S> $$0) {
        if (!$$0.getReader().canRead()) {
            return null;
        }
        if ($$0.getExceptions().size() == 1) {
            return (CommandSyntaxException)((Object)$$0.getExceptions().values().iterator().next());
        }
        if ($$0.getContext().getRange().isEmpty()) {
            return CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownCommand().createWithContext($$0.getReader());
        }
        return CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownArgument().createWithContext($$0.getReader());
    }

    public static ep a(final jo.a $$0) {
        return new ep(){

            @Override
            public Stream<akq<? extends jz<?>>> a() {
                return $$0.a();
            }

            @Override
            public <T> Optional<jo.b<T>> a(akq<? extends jz<? extends T>> $$02) {
                return $$0.a($$02).map(this::a);
            }

            private <T> jo.b.a<T> a(final jo.b<T> $$02) {
                return new jo.b.a<T>(this){

                    @Override
                    public jo.b<T> a() {
                        return $$02;
                    }

                    @Override
                    public Optional<jq.c<T>> a(awu<T> $$0) {
                        return Optional.of(this.b($$0));
                    }

                    @Override
                    public jq.c<T> b(awu<T> $$0) {
                        Optional<jq.c<jq.c>> $$1 = this.a().a($$0);
                        return $$1.orElseGet(() -> jq.a(this.a(), $$0));
                    }
                };
            }
        };
    }

    public static void b() {
        ep $$02 = eu.a(pd.a());
        CommandDispatcher<et> $$12 = new eu(eu$a.a, $$02).a();
        RootCommandNode $$22 = $$12.getRoot();
        $$12.findAmbiguities(($$1, $$2, $$3, $$4) -> g.warn("Ambiguity between arguments {} and {} with inputs: {}", new Object[]{$$12.getPath($$2), $$12.getPath($$3), $$4}));
        Set<ArgumentType<?>> $$32 = iq.a($$22);
        Set $$42 = $$32.stream().filter($$0 -> !ip.a($$0.getClass())).collect(Collectors.toSet());
        if (!$$42.isEmpty()) {
            g.warn("Missing type registration for following arguments:\n {}", (Object)$$42.stream().map($$0 -> "\t" + String.valueOf($$0)).collect(Collectors.joining(",\n")));
            throw new IllegalStateException("Unregistered argument types");
        }
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(true, true);
        public static final /* enum */ a b = new a(false, true);
        public static final /* enum */ a c = new a(true, false);
        final boolean d;
        final boolean e;
        private static final /* synthetic */ a[] f;

        public static a[] values() {
            return (a[])f.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(boolean $$0, boolean $$1) {
            this.d = $$0;
            this.e = $$1;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c};
        }

        static {
            f = eu$a.a();
        }
    }

    @FunctionalInterface
    public static interface b {
        public void parse(StringReader var1) throws CommandSyntaxException;
    }
}

