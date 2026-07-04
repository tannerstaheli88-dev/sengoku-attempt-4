/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;

public class amn {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.b("Source is not a mob"));
    private static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.b("Path not found"));
    private static final SimpleCommandExceptionType c = new SimpleCommandExceptionType((Message)wz.b("Target not reached"));

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("debugpath").requires($$0 -> $$0.c(2))).then(eu.a("to", gp.a()).executes($$0 -> amn.a((et)$$0.getSource(), gp.a((CommandContext<et>)$$0, "to")))));
    }

    private static int a(et $$0, jd $$1) throws CommandSyntaxException {
        bsr $$2 = $$0.f();
        if (!($$2 instanceof btp)) {
            throw a.create();
        }
        btp $$3 = (btp)$$2;
        ccz $$4 = new ccz($$3, $$0.e());
        eps $$5 = ((cda)$$4).a($$1, 0);
        agf.a((dcw)$$0.e(), $$3, $$5, $$4.q());
        if ($$5 == null) {
            throw b.create();
        }
        if (!$$5.j()) {
            throw c.create();
        }
        $$0.a(() -> wz.b("Made path"), true);
        return 1;
    }
}

