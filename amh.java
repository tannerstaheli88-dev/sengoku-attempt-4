/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.arguments.FloatArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;

public class amh {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.damage.invulnerable"));

    public static void a(CommandDispatcher<et> $$02, ep $$1) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("damage").requires($$0 -> $$0.c(2))).then(eu.a("target", fg.a()).then(((RequiredArgumentBuilder)eu.a("amount", FloatArgumentType.floatArg((float)0.0f)).executes($$0 -> amh.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), FloatArgumentType.getFloat((CommandContext)$$0, (String)"amount"), ((et)$$0.getSource()).e().aj().o()))).then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("damageType", fs.a($$1, lu.s)).executes($$0 -> amh.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), FloatArgumentType.getFloat((CommandContext)$$0, (String)"amount"), new brk(fs.a((CommandContext<et>)$$0, "damageType", lu.s))))).then(eu.a("at").then(eu.a("location", gw.a()).executes($$0 -> amh.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), FloatArgumentType.getFloat((CommandContext)$$0, (String)"amount"), new brk(fs.a((CommandContext<et>)$$0, "damageType", lu.s), gw.a((CommandContext<et>)$$0, "location"))))))).then(eu.a("by").then(((RequiredArgumentBuilder)eu.a("entity", fg.a()).executes($$0 -> amh.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), FloatArgumentType.getFloat((CommandContext)$$0, (String)"amount"), new brk(fs.a((CommandContext<et>)$$0, "damageType", lu.s), fg.a((CommandContext<et>)$$0, "entity"))))).then(eu.a("from").then(eu.a("cause", fg.a()).executes($$0 -> amh.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), FloatArgumentType.getFloat((CommandContext)$$0, (String)"amount"), new brk(fs.a((CommandContext<et>)$$0, "damageType", lu.s), fg.a((CommandContext<et>)$$0, "entity"), fg.a((CommandContext<et>)$$0, "cause"))))))))))));
    }

    private static int a(et $$0, bsr $$1, float $$2, brk $$3) throws CommandSyntaxException {
        if ($$1.a($$3, $$2)) {
            $$0.a(() -> wz.a("commands.damage.success", Float.valueOf($$2), $$1.S_()), true);
            return 1;
        }
        throw a.create();
    }
}

