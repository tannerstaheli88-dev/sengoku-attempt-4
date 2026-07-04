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
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.datafixers.util.Either
 *  org.apache.commons.lang3.mutable.MutableInt
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.datafixers.util.Either;
import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.apache.commons.lang3.mutable.MutableInt;

public class amv {
    public static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("argument.pos.unloaded"));
    private static final Dynamic2CommandExceptionType b = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.fillbiome.toobig", $$0, $$1));

    public static void a(CommandDispatcher<et> $$03, ep $$1) {
        $$03.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("fillbiome").requires($$0 -> $$0.c(2))).then(eu.a("from", gp.a()).then(eu.a("to", gp.a()).then(((RequiredArgumentBuilder)eu.a("biome", fs.a($$1, lu.aF)).executes($$02 -> amv.a((et)$$02.getSource(), gp.a((CommandContext<et>)$$02, "from"), gp.a((CommandContext<et>)$$02, "to"), fs.a((CommandContext<et>)$$02, "biome", lu.aF), (jm<ddw> $$0) -> true))).then(eu.a("replace").then(eu.a("filter", fw.a($$1, lu.aF)).executes($$0 -> amv.a((et)$$0.getSource(), gp.a((CommandContext<et>)$$0, "from"), gp.a((CommandContext<et>)$$0, "to"), fs.a((CommandContext<et>)$$0, "biome", lu.aF), fw.a((CommandContext<et>)$$0, "filter", lu.aF)::test))))))));
    }

    private static int a(int $$0) {
        return jx.c(jx.a($$0));
    }

    private static jd a(jd $$0) {
        return new jd(amv.a($$0.u()), amv.a($$0.v()), amv.a($$0.w()));
    }

    private static ddz a(MutableInt $$0, duy $$1, ejj $$2, jm<ddw> $$3, Predicate<jm<ddw>> $$4) {
        return ($$5, $$6, $$7, $$8) -> {
            int $$9 = jx.c($$5);
            int $$10 = jx.c($$6);
            int $$11 = jx.c($$7);
            jm<ddw> $$12 = $$1.getNoiseBiome($$5, $$6, $$7);
            if ($$2.d($$9, $$10, $$11) && $$4.test($$12)) {
                $$0.increment();
                return $$3;
            }
            return $$12;
        };
    }

    public static Either<Integer, CommandSyntaxException> a(aqu $$02, jd $$1, jd $$2, jm<ddw> $$3) {
        return amv.a($$02, $$1, $$2, $$3, $$0 -> true, $$0 -> {});
    }

    public static Either<Integer, CommandSyntaxException> a(aqu $$0, jd $$1, jd $$2, jm<ddw> $$3, Predicate<jm<ddw>> $$4, Consumer<Supplier<wz>> $$5) {
        int $$10;
        jd $$7;
        jd $$6 = amv.a($$1);
        ejj $$8 = ejj.a($$6, $$7 = amv.a($$2));
        int $$9 = $$8.d() * $$8.e() * $$8.f();
        if ($$9 > ($$10 = $$0.ab().c(dcs.z))) {
            return Either.right((Object)((Object)b.create((Object)$$10, (Object)$$9)));
        }
        ArrayList<duy> $$11 = new ArrayList<duy>();
        for (int $$12 = kf.a($$8.j()); $$12 <= kf.a($$8.m()); ++$$12) {
            for (int $$13 = kf.a($$8.h()); $$13 <= kf.a($$8.k()); ++$$13) {
                duy $$14 = $$0.a($$13, $$12, dvz.n, false);
                if ($$14 == null) {
                    return Either.right((Object)((Object)a.create()));
                }
                $$11.add($$14);
            }
        }
        MutableInt $$15 = new MutableInt(0);
        for (duy $$16 : $$11) {
            $$16.a(amv.a($$15, $$16, $$8, $$3, $$4), $$0.l().i().b());
            $$16.a(true);
        }
        $$0.l().a.a($$11);
        $$5.accept(() -> wz.a("commands.fillbiome.success.count", $$15.getValue(), $$8.h(), $$8.i(), $$8.j(), $$8.k(), $$8.l(), $$8.m()));
        return Either.left((Object)$$15.getValue());
    }

    private static int a(et $$0, jd $$12, jd $$2, jm.c<ddw> $$3, Predicate<jm<ddw>> $$4) throws CommandSyntaxException {
        Either<Integer, CommandSyntaxException> $$5 = amv.a($$0.e(), $$12, $$2, $$3, $$4, $$1 -> $$0.a((Supplier<wz>)$$1, true));
        Optional $$6 = $$5.right();
        if ($$6.isPresent()) {
            throw (CommandSyntaxException)((Object)$$6.get());
        }
        return (Integer)$$5.left().get();
    }
}

