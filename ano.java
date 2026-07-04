/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.arguments.FloatArgumentType
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Collection;

public class ano {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.particle.failed"));

    public static void a(CommandDispatcher<et> $$02, ep $$1) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("particle").requires($$0 -> $$0.c(2))).then(((RequiredArgumentBuilder)eu.a("name", fq.a($$1)).executes($$0 -> ano.a((et)$$0.getSource(), fq.a((CommandContext<et>)$$0, "name"), ((et)$$0.getSource()).d(), exc.b, 0.0f, 0, false, ((et)$$0.getSource()).l().ah().t()))).then(((RequiredArgumentBuilder)eu.a("pos", gw.a()).executes($$0 -> ano.a((et)$$0.getSource(), fq.a((CommandContext<et>)$$0, "name"), gw.a((CommandContext<et>)$$0, "pos"), exc.b, 0.0f, 0, false, ((et)$$0.getSource()).l().ah().t()))).then(eu.a("delta", gw.a(false)).then(eu.a("speed", FloatArgumentType.floatArg((float)0.0f)).then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("count", IntegerArgumentType.integer((int)0)).executes($$0 -> ano.a((et)$$0.getSource(), fq.a((CommandContext<et>)$$0, "name"), gw.a((CommandContext<et>)$$0, "pos"), gw.a((CommandContext<et>)$$0, "delta"), FloatArgumentType.getFloat((CommandContext)$$0, (String)"speed"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"count"), false, ((et)$$0.getSource()).l().ah().t()))).then(((LiteralArgumentBuilder)eu.a("force").executes($$0 -> ano.a((et)$$0.getSource(), fq.a((CommandContext<et>)$$0, "name"), gw.a((CommandContext<et>)$$0, "pos"), gw.a((CommandContext<et>)$$0, "delta"), FloatArgumentType.getFloat((CommandContext)$$0, (String)"speed"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"count"), true, ((et)$$0.getSource()).l().ah().t()))).then(eu.a("viewers", fg.d()).executes($$0 -> ano.a((et)$$0.getSource(), fq.a((CommandContext<et>)$$0, "name"), gw.a((CommandContext<et>)$$0, "pos"), gw.a((CommandContext<et>)$$0, "delta"), FloatArgumentType.getFloat((CommandContext)$$0, (String)"speed"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"count"), true, fg.f((CommandContext<et>)$$0, "viewers")))))).then(((LiteralArgumentBuilder)eu.a("normal").executes($$0 -> ano.a((et)$$0.getSource(), fq.a((CommandContext<et>)$$0, "name"), gw.a((CommandContext<et>)$$0, "pos"), gw.a((CommandContext<et>)$$0, "delta"), FloatArgumentType.getFloat((CommandContext)$$0, (String)"speed"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"count"), false, ((et)$$0.getSource()).l().ah().t()))).then(eu.a("viewers", fg.d()).executes($$0 -> ano.a((et)$$0.getSource(), fq.a((CommandContext<et>)$$0, "name"), gw.a((CommandContext<et>)$$0, "pos"), gw.a((CommandContext<et>)$$0, "delta"), FloatArgumentType.getFloat((CommandContext)$$0, (String)"speed"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"count"), false, fg.f((CommandContext<et>)$$0, "viewers")))))))))));
    }

    private static int a(et $$0, lk $$1, exc $$2, exc $$3, float $$4, int $$5, boolean $$6, Collection<aqv> $$7) throws CommandSyntaxException {
        int $$8 = 0;
        for (aqv $$9 : $$7) {
            if (!$$0.e().a($$9, $$1, $$6, $$2.c, $$2.d, $$2.e, $$5, $$3.c, $$3.d, $$3.e, $$4)) continue;
            ++$$8;
        }
        if ($$8 == 0) {
            throw a.create();
        }
        $$0.a(() -> wz.a("commands.particle.success", new Object[]{lt.i.b($$1.a()).toString()}), true);
        return $$8;
    }
}

