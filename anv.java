/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Collection;
import java.util.Collections;

public class anv {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.recipe.give.failed"));
    private static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("commands.recipe.take.failed"));

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("recipe").requires($$0 -> $$0.c(2))).then(eu.a("give").then(((RequiredArgumentBuilder)eu.a("targets", fg.d()).then(eu.a("recipe", fu.a()).suggests(is.b).executes($$0 -> anv.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), Collections.singleton(fu.b((CommandContext<et>)$$0, "recipe")))))).then(eu.a("*").executes($$0 -> anv.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), ((et)$$0.getSource()).l().aJ().d())))))).then(eu.a("take").then(((RequiredArgumentBuilder)eu.a("targets", fg.d()).then(eu.a("recipe", fu.a()).suggests(is.b).executes($$0 -> anv.b((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), Collections.singleton(fu.b((CommandContext<et>)$$0, "recipe")))))).then(eu.a("*").executes($$0 -> anv.b((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), ((et)$$0.getSource()).l().aJ().d()))))));
    }

    private static int a(et $$0, Collection<aqv> $$1, Collection<czb<?>> $$2) throws CommandSyntaxException {
        int $$3 = 0;
        for (aqv $$4 : $$1) {
            $$3 += $$4.a($$2);
        }
        if ($$3 == 0) {
            throw a.create();
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.recipe.give.success.single", $$2.size(), ((aqv)$$1.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.recipe.give.success.multiple", $$2.size(), $$1.size()), true);
        }
        return $$3;
    }

    private static int b(et $$0, Collection<aqv> $$1, Collection<czb<?>> $$2) throws CommandSyntaxException {
        int $$3 = 0;
        for (aqv $$4 : $$1) {
            $$3 += $$4.b($$2);
        }
        if ($$3 == 0) {
            throw b.create();
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.recipe.take.success.single", $$2.size(), ((aqv)$$1.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.recipe.take.success.multiple", $$2.size(), $$1.size()), true);
        }
        return $$3;
    }
}

