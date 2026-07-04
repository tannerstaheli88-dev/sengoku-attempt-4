/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Maps
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.arguments.BoolArgumentType
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.DynamicLike
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.DynamicLike;
import java.util.Comparator;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;

public class dcs {
    public static final int a = 3;
    static final Logger aa = LogUtils.getLogger();
    private static final Map<e<?>, f<?>> ab = Maps.newTreeMap(Comparator.comparing($$0 -> $$0.a));
    public static final e<a> b = dcs.a("doFireTick", dcs$b.e, dcs$a.a(true));
    public static final e<a> c = dcs.a("mobGriefing", dcs$b.b, dcs$a.a(true));
    public static final e<a> d = dcs.a("keepInventory", dcs$b.a, dcs$a.a(false));
    public static final e<a> e = dcs.a("doMobSpawning", dcs$b.c, dcs$a.a(true));
    public static final e<a> f = dcs.a("doMobLoot", dcs$b.d, dcs$a.a(true));
    public static final e<a> g = dcs.a("projectilesCanBreakBlocks", dcs$b.d, dcs$a.a(true));
    public static final e<a> h = dcs.a("doTileDrops", dcs$b.d, dcs$a.a(true));
    public static final e<a> i = dcs.a("doEntityDrops", dcs$b.d, dcs$a.a(true));
    public static final e<a> j = dcs.a("commandBlockOutput", dcs$b.f, dcs$a.a(true));
    public static final e<a> k = dcs.a("naturalRegeneration", dcs$b.a, dcs$a.a(true));
    public static final e<a> l = dcs.a("doDaylightCycle", dcs$b.e, dcs$a.a(true));
    public static final e<a> m = dcs.a("logAdminCommands", dcs$b.f, dcs$a.a(true));
    public static final e<a> n = dcs.a("showDeathMessages", dcs$b.f, dcs$a.a(true));
    public static final e<d> o = dcs.a("randomTickSpeed", dcs$b.e, dcs$d.a(3));
    public static final e<a> p = dcs.a("sendCommandFeedback", dcs$b.f, dcs$a.a(true));
    public static final e<a> q = dcs.a("reducedDebugInfo", dcs$b.g, dcs$a.a(false, (MinecraftServer $$0, a $$1) -> {
        byte $$2 = $$1.a() ? (byte)22 : (byte)23;
        for (aqv $$3 : $$0.ah().t()) {
            $$3.c.b(new acy($$3, $$2));
        }
    }));
    public static final e<a> r = dcs.a("spectatorsGenerateChunks", dcs$b.a, dcs$a.a(true));
    public static final e<d> s = dcs.a("spawnRadius", dcs$b.a, dcs$d.a(10));
    public static final e<a> t = dcs.a("disableElytraMovementCheck", dcs$b.a, dcs$a.a(false));
    public static final e<d> u = dcs.a("maxEntityCramming", dcs$b.b, dcs$d.a(24));
    public static final e<a> v = dcs.a("doWeatherCycle", dcs$b.e, dcs$a.a(true));
    public static final e<a> w = dcs.a("doLimitedCrafting", dcs$b.a, dcs$a.a(false, (MinecraftServer $$0, a $$1) -> {
        for (aqv $$2 : $$0.ah().t()) {
            $$2.c.b(new adb(adb.n, $$1.a() ? 1.0f : 0.0f));
        }
    }));
    public static final e<d> x = dcs.a("maxCommandChainLength", dcs$b.g, dcs$d.a(65536));
    public static final e<d> y = dcs.a("maxCommandForkCount", dcs$b.g, dcs$d.a(65536));
    public static final e<d> z = dcs.a("commandModificationBlockLimit", dcs$b.g, dcs$d.a(32768));
    public static final e<a> A = dcs.a("announceAdvancements", dcs$b.f, dcs$a.a(true));
    public static final e<a> B = dcs.a("disableRaids", dcs$b.b, dcs$a.a(false));
    public static final e<a> C = dcs.a("doInsomnia", dcs$b.c, dcs$a.a(true));
    public static final e<a> D = dcs.a("doImmediateRespawn", dcs$b.a, dcs$a.a(false, (MinecraftServer $$0, a $$1) -> {
        for (aqv $$2 : $$0.ah().t()) {
            $$2.c.b(new adb(adb.m, $$1.a() ? 1.0f : 0.0f));
        }
    }));
    public static final e<d> E = dcs.a("playersNetherPortalDefaultDelay", dcs$b.a, dcs$d.a(80));
    public static final e<d> F = dcs.a("playersNetherPortalCreativeDelay", dcs$b.a, dcs$d.a(1));
    public static final e<a> G = dcs.a("drowningDamage", dcs$b.a, dcs$a.a(true));
    public static final e<a> H = dcs.a("fallDamage", dcs$b.a, dcs$a.a(true));
    public static final e<a> I = dcs.a("fireDamage", dcs$b.a, dcs$a.a(true));
    public static final e<a> J = dcs.a("freezeDamage", dcs$b.a, dcs$a.a(true));
    public static final e<a> K = dcs.a("doPatrolSpawning", dcs$b.c, dcs$a.a(true));
    public static final e<a> L = dcs.a("doTraderSpawning", dcs$b.c, dcs$a.a(true));
    public static final e<a> M = dcs.a("doWardenSpawning", dcs$b.c, dcs$a.a(true));
    public static final e<a> N = dcs.a("forgiveDeadPlayers", dcs$b.b, dcs$a.a(true));
    public static final e<a> O = dcs.a("universalAnger", dcs$b.b, dcs$a.a(false));
    public static final e<d> P = dcs.a("playersSleepingPercentage", dcs$b.a, dcs$d.a(100));
    public static final e<a> Q = dcs.a("blockExplosionDropDecay", dcs$b.d, dcs$a.a(true));
    public static final e<a> R = dcs.a("mobExplosionDropDecay", dcs$b.d, dcs$a.a(true));
    public static final e<a> S = dcs.a("tntExplosionDropDecay", dcs$b.d, dcs$a.a(false));
    public static final e<d> T = dcs.a("snowAccumulationHeight", dcs$b.e, dcs$d.a(1));
    public static final e<a> U = dcs.a("waterSourceConversion", dcs$b.e, dcs$a.a(true));
    public static final e<a> V = dcs.a("lavaSourceConversion", dcs$b.e, dcs$a.a(false));
    public static final e<a> W = dcs.a("globalSoundEvents", dcs$b.g, dcs$a.a(true));
    public static final e<a> X = dcs.a("doVinesSpread", dcs$b.e, dcs$a.a(true));
    public static final e<a> Y = dcs.a("enderPearlsVanishOnDeath", dcs$b.a, dcs$a.a(true));
    public static final e<d> Z = dcs.a("spawnChunkRadius", dcs$b.g, dcs$d.a(2, 0, 32, ($$0, $$1) -> {
        aqu $$2 = $$0.I();
        $$2.a($$2.V(), $$2.W());
    }));
    private final Map<e<?>, g<?>> ac;

    private static <T extends g<T>> e<T> a(String $$0, b $$1, f<T> $$2) {
        e $$3 = new e($$0, $$1);
        f<T> $$4 = ab.put($$3, $$2);
        if ($$4 != null) {
            throw new IllegalStateException("Duplicate game rule registration for " + $$0);
        }
        return $$3;
    }

    public dcs(DynamicLike<?> $$0) {
        this();
        this.a($$0);
    }

    public dcs() {
        this.ac = (Map)ab.entrySet().stream().collect(ImmutableMap.toImmutableMap(Map.Entry::getKey, $$0 -> ((f)$$0.getValue()).a()));
    }

    private dcs(Map<e<?>, g<?>> $$0) {
        this.ac = $$0;
    }

    public <T extends g<T>> T a(e<T> $$0) {
        return (T)this.ac.get($$0);
    }

    public ub a() {
        ub $$0 = new ub();
        this.ac.forEach(($$1, $$2) -> $$0.a($$1.a, $$2.b()));
        return $$0;
    }

    private void a(DynamicLike<?> $$0) {
        this.ac.forEach(($$1, $$2) -> $$0.get($$1.a).asString().ifSuccess($$2::a));
    }

    public dcs b() {
        return new dcs((Map)this.ac.entrySet().stream().collect(ImmutableMap.toImmutableMap(Map.Entry::getKey, $$0 -> ((g)$$0.getValue()).f())));
    }

    public static void a(c $$0) {
        ab.forEach(($$1, $$2) -> dcs.a($$0, $$1, $$2));
    }

    private static <T extends g<T>> void a(c $$0, e<?> $$1, f<?> $$2) {
        e<?> $$3 = $$1;
        f<?> $$4 = $$2;
        $$0.a($$3, $$4);
        $$4.a($$0, $$3);
    }

    public void a(dcs $$0, @Nullable MinecraftServer $$1) {
        $$0.ac.keySet().forEach($$2 -> this.a((e)$$2, $$0, $$1));
    }

    private <T extends g<T>> void a(e<T> $$0, dcs $$1, @Nullable MinecraftServer $$2) {
        T $$3 = $$1.a($$0);
        ((g)this.a($$0)).a($$3, $$2);
    }

    public boolean b(e<a> $$0) {
        return this.a($$0).a();
    }

    public int c(e<d> $$0) {
        return this.a($$0).a();
    }

    public static final class e<T extends g<T>> {
        final String a;
        private final b b;

        public e(String $$0, b $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        public String toString() {
            return this.a;
        }

        public boolean equals(Object $$0) {
            if (this == $$0) {
                return true;
            }
            return $$0 instanceof e && ((e)$$0).a.equals(this.a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String a() {
            return this.a;
        }

        public String b() {
            return "gamerule." + this.a;
        }

        public b c() {
            return this.b;
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b("gamerule.category.player");
        public static final /* enum */ b b = new b("gamerule.category.mobs");
        public static final /* enum */ b c = new b("gamerule.category.spawning");
        public static final /* enum */ b d = new b("gamerule.category.drops");
        public static final /* enum */ b e = new b("gamerule.category.updates");
        public static final /* enum */ b f = new b("gamerule.category.chat");
        public static final /* enum */ b g = new b("gamerule.category.misc");
        private final String h;
        private static final /* synthetic */ b[] i;

        public static b[] values() {
            return (b[])i.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(String $$0) {
            this.h = $$0;
        }

        public String a() {
            return this.h;
        }

        private static /* synthetic */ b[] b() {
            return new b[]{a, b, c, d, e, f, g};
        }

        static {
            i = dcs$b.b();
        }
    }

    public static class f<T extends g<T>> {
        final Supplier<ArgumentType<?>> a;
        private final Function<f<T>, T> b;
        final BiConsumer<MinecraftServer, T> c;
        private final h<T> d;

        f(Supplier<ArgumentType<?>> $$0, Function<f<T>, T> $$1, BiConsumer<MinecraftServer, T> $$2, h<T> $$3) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
        }

        public RequiredArgumentBuilder<et, ?> a(String $$0) {
            return eu.a($$0, this.a.get());
        }

        public T a() {
            return (T)((g)this.b.apply(this));
        }

        public void a(c $$0, e<T> $$1) {
            this.d.call($$0, $$1, this);
        }
    }

    public static abstract class g<T extends g<T>> {
        protected final f<T> a;

        public g(f<T> $$0) {
            this.a = $$0;
        }

        protected abstract void a(CommandContext<et> var1, String var2);

        public void b(CommandContext<et> $$0, String $$1) {
            this.a($$0, $$1);
            this.a(((et)$$0.getSource()).l());
        }

        protected void a(@Nullable MinecraftServer $$0) {
            if ($$0 != null) {
                this.a.c.accept($$0, (MinecraftServer)this.g());
            }
        }

        protected abstract void a(String var1);

        public abstract String b();

        public String toString() {
            return this.b();
        }

        public abstract int c();

        protected abstract T g();

        protected abstract T f();

        public abstract void a(T var1, @Nullable MinecraftServer var2);
    }

    public static interface c {
        default public <T extends g<T>> void a(e<T> $$0, f<T> $$1) {
        }

        default public void b(e<a> $$0, f<a> $$1) {
        }

        default public void c(e<d> $$0, f<d> $$1) {
        }
    }

    public static class a
    extends g<a> {
        private boolean b;

        static f<a> a(boolean $$0, BiConsumer<MinecraftServer, a> $$12) {
            return new f<a>(BoolArgumentType::bool, $$1 -> new a((f<a>)$$1, $$0), $$12, c::b);
        }

        static f<a> a(boolean $$02) {
            return dcs$a.a($$02, (MinecraftServer $$0, a $$1) -> {});
        }

        public a(f<a> $$0, boolean $$1) {
            super($$0);
            this.b = $$1;
        }

        @Override
        protected void a(CommandContext<et> $$0, String $$1) {
            this.b = BoolArgumentType.getBool($$0, (String)$$1);
        }

        public boolean a() {
            return this.b;
        }

        @Override
        public void a(boolean $$0, @Nullable MinecraftServer $$1) {
            this.b = $$0;
            this.a($$1);
        }

        @Override
        public String b() {
            return Boolean.toString(this.b);
        }

        @Override
        protected void a(String $$0) {
            this.b = Boolean.parseBoolean($$0);
        }

        @Override
        public int c() {
            return this.b ? 1 : 0;
        }

        protected a d() {
            return this;
        }

        protected a e() {
            return new a(this.a, this.b);
        }

        @Override
        public void a(a $$0, @Nullable MinecraftServer $$1) {
            this.b = $$0.b;
            this.a($$1);
        }

        @Override
        protected /* synthetic */ g f() {
            return this.e();
        }

        @Override
        protected /* synthetic */ g g() {
            return this.d();
        }
    }

    public static class d
    extends g<d> {
        private int b;

        private static f<d> a(int $$0, BiConsumer<MinecraftServer, d> $$12) {
            return new f<d>(IntegerArgumentType::integer, $$1 -> new d((f<d>)$$1, $$0), $$12, c::c);
        }

        static f<d> a(int $$0, int $$12, int $$2, BiConsumer<MinecraftServer, d> $$3) {
            return new f<d>(() -> IntegerArgumentType.integer((int)$$12, (int)$$2), $$1 -> new d((f<d>)$$1, $$0), $$3, c::c);
        }

        static f<d> a(int $$02) {
            return dcs$d.a($$02, (MinecraftServer $$0, d $$1) -> {});
        }

        public d(f<d> $$0, int $$1) {
            super($$0);
            this.b = $$1;
        }

        @Override
        protected void a(CommandContext<et> $$0, String $$1) {
            this.b = IntegerArgumentType.getInteger($$0, (String)$$1);
        }

        public int a() {
            return this.b;
        }

        @Override
        public void a(int $$0, @Nullable MinecraftServer $$1) {
            this.b = $$0;
            this.a($$1);
        }

        @Override
        public String b() {
            return Integer.toString(this.b);
        }

        @Override
        protected void a(String $$0) {
            this.b = dcs$d.c($$0);
        }

        public boolean b(String $$0) {
            try {
                StringReader $$1 = new StringReader($$0);
                this.b = (Integer)this.a.a.get().parse($$1);
                return !$$1.canRead();
            }
            catch (CommandSyntaxException commandSyntaxException) {
                return false;
            }
        }

        private static int c(String $$0) {
            if (!$$0.isEmpty()) {
                try {
                    return Integer.parseInt($$0);
                }
                catch (NumberFormatException $$1) {
                    aa.warn("Failed to parse integer {}", (Object)$$0);
                }
            }
            return 0;
        }

        @Override
        public int c() {
            return this.b;
        }

        protected d d() {
            return this;
        }

        protected d e() {
            return new d(this.a, this.b);
        }

        @Override
        public void a(d $$0, @Nullable MinecraftServer $$1) {
            this.b = $$0.b;
            this.a($$1);
        }

        @Override
        protected /* synthetic */ g f() {
            return this.e();
        }

        @Override
        protected /* synthetic */ g g() {
            return this.d();
        }
    }

    static interface h<T extends g<T>> {
        public void call(c var1, e<T> var2, f<T> var3);
    }
}

