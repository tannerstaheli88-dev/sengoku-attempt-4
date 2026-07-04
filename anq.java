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
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.Optional;

public class anq {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.place.feature.failed"));
    private static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("commands.place.jigsaw.failed"));
    private static final SimpleCommandExceptionType c = new SimpleCommandExceptionType((Message)wz.c("commands.place.structure.failed"));
    private static final DynamicCommandExceptionType d = new DynamicCommandExceptionType($$0 -> wz.b("commands.place.template.invalid", $$0));
    private static final SimpleCommandExceptionType e = new SimpleCommandExceptionType((Message)wz.c("commands.place.template.failed"));
    private static final SuggestionProvider<et> f = ($$0, $$1) -> {
        enu $$2 = ((et)$$0.getSource()).e().q();
        return ey.a($$2.a(), $$1);
    };

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("place").requires($$0 -> $$0.c(2))).then(eu.a("feature").then(((RequiredArgumentBuilder)eu.a("feature", ft.a(lu.aI)).executes($$0 -> anq.a((et)$$0.getSource(), ft.a((CommandContext<et>)$$0, "feature"), jd.a(((et)$$0.getSource()).d())))).then(eu.a("pos", gp.a()).executes($$0 -> anq.a((et)$$0.getSource(), ft.a((CommandContext<et>)$$0, "feature"), gp.a((CommandContext<et>)$$0, "pos"))))))).then(eu.a("jigsaw").then(eu.a("pool", ft.a(lu.aU)).then(eu.a("target", fu.a()).then(((RequiredArgumentBuilder)eu.a("max_depth", IntegerArgumentType.integer((int)1, (int)20)).executes($$0 -> anq.a((et)$$0.getSource(), ft.c((CommandContext<et>)$$0, "pool"), fu.c((CommandContext<et>)$$0, "target"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"max_depth"), jd.a(((et)$$0.getSource()).d())))).then(eu.a("position", gp.a()).executes($$0 -> anq.a((et)$$0.getSource(), ft.c((CommandContext<et>)$$0, "pool"), fu.c((CommandContext<et>)$$0, "target"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"max_depth"), gp.a((CommandContext<et>)$$0, "position"))))))))).then(eu.a("structure").then(((RequiredArgumentBuilder)eu.a("structure", ft.a(lu.aR)).executes($$0 -> anq.b((et)$$0.getSource(), ft.b((CommandContext<et>)$$0, "structure"), jd.a(((et)$$0.getSource()).d())))).then(eu.a("pos", gp.a()).executes($$0 -> anq.b((et)$$0.getSource(), ft.b((CommandContext<et>)$$0, "structure"), gp.a((CommandContext<et>)$$0, "pos"))))))).then(eu.a("template").then(((RequiredArgumentBuilder)eu.a("template", fu.a()).suggests(f).executes($$0 -> anq.a((et)$$0.getSource(), fu.c((CommandContext<et>)$$0, "template"), jd.a(((et)$$0.getSource()).d()), dmm.a, dkv.a, 1.0f, 0))).then(((RequiredArgumentBuilder)eu.a("pos", gp.a()).executes($$0 -> anq.a((et)$$0.getSource(), fu.c((CommandContext<et>)$$0, "template"), gp.a((CommandContext<et>)$$0, "pos"), dmm.a, dkv.a, 1.0f, 0))).then(((RequiredArgumentBuilder)eu.a("rotation", gh.a()).executes($$0 -> anq.a((et)$$0.getSource(), fu.c((CommandContext<et>)$$0, "template"), gp.a((CommandContext<et>)$$0, "pos"), gh.a((CommandContext<et>)$$0, "rotation"), dkv.a, 1.0f, 0))).then(((RequiredArgumentBuilder)eu.a("mirror", gg.a()).executes($$0 -> anq.a((et)$$0.getSource(), fu.c((CommandContext<et>)$$0, "template"), gp.a((CommandContext<et>)$$0, "pos"), gh.a((CommandContext<et>)$$0, "rotation"), gg.a((CommandContext<et>)$$0, "mirror"), 1.0f, 0))).then(((RequiredArgumentBuilder)eu.a("integrity", FloatArgumentType.floatArg((float)0.0f, (float)1.0f)).executes($$0 -> anq.a((et)$$0.getSource(), fu.c((CommandContext<et>)$$0, "template"), gp.a((CommandContext<et>)$$0, "pos"), gh.a((CommandContext<et>)$$0, "rotation"), gg.a((CommandContext<et>)$$0, "mirror"), FloatArgumentType.getFloat((CommandContext)$$0, (String)"integrity"), 0))).then(eu.a("seed", IntegerArgumentType.integer()).executes($$0 -> anq.a((et)$$0.getSource(), fu.c((CommandContext<et>)$$0, "template"), gp.a((CommandContext<et>)$$0, "pos"), gh.a((CommandContext<et>)$$0, "rotation"), gg.a((CommandContext<et>)$$0, "mirror"), FloatArgumentType.getFloat((CommandContext)$$0, (String)"integrity"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"seed")))))))))));
    }

    public static int a(et $$0, jm.c<ebq<?, ?>> $$1, jd $$2) throws CommandSyntaxException {
        aqu $$3 = $$0.e();
        ebq<?, ?> $$4 = $$1.a();
        dcd $$5 = new dcd($$2);
        anq.a($$3, new dcd($$5.e - 1, $$5.f - 1), new dcd($$5.e + 1, $$5.f + 1));
        if (!$$4.a($$3, $$3.l().g(), $$3.E_(), $$2)) {
            throw a.create();
        }
        String $$6 = $$1.h().a().toString();
        $$0.a(() -> wz.a("commands.place.feature.success", new Object[]{$$6, $$2.u(), $$2.v(), $$2.w()}), true);
        return 1;
    }

    public static int a(et $$0, jm<elb> $$1, akr $$2, int $$3, jd $$4) throws CommandSyntaxException {
        aqu $$5 = $$0.e();
        dcd $$6 = new dcd($$4);
        anq.a($$5, $$6, $$6);
        if (!ekv.a($$5, $$1, $$2, $$3, $$4, false)) {
            throw b.create();
        }
        $$0.a(() -> wz.a("commands.place.jigsaw.success", $$4.u(), $$4.v(), $$4.w()), true);
        return 1;
    }

    public static int b(et $$02, jm.c<ejr> $$1, jd $$2) throws CommandSyntaxException {
        aqu $$32 = $$02.e();
        ejr $$4 = $$1.a();
        duz $$5 = $$32.l().g();
        ejz $$6 = $$4.a($$02.v(), $$5, $$5.d(), $$32.l().i(), $$32.q(), $$32.C(), new dcd($$2), 0, $$32, $$0 -> true);
        if (!$$6.b()) {
            throw c.create();
        }
        ejj $$7 = $$6.a();
        dcd $$8 = new dcd(kf.a($$7.h()), kf.a($$7.j()));
        dcd $$9 = new dcd(kf.a($$7.k()), kf.a($$7.m()));
        anq.a($$32, $$8, $$9);
        dcd.a($$8, $$9).forEach($$3 -> $$6.a($$32, $$32.a(), $$5, $$32.E_(), new ejj($$3.d(), $$32.I_(), $$3.e(), $$3.f(), $$32.am(), $$3.g()), (dcd)$$3));
        String $$10 = $$1.h().a().toString();
        $$02.a(() -> wz.a("commands.place.structure.success", new Object[]{$$10, $$2.u(), $$2.v(), $$2.w()}), true);
        return 1;
    }

    /*
     * WARNING - void declaration
     */
    public static int a(et $$0, akr $$1, jd $$2, dmm $$3, dkv $$4, float $$5, int $$6) throws CommandSyntaxException {
        boolean $$14;
        void $$11;
        aqu $$7 = $$0.e();
        enu $$8 = $$7.q();
        try {
            Optional<ent> $$9 = $$8.b($$1);
        }
        catch (aa $$10) {
            throw d.create((Object)$$1);
        }
        if ($$11.isEmpty()) {
            throw d.create((Object)$$1);
        }
        ent $$12 = (ent)$$11.get();
        anq.a($$7, new dcd($$2), new dcd($$2.a($$12.a())));
        enp $$13 = new enp().a($$4).a($$3);
        if ($$5 < 1.0f) {
            $$13.b().a(new emw($$5)).a(drx.b($$6));
        }
        if (!($$14 = $$12.a($$7, $$2, $$2, $$13, drx.b($$6), 2))) {
            throw e.create();
        }
        $$0.a(() -> wz.a("commands.place.template.success", wz.a($$1), $$2.u(), $$2.v(), $$2.w()), true);
        return 1;
    }

    private static void a(aqu $$0, dcd $$12, dcd $$2) throws CommandSyntaxException {
        if (dcd.a($$12, $$2).filter($$1 -> !$$0.p($$1.l())).findAny().isPresent()) {
            throw gp.a.create();
        }
    }
}

