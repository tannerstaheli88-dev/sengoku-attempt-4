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
 *  com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Collection;

public class ams {
    private static final DynamicCommandExceptionType a = new DynamicCommandExceptionType($$0 -> wz.b("commands.enchant.failed.entity", $$0));
    private static final DynamicCommandExceptionType b = new DynamicCommandExceptionType($$0 -> wz.b("commands.enchant.failed.itemless", $$0));
    private static final DynamicCommandExceptionType c = new DynamicCommandExceptionType($$0 -> wz.b("commands.enchant.failed.incompatible", $$0));
    private static final Dynamic2CommandExceptionType d = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.enchant.failed.level", $$0, $$1));
    private static final SimpleCommandExceptionType e = new SimpleCommandExceptionType((Message)wz.c("commands.enchant.failed"));

    public static void a(CommandDispatcher<et> $$02, ep $$1) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("enchant").requires($$0 -> $$0.c(2))).then(eu.a("targets", fg.b()).then(((RequiredArgumentBuilder)eu.a("enchantment", fs.a($$1, lu.aL)).executes($$0 -> ams.a((et)$$0.getSource(), fg.b((CommandContext<et>)$$0, "targets"), fs.g((CommandContext<et>)$$0, "enchantment"), 1))).then(eu.a("level", IntegerArgumentType.integer((int)0)).executes($$0 -> ams.a((et)$$0.getSource(), fg.b((CommandContext<et>)$$0, "targets"), fs.g((CommandContext<et>)$$0, "enchantment"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"level")))))));
    }

    private static int a(et $$0, Collection<? extends bsr> $$1, jm<dac> $$2, int $$3) throws CommandSyntaxException {
        dac $$4 = $$2.a();
        if ($$3 > $$4.e()) {
            throw d.create((Object)$$3, (Object)$$4.e());
        }
        int $$5 = 0;
        for (bsr bsr2 : $$1) {
            if (bsr2 instanceof btn) {
                btn $$7 = (btn)bsr2;
                cuq $$8 = $$7.eT();
                if (!$$8.e()) {
                    if ($$4.c($$8) && dae.a(dae.b($$8).a(), $$2)) {
                        $$8.a($$2, $$3);
                        ++$$5;
                        continue;
                    }
                    if ($$1.size() != 1) continue;
                    throw c.create((Object)$$8.g().n($$8).getString());
                }
                if ($$1.size() != 1) continue;
                throw b.create((Object)$$7.ah().getString());
            }
            if ($$1.size() != 1) continue;
            throw a.create((Object)bsr2.ah().getString());
        }
        if ($$5 == 0) {
            throw e.create();
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.enchant.success.single", dac.a($$1, $$3), ((bsr)$$3.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.enchant.success.multiple", dac.a($$1, $$3), $$3.size()), true);
        }
        return $$5;
    }
}

