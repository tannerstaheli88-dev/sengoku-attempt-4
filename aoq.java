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

public class aoq {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.summon.failed"));
    private static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("commands.summon.failed.uuid"));
    private static final SimpleCommandExceptionType c = new SimpleCommandExceptionType((Message)wz.c("commands.summon.invalidPosition"));

    public static void a(CommandDispatcher<et> $$02, ep $$1) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("summon").requires($$0 -> $$0.c(2))).then(((RequiredArgumentBuilder)eu.a("entity", fs.a($$1, lu.z)).suggests(is.d).executes($$0 -> aoq.b((et)$$0.getSource(), fs.e((CommandContext<et>)$$0, "entity"), ((et)$$0.getSource()).d(), new ub(), true))).then(((RequiredArgumentBuilder)eu.a("pos", gw.a()).executes($$0 -> aoq.b((et)$$0.getSource(), fs.e((CommandContext<et>)$$0, "entity"), gw.a((CommandContext<et>)$$0, "pos"), new ub(), true))).then(eu.a("nbt", fd.a()).executes($$0 -> aoq.b((et)$$0.getSource(), fs.e((CommandContext<et>)$$0, "entity"), gw.a((CommandContext<et>)$$0, "pos"), fd.a($$0, "nbt"), false))))));
    }

    public static bsr a(et $$0, jm.c<bsx<?>> $$12, exc $$2, ub $$3, boolean $$4) throws CommandSyntaxException {
        jd $$5 = jd.a($$2);
        if (!dcw.l($$5)) {
            throw c.create();
        }
        ub $$6 = $$3.i();
        $$6.a("id", $$12.h().a().toString());
        aqu $$7 = $$0.e();
        bsr $$8 = bsx.a($$6, $$7, $$1 -> {
            $$1.b($$0.c, $$0.d, $$0.e, $$1.dE(), $$1.dG());
            return $$1;
        });
        if ($$8 == null) {
            throw a.create();
        }
        if ($$4 && $$8 instanceof btp) {
            ((btp)$$8).a((ddl)$$0.e(), $$0.e().d_($$8.do()), btr.n, null);
        }
        if (!$$7.e($$8)) {
            throw b.create();
        }
        return $$8;
    }

    private static int b(et $$0, jm.c<bsx<?>> $$1, exc $$2, ub $$3, boolean $$4) throws CommandSyntaxException {
        bsr $$5 = aoq.a($$0, $$1, $$2, $$3, $$4);
        $$0.a(() -> wz.a("commands.summon.success", $$5.S_()), true);
        return 1;
    }
}

