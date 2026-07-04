/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.arguments.FloatArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  javax.annotation.Nullable
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Collection;
import java.util.List;
import javax.annotation.Nullable;

public class anr {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.playsound.failed"));

    public static void a(CommandDispatcher<et> $$02) {
        RequiredArgumentBuilder $$1 = (RequiredArgumentBuilder)eu.a("sound", fu.a()).suggests(is.c).executes($$0 -> anr.a((et)$$0.getSource(), anr.a(((et)$$0.getSource()).i()), fu.c((CommandContext<et>)$$0, "sound"), avq.a, ((et)$$0.getSource()).d(), 1.0f, 1.0f, 0.0f));
        for (avq $$2 : avq.values()) {
            $$1.then(anr.a($$2));
        }
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("playsound").requires($$0 -> $$0.c(2))).then((ArgumentBuilder)$$1));
    }

    private static LiteralArgumentBuilder<et> a(avq $$0) {
        return (LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a($$0.a()).executes($$1 -> anr.a((et)$$1.getSource(), anr.a(((et)$$1.getSource()).i()), fu.c((CommandContext<et>)$$1, "sound"), $$0, ((et)$$1.getSource()).d(), 1.0f, 1.0f, 0.0f))).then(((RequiredArgumentBuilder)eu.a("targets", fg.d()).executes($$1 -> anr.a((et)$$1.getSource(), fg.f((CommandContext<et>)$$1, "targets"), fu.c((CommandContext<et>)$$1, "sound"), $$0, ((et)$$1.getSource()).d(), 1.0f, 1.0f, 0.0f))).then(((RequiredArgumentBuilder)eu.a("pos", gw.a()).executes($$1 -> anr.a((et)$$1.getSource(), fg.f((CommandContext<et>)$$1, "targets"), fu.c((CommandContext<et>)$$1, "sound"), $$0, gw.a((CommandContext<et>)$$1, "pos"), 1.0f, 1.0f, 0.0f))).then(((RequiredArgumentBuilder)eu.a("volume", FloatArgumentType.floatArg((float)0.0f)).executes($$1 -> anr.a((et)$$1.getSource(), fg.f((CommandContext<et>)$$1, "targets"), fu.c((CommandContext<et>)$$1, "sound"), $$0, gw.a((CommandContext<et>)$$1, "pos"), ((Float)$$1.getArgument("volume", Float.class)).floatValue(), 1.0f, 0.0f))).then(((RequiredArgumentBuilder)eu.a("pitch", FloatArgumentType.floatArg((float)0.0f, (float)2.0f)).executes($$1 -> anr.a((et)$$1.getSource(), fg.f((CommandContext<et>)$$1, "targets"), fu.c((CommandContext<et>)$$1, "sound"), $$0, gw.a((CommandContext<et>)$$1, "pos"), ((Float)$$1.getArgument("volume", Float.class)).floatValue(), ((Float)$$1.getArgument("pitch", Float.class)).floatValue(), 0.0f))).then(eu.a("minVolume", FloatArgumentType.floatArg((float)0.0f, (float)1.0f)).executes($$1 -> anr.a((et)$$1.getSource(), fg.f((CommandContext<et>)$$1, "targets"), fu.c((CommandContext<et>)$$1, "sound"), $$0, gw.a((CommandContext<et>)$$1, "pos"), ((Float)$$1.getArgument("volume", Float.class)).floatValue(), ((Float)$$1.getArgument("pitch", Float.class)).floatValue(), ((Float)$$1.getArgument("minVolume", Float.class)).floatValue())))))));
    }

    private static Collection<aqv> a(@Nullable aqv $$0) {
        return $$0 != null ? List.of($$0) : List.of();
    }

    private static int a(et $$0, Collection<aqv> $$1, akr $$2, avq $$3, exc $$4, float $$5, float $$6, float $$7) throws CommandSyntaxException {
        jm<avo> $$8 = jm.a(avo.a($$2));
        double $$9 = ayo.k($$8.a().a($$5));
        int $$10 = 0;
        long $$11 = $$0.e().E_().g();
        for (aqv $$12 : $$1) {
            double $$13 = $$4.c - $$12.dt();
            double $$14 = $$4.d - $$12.dv();
            double $$15 = $$4.e - $$12.dz();
            double $$16 = $$13 * $$13 + $$14 * $$14 + $$15 * $$15;
            exc $$17 = $$4;
            float $$18 = $$5;
            if ($$16 > $$9) {
                if ($$7 <= 0.0f) continue;
                double $$19 = Math.sqrt($$16);
                $$17 = new exc($$12.dt() + $$13 / $$19 * 2.0, $$12.dv() + $$14 / $$19 * 2.0, $$12.dz() + $$15 / $$19 * 2.0);
                $$18 = $$7;
            }
            $$12.c.b(new afp($$8, $$3, $$17.a(), $$17.b(), $$17.c(), $$18, $$6, $$11));
            ++$$10;
        }
        if ($$10 == 0) {
            throw a.create();
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.playsound.success.single", wz.a($$2), ((aqv)$$1.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.playsound.success.multiple", wz.a($$2), $$1.size()), true);
        }
        return $$10;
    }
}

