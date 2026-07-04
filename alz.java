/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.DoubleArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType
 *  com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;

public class alz {
    private static final DynamicCommandExceptionType a = new DynamicCommandExceptionType($$0 -> wz.b("commands.attribute.failed.entity", $$0));
    private static final Dynamic2CommandExceptionType b = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.attribute.failed.no_attribute", $$0, $$1));
    private static final Dynamic3CommandExceptionType c = new Dynamic3CommandExceptionType(($$0, $$1, $$2) -> wz.b("commands.attribute.failed.no_modifier", $$1, $$0, $$2));
    private static final Dynamic3CommandExceptionType d = new Dynamic3CommandExceptionType(($$0, $$1, $$2) -> wz.b("commands.attribute.failed.modifier_already_present", $$2, $$1, $$0));

    public static void a(CommandDispatcher<et> $$02, ep $$1) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("attribute").requires($$0 -> $$0.c(2))).then(eu.a("target", fg.a()).then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("attribute", fs.a($$1, lu.c)).then(((LiteralArgumentBuilder)eu.a("get").executes($$0 -> alz.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), fs.a((CommandContext<et>)$$0, "attribute"), 1.0))).then(eu.a("scale", DoubleArgumentType.doubleArg()).executes($$0 -> alz.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), fs.a((CommandContext<et>)$$0, "attribute"), DoubleArgumentType.getDouble((CommandContext)$$0, (String)"scale")))))).then(((LiteralArgumentBuilder)eu.a("base").then(eu.a("set").then(eu.a("value", DoubleArgumentType.doubleArg()).executes($$0 -> alz.c((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), fs.a((CommandContext<et>)$$0, "attribute"), DoubleArgumentType.getDouble((CommandContext)$$0, (String)"value")))))).then(((LiteralArgumentBuilder)eu.a("get").executes($$0 -> alz.b((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), fs.a((CommandContext<et>)$$0, "attribute"), 1.0))).then(eu.a("scale", DoubleArgumentType.doubleArg()).executes($$0 -> alz.b((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), fs.a((CommandContext<et>)$$0, "attribute"), DoubleArgumentType.getDouble((CommandContext)$$0, (String)"scale"))))))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("modifier").then(eu.a("add").then(eu.a("id", fu.a()).then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("value", DoubleArgumentType.doubleArg()).then(eu.a("add_value").executes($$0 -> alz.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), fs.a((CommandContext<et>)$$0, "attribute"), fu.c((CommandContext<et>)$$0, "id"), DoubleArgumentType.getDouble((CommandContext)$$0, (String)"value"), buu.a.a)))).then(eu.a("add_multiplied_base").executes($$0 -> alz.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), fs.a((CommandContext<et>)$$0, "attribute"), fu.c((CommandContext<et>)$$0, "id"), DoubleArgumentType.getDouble((CommandContext)$$0, (String)"value"), buu.a.b)))).then(eu.a("add_multiplied_total").executes($$0 -> alz.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), fs.a((CommandContext<et>)$$0, "attribute"), fu.c((CommandContext<et>)$$0, "id"), DoubleArgumentType.getDouble((CommandContext)$$0, (String)"value"), buu.a.c))))))).then(eu.a("remove").then(eu.a("id", fu.a()).executes($$0 -> alz.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), fs.a((CommandContext<et>)$$0, "attribute"), fu.c((CommandContext<et>)$$0, "id")))))).then(eu.a("value").then(eu.a("get").then(((RequiredArgumentBuilder)eu.a("id", fu.a()).executes($$0 -> alz.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), fs.a((CommandContext<et>)$$0, "attribute"), fu.c((CommandContext<et>)$$0, "id"), 1.0))).then(eu.a("scale", DoubleArgumentType.doubleArg()).executes($$0 -> alz.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), fs.a((CommandContext<et>)$$0, "attribute"), fu.c((CommandContext<et>)$$0, "id"), DoubleArgumentType.getDouble((CommandContext)$$0, (String)"scale")))))))))));
    }

    private static bus a(bsr $$0, jm<bur> $$1) throws CommandSyntaxException {
        bus $$2 = alz.a($$0).eS().a($$1);
        if ($$2 == null) {
            throw b.create((Object)$$0.ah(), (Object)alz.a($$1));
        }
        return $$2;
    }

    private static btn a(bsr $$0) throws CommandSyntaxException {
        if (!($$0 instanceof btn)) {
            throw a.create((Object)$$0.ah());
        }
        return (btn)$$0;
    }

    private static btn b(bsr $$0, jm<bur> $$1) throws CommandSyntaxException {
        btn $$2 = alz.a($$0);
        if (!$$2.eS().b($$1)) {
            throw b.create((Object)$$0.ah(), (Object)alz.a($$1));
        }
        return $$2;
    }

    private static int a(et $$0, bsr $$1, jm<bur> $$2, double $$3) throws CommandSyntaxException {
        btn $$4 = alz.b($$1, $$2);
        double $$5 = $$4.g($$2);
        $$0.a(() -> wz.a("commands.attribute.value.get.success", alz.a($$2), $$1.ah(), $$5), false);
        return (int)($$5 * $$3);
    }

    private static int b(et $$0, bsr $$1, jm<bur> $$2, double $$3) throws CommandSyntaxException {
        btn $$4 = alz.b($$1, $$2);
        double $$5 = $$4.h($$2);
        $$0.a(() -> wz.a("commands.attribute.base_value.get.success", alz.a($$2), $$1.ah(), $$5), false);
        return (int)($$5 * $$3);
    }

    private static int a(et $$0, bsr $$1, jm<bur> $$2, akr $$3, double $$4) throws CommandSyntaxException {
        btn $$5 = alz.b($$1, $$2);
        but $$6 = $$5.eS();
        if (!$$6.a($$2, $$3)) {
            throw c.create((Object)$$1.ah(), (Object)alz.a($$2), (Object)$$3);
        }
        double $$7 = $$6.b($$2, $$3);
        $$0.a(() -> wz.a("commands.attribute.modifier.value.get.success", wz.a($$3), alz.a($$2), $$1.ah(), $$7), false);
        return (int)($$7 * $$4);
    }

    private static int c(et $$0, bsr $$1, jm<bur> $$2, double $$3) throws CommandSyntaxException {
        alz.a($$1, $$2).a($$3);
        $$0.a(() -> wz.a("commands.attribute.base_value.set.success", alz.a($$2), $$1.ah(), $$3), false);
        return 1;
    }

    private static int a(et $$0, bsr $$1, jm<bur> $$2, akr $$3, double $$4, buu.a $$5) throws CommandSyntaxException {
        bus $$6 = alz.a($$1, $$2);
        buu $$7 = new buu($$3, $$4, $$5);
        if ($$6.b($$3)) {
            throw d.create((Object)$$1.ah(), (Object)alz.a($$2), (Object)$$3);
        }
        $$6.d($$7);
        $$0.a(() -> wz.a("commands.attribute.modifier.add.success", wz.a($$3), alz.a($$2), $$1.ah()), false);
        return 1;
    }

    private static int a(et $$0, bsr $$1, jm<bur> $$2, akr $$3) throws CommandSyntaxException {
        bus $$4 = alz.a($$1, $$2);
        if ($$4.c($$3)) {
            $$0.a(() -> wz.a("commands.attribute.modifier.remove.success", wz.a($$3), alz.a($$2), $$1.ah()), false);
            return 1;
        }
        throw c.create((Object)$$1.ah(), (Object)alz.a($$2), (Object)$$3);
    }

    private static wz a(jm<bur> $$0) {
        return wz.c($$0.a().c());
    }
}

