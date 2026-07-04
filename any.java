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
 *  com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;

public class any {
    private static final DynamicCommandExceptionType a = new DynamicCommandExceptionType($$0 -> wz.b("commands.ride.not_riding", $$0));
    private static final Dynamic2CommandExceptionType b = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.ride.already_riding", $$0, $$1));
    private static final Dynamic2CommandExceptionType c = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.ride.mount.failure.generic", $$0, $$1));
    private static final SimpleCommandExceptionType d = new SimpleCommandExceptionType((Message)wz.c("commands.ride.mount.failure.cant_ride_players"));
    private static final SimpleCommandExceptionType e = new SimpleCommandExceptionType((Message)wz.c("commands.ride.mount.failure.loop"));
    private static final SimpleCommandExceptionType f = new SimpleCommandExceptionType((Message)wz.c("commands.ride.mount.failure.wrong_dimension"));

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("ride").requires($$0 -> $$0.c(2))).then(((RequiredArgumentBuilder)eu.a("target", fg.a()).then(eu.a("mount").then(eu.a("vehicle", fg.a()).executes($$0 -> any.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), fg.a((CommandContext<et>)$$0, "vehicle")))))).then(eu.a("dismount").executes($$0 -> any.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"))))));
    }

    private static int a(et $$0, bsr $$12, bsr $$2) throws CommandSyntaxException {
        bsr $$3 = $$12.dc();
        if ($$3 != null) {
            throw b.create((Object)$$12.S_(), (Object)$$3.S_());
        }
        if ($$2.am() == bsx.by) {
            throw d.create();
        }
        if ($$12.cU().anyMatch($$1 -> $$1 == $$2)) {
            throw e.create();
        }
        if ($$12.dO() != $$2.dO()) {
            throw f.create();
        }
        if (!$$12.a($$2, true)) {
            throw c.create((Object)$$12.S_(), (Object)$$2.S_());
        }
        $$0.a(() -> wz.a("commands.ride.mount.success", $$12.S_(), $$2.S_()), true);
        return 1;
    }

    private static int a(et $$0, bsr $$1) throws CommandSyntaxException {
        bsr $$2 = $$1.dc();
        if ($$2 == null) {
            throw a.create((Object)$$1.S_());
        }
        $$1.ad();
        $$0.a(() -> wz.a("commands.ride.dismount.success", $$1.S_(), $$2.S_()), true);
        return 1;
    }
}

