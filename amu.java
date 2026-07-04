/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.brigadier.tree.CommandNode
 *  com.mojang.brigadier.tree.LiteralCommandNode
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.util.Collection;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.ToIntFunction;

public class amu {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.experience.set.points.invalid"));

    public static void a(CommandDispatcher<et> $$02) {
        LiteralCommandNode $$1 = $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("experience").requires($$0 -> $$0.c(2))).then(eu.a("add").then(eu.a("targets", fg.d()).then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("amount", IntegerArgumentType.integer()).executes($$0 -> amu.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"amount"), amu$a.a))).then(eu.a("points").executes($$0 -> amu.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"amount"), amu$a.a)))).then(eu.a("levels").executes($$0 -> amu.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"amount"), amu$a.b))))))).then(eu.a("set").then(eu.a("targets", fg.d()).then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("amount", IntegerArgumentType.integer((int)0)).executes($$0 -> amu.b((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"amount"), amu$a.a))).then(eu.a("points").executes($$0 -> amu.b((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"amount"), amu$a.a)))).then(eu.a("levels").executes($$0 -> amu.b((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"amount"), amu$a.b))))))).then(eu.a("query").then(((RequiredArgumentBuilder)eu.a("targets", fg.c()).then(eu.a("points").executes($$0 -> amu.a((et)$$0.getSource(), fg.e((CommandContext<et>)$$0, "targets"), amu$a.a)))).then(eu.a("levels").executes($$0 -> amu.a((et)$$0.getSource(), fg.e((CommandContext<et>)$$0, "targets"), amu$a.b))))));
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("xp").requires($$0 -> $$0.c(2))).redirect((CommandNode)$$1));
    }

    private static int a(et $$0, aqv $$1, a $$2) {
        int $$3 = $$2.f.applyAsInt($$1);
        $$0.a(() -> wz.a("commands.experience.query." + $$0.e, $$1.S_(), $$3), false);
        return $$3;
    }

    private static int a(et $$0, Collection<? extends aqv> $$1, int $$2, a $$3) {
        for (aqv aqv2 : $$1) {
            $$3.c.accept(aqv2, $$2);
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.experience.add." + $$0.e + ".success.single", $$1, ((aqv)$$2.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.experience.add." + $$0.e + ".success.multiple", $$1, $$2.size()), true);
        }
        return $$1.size();
    }

    private static int b(et $$0, Collection<? extends aqv> $$1, int $$2, a $$3) throws CommandSyntaxException {
        int $$4 = 0;
        for (aqv aqv2 : $$1) {
            if (!$$3.d.test(aqv2, $$2)) continue;
            ++$$4;
        }
        if ($$4 == 0) {
            throw a.create();
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.experience.set." + $$0.e + ".success.single", $$1, ((aqv)$$2.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.experience.set." + $$0.e + ".success.multiple", $$1, $$2.size()), true);
        }
        return $$1.size();
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a("points", cmx::d, ($$0, $$1) -> {
            if ($$1 >= $$0.gh()) {
                return false;
            }
            $$0.a((int)$$1);
            return true;
        }, $$0 -> ayo.d($$0.cs * (float)$$0.gh()));
        public static final /* enum */ a b = new a("levels", aqv::c, ($$0, $$1) -> {
            $$0.b((int)$$1);
            return true;
        }, $$0 -> $$0.cq);
        public final BiConsumer<aqv, Integer> c;
        public final BiPredicate<aqv, Integer> d;
        public final String e;
        final ToIntFunction<aqv> f;
        private static final /* synthetic */ a[] g;

        public static a[] values() {
            return (a[])g.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0, BiConsumer<aqv, Integer> $$1, BiPredicate<aqv, Integer> $$2, ToIntFunction<aqv> $$3) {
            this.c = $$1;
            this.e = $$0;
            this.d = $$2;
            this.f = $$3;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b};
        }

        static {
            g = amu$a.a();
        }
    }
}

