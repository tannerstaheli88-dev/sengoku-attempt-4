/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Stopwatch
 *  com.google.common.base.Ticker
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.google.common.base.Stopwatch;
import com.google.common.base.Ticker;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import java.time.Duration;
import java.util.Optional;
import org.slf4j.Logger;

public class ani {
    private static final Logger a = LogUtils.getLogger();
    private static final DynamicCommandExceptionType b = new DynamicCommandExceptionType($$0 -> wz.b("commands.locate.structure.not_found", $$0));
    private static final DynamicCommandExceptionType c = new DynamicCommandExceptionType($$0 -> wz.b("commands.locate.structure.invalid", $$0));
    private static final DynamicCommandExceptionType d = new DynamicCommandExceptionType($$0 -> wz.b("commands.locate.biome.not_found", $$0));
    private static final DynamicCommandExceptionType e = new DynamicCommandExceptionType($$0 -> wz.b("commands.locate.poi.not_found", $$0));
    private static final int f = 100;
    private static final int g = 6400;
    private static final int h = 32;
    private static final int i = 64;
    private static final int j = 256;

    public static void a(CommandDispatcher<et> $$02, ep $$1) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("locate").requires($$0 -> $$0.c(2))).then(eu.a("structure").then(eu.a("structure", fx.a(lu.aR)).executes($$0 -> ani.a((et)$$0.getSource(), fx.a((CommandContext<et>)$$0, "structure", lu.aR, c)))))).then(eu.a("biome").then(eu.a("biome", fw.a($$1, lu.aF)).executes($$0 -> ani.a((et)$$0.getSource(), fw.a((CommandContext<et>)$$0, "biome", lu.aF)))))).then(eu.a("poi").then(eu.a("poi", fw.a($$1, lu.aa)).executes($$0 -> ani.b((et)$$0.getSource(), fw.a((CommandContext<et>)$$0, "poi", lu.aa))))));
    }

    private static Optional<? extends jq.b<ejr>> a(fx.c<ejr> $$0, jz<ejr> $$12) {
        return (Optional)$$0.a().map($$1 -> $$12.b((akq<ejr>)$$1).map($$0 -> jq.a($$0)), $$12::b);
    }

    private static int a(et $$0, fx.c<ejr> $$1) throws CommandSyntaxException {
        jz<ejr> $$2 = $$0.e().H_().d(lu.aR);
        jq $$3 = ani.a($$1, $$2).orElseThrow(() -> c.create((Object)$$1.b()));
        jd $$4 = jd.a($$0.d());
        aqu $$5 = $$0.e();
        Stopwatch $$6 = Stopwatch.createStarted((Ticker)ad.d);
        Pair<jd, jm<ejr>> $$7 = $$5.l().g().a($$5, $$3, $$4, 100, false);
        $$6.stop();
        if ($$7 == null) {
            throw b.create((Object)$$1.b());
        }
        return ani.a($$0, $$1, $$4, $$7, "commands.locate.structure.success", false, $$6.elapsed());
    }

    private static int a(et $$0, fw.c<ddw> $$1) throws CommandSyntaxException {
        jd $$2 = jd.a($$0.d());
        Stopwatch $$3 = Stopwatch.createStarted((Ticker)ad.d);
        Pair<jd, jm<ddw>> $$4 = $$0.e().a($$1, $$2, 6400, 32, 64);
        $$3.stop();
        if ($$4 == null) {
            throw d.create((Object)$$1.b());
        }
        return ani.a($$0, $$1, $$2, $$4, "commands.locate.biome.success", true, $$3.elapsed());
    }

    private static int b(et $$0, fw.c<cev> $$1) throws CommandSyntaxException {
        jd $$2 = jd.a($$0.d());
        aqu $$3 = $$0.e();
        Stopwatch $$4 = Stopwatch.createStarted((Ticker)ad.d);
        Optional<Pair<jm<cev>, jd>> $$5 = $$3.y().e($$1, $$2, 256, ces.b.c);
        $$4.stop();
        if ($$5.isEmpty()) {
            throw e.create((Object)$$1.b());
        }
        return ani.a($$0, $$1, $$2, $$5.get().swap(), "commands.locate.poi.success", false, $$4.elapsed());
    }

    public static int a(et $$0, fw.c<?> $$12, jd $$22, Pair<jd, ? extends jm<?>> $$3, String $$4, boolean $$5, Duration $$6) {
        String $$7 = (String)$$12.a().map($$1 -> $$12.b(), $$2 -> $$12.b() + " (" + ((jm)$$3.getSecond()).g() + ")");
        return ani.a($$0, $$22, $$3, $$4, $$5, $$7, $$6);
    }

    public static int a(et $$02, fx.c<?> $$12, jd $$2, Pair<jd, ? extends jm<?>> $$3, String $$4, boolean $$5, Duration $$6) {
        String $$7 = (String)$$12.a().map($$0 -> $$0.a().toString(), $$1 -> "#" + String.valueOf($$1.b()) + " (" + ((jm)$$3.getSecond()).g() + ")");
        return ani.a($$02, $$2, $$3, $$4, $$5, $$7, $$6);
    }

    private static int a(et $$0, jd $$1, Pair<jd, ? extends jm<?>> $$22, String $$3, boolean $$4, String $$5, Duration $$6) {
        jd $$7 = (jd)$$22.getFirst();
        int $$8 = $$4 ? ayo.d(ayo.c((float)$$1.j($$7))) : ayo.d(ani.a($$1.u(), $$1.w(), $$7.u(), $$7.w()));
        String $$9 = $$4 ? String.valueOf($$7.v()) : "~";
        xn $$10 = xc.a(wz.a("chat.coordinates", $$7.u(), $$9, $$7.w())).a($$2 -> $$2.a(n.k).a(new wx(wx.a.d, "/tp @s " + $$7.u() + " " + $$9 + " " + $$7.w())).a(new xf(xf.a.a, wz.c("chat.coordinates.tooltip"))));
        $$0.a(() -> wz.a($$3, new Object[]{$$5, $$10, $$8}), false);
        a.info("Locating element " + $$5 + " took " + $$6.toMillis() + " ms");
        return $$8;
    }

    private static float a(int $$0, int $$1, int $$2, int $$3) {
        int $$4 = $$2 - $$0;
        int $$5 = $$3 - $$1;
        return ayo.c((float)($$4 * $$4 + $$5 * $$5));
    }
}

