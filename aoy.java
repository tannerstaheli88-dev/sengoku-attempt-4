/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Collection;
import java.util.function.Function;

public class aoy {
    public static void a(CommandDispatcher<et> $$02, ep $$1) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("title").requires($$0 -> $$0.c(2))).then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("targets", fg.d()).then(eu.a("clear").executes($$0 -> aoy.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"))))).then(eu.a("reset").executes($$0 -> aoy.b((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"))))).then(eu.a("title").then(eu.a("title", fc.a($$1)).executes($$0 -> aoy.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), fc.a((CommandContext<et>)$$0, "title"), "title", afm::new))))).then(eu.a("subtitle").then(eu.a("title", fc.a($$1)).executes($$0 -> aoy.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), fc.a((CommandContext<et>)$$0, "title"), "subtitle", afk::new))))).then(eu.a("actionbar").then(eu.a("title", fc.a($$1)).executes($$0 -> aoy.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), fc.a((CommandContext<et>)$$0, "title"), "actionbar", aen::new))))).then(eu.a("times").then(eu.a("fadeIn", gi.a()).then(eu.a("stay", gi.a()).then(eu.a("fadeOut", gi.a()).executes($$0 -> aoy.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"fadeIn"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"stay"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"fadeOut")))))))));
    }

    private static int a(et $$0, Collection<aqv> $$1) {
        acl $$2 = new acl(false);
        for (aqv $$3 : $$1) {
            $$3.c.b($$2);
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.title.cleared.single", ((aqv)$$1.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.title.cleared.multiple", $$1.size()), true);
        }
        return $$1.size();
    }

    private static int b(et $$0, Collection<aqv> $$1) {
        acl $$2 = new acl(true);
        for (aqv $$3 : $$1) {
            $$3.c.b($$2);
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.title.reset.single", ((aqv)$$1.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.title.reset.multiple", $$1.size()), true);
        }
        return $$1.size();
    }

    private static int a(et $$0, Collection<aqv> $$1, wz $$2, String $$3, Function<wz, zg<?>> $$4) throws CommandSyntaxException {
        for (aqv $$5 : $$1) {
            $$5.c.b($$4.apply(xc.a($$0, $$2, (bsr)$$5, 0)));
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.title.show." + $$3 + ".single", ((aqv)$$1.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.title.show." + $$3 + ".multiple", $$1.size()), true);
        }
        return $$1.size();
    }

    private static int a(et $$0, Collection<aqv> $$1, int $$2, int $$3, int $$4) {
        afn $$5 = new afn($$2, $$3, $$4);
        for (aqv $$6 : $$1) {
            $$6.c.b($$5);
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.title.times.single", ((aqv)$$1.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.title.times.multiple", $$1.size()), true);
        }
        return $$1.size();
    }
}

