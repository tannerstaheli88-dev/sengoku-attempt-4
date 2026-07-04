/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.base.Strings
 *  com.google.gson.JsonObject
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.JsonOps
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.base.Splitter;
import com.google.common.base.Strings;
import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.JsonOps;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;

public class apo
extends apr<apo> {
    static final Logger ad = LogUtils.getLogger();
    private static final Pattern ae = Pattern.compile("^[a-fA-F0-9]{40}$");
    private static final Splitter af = Splitter.on((char)',').trimResults();
    public final boolean a = this.a("online-mode", true);
    public final boolean b = this.a("prevent-proxy-connections", false);
    public final String c = this.a("server-ip", "");
    public final boolean d = this.a("spawn-animals", true);
    public final boolean e = this.a("spawn-npcs", true);
    public final boolean f = this.a("pvp", true);
    public final boolean g = this.a("allow-flight", false);
    public final String h = this.a("motd", "A Minecraft Server");
    public final String i = this.a("bug-report-link", "");
    public final boolean j = this.a("force-gamemode", false);
    public final boolean k = this.a("enforce-whitelist", false);
    public final bqo l = this.a("difficulty", apo.a(bqo::a, bqo::a), bqo::e, bqo.b);
    public final dct m = this.a("gamemode", apo.a(dct::a, dct::a), dct::b, dct.a);
    public final String n = this.a("level-name", "world");
    public final int o = this.a("server-port", 25565);
    @Nullable
    public final Boolean p = this.b("announce-player-achievements");
    public final boolean q = this.a("enable-query", false);
    public final int r = this.a("query.port", 25565);
    public final boolean s = this.a("enable-rcon", false);
    public final int t = this.a("rcon.port", 25575);
    public final String u = this.a("rcon.password", "");
    public final boolean v = this.a("hardcore", false);
    public final boolean w = this.a("allow-nether", true);
    public final boolean x = this.a("spawn-monsters", true);
    public final boolean y = this.a("use-native-transport", true);
    public final boolean z = this.a("enable-command-block", false);
    public final int A = this.a("spawn-protection", 16);
    public final int B = this.a("op-permission-level", 4);
    public final int C = this.a("function-permission-level", 2);
    public final long D = this.a("max-tick-time", TimeUnit.MINUTES.toMillis(1L));
    public final int E = this.a("max-chained-neighbor-updates", 1000000);
    public final int F = this.a("rate-limit", 0);
    public final int G = this.a("view-distance", 10);
    public final int H = this.a("simulation-distance", 10);
    public final int I = this.a("max-players", 20);
    public final int J = this.a("network-compression-threshold", 256);
    public final boolean K = this.a("broadcast-rcon-to-ops", true);
    public final boolean L = this.a("broadcast-console-to-ops", true);
    public final int M = this.a("max-world-size", $$0 -> ayo.a((int)$$0, 1, 29999984), 29999984);
    public final boolean N = this.a("sync-chunk-writes", true);
    public final String O = this.a("region-file-compression", "deflate");
    public final boolean P = this.a("enable-jmx-monitoring", false);
    public final boolean Q = this.a("enable-status", true);
    public final boolean R = this.a("hide-online-players", false);
    public final int S = this.a("entity-broadcast-range-percentage", $$0 -> ayo.a((int)$$0, 10, 1000), 100);
    public final String T = this.a("text-filtering-config", "");
    public final Optional<MinecraftServer.b> U;
    public final dck V;
    public final apr.a<Integer> W = this.b("player-idle-timeout", 0);
    public final apr.a<Boolean> X = this.b("white-list", false);
    public final boolean Y = this.a("enforce-secure-profile", true);
    public final boolean Z = this.a("log-ips", true);
    private final a ag;
    public final dzw aa;
    public boolean ab = this.a("accepts-transfers", false);

    public apo(Properties $$02) {
        super($$02);
        String $$1 = this.a("level-seed", "");
        boolean $$2 = this.a("generate-structures", true);
        long $$3 = dzw.a($$1).orElse(dzw.f());
        this.aa = new dzw($$3, $$2, false);
        this.ag = new a(this.a("generator-settings", (String $$0) -> aye.a(!$$0.isEmpty() ? $$0 : "{}"), new JsonObject()), this.a("level-type", (String $$0) -> $$0.toLowerCase(Locale.ROOT), ejh.a.a().toString()));
        this.U = apo.a(this.a("resource-pack-id", ""), this.a("resource-pack", ""), this.a("resource-pack-sha1", ""), this.a("resource-pack-hash"), this.a("require-resource-pack", false), this.a("resource-pack-prompt", ""));
        this.V = apo.b(this.a("initial-enabled-packs", String.join((CharSequence)",", ddr.c.a().a())), this.a("initial-disabled-packs", String.join((CharSequence)",", ddr.c.a().b())));
    }

    public static apo a(Path $$0) {
        return new apo(apo.b($$0));
    }

    protected apo a(ka $$0, Properties $$1) {
        return new apo($$1);
    }

    @Nullable
    private static wz c(String $$0) {
        if (!Strings.isNullOrEmpty((String)$$0)) {
            try {
                return wz.a.a($$0, (jo.a)ka.b);
            }
            catch (Exception $$1) {
                ad.warn("Failed to parse resource pack prompt '{}'", (Object)$$0, (Object)$$1);
            }
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private static Optional<MinecraftServer.b> a(String $$0, String $$1, String $$2, @Nullable String $$3, boolean $$4, String $$5) {
        void $$13;
        String $$8;
        if ($$1.isEmpty()) {
            return Optional.empty();
        }
        if (!$$2.isEmpty()) {
            String $$6 = $$2;
            if (!Strings.isNullOrEmpty((String)$$3)) {
                ad.warn("resource-pack-hash is deprecated and found along side resource-pack-sha1. resource-pack-hash will be ignored.");
            }
        } else if (!Strings.isNullOrEmpty((String)$$3)) {
            ad.warn("resource-pack-hash is deprecated. Please use resource-pack-sha1 instead.");
            String $$7 = $$3;
        } else {
            $$8 = "";
        }
        if ($$8.isEmpty()) {
            ad.warn("You specified a resource pack without providing a sha1 hash. Pack will be updated on the client only if you change the name of the pack.");
        } else if (!ae.matcher($$8).matches()) {
            ad.warn("Invalid sha1 for resource-pack-sha1");
        }
        wz $$9 = apo.c($$5);
        if ($$0.isEmpty()) {
            UUID $$10 = UUID.nameUUIDFromBytes($$1.getBytes(StandardCharsets.UTF_8));
            ad.warn("resource-pack-id missing, using default of {}", (Object)$$10);
        } else {
            try {
                UUID $$11 = UUID.fromString($$0);
            }
            catch (IllegalArgumentException $$12) {
                ad.warn("Failed to parse '{}' into UUID", (Object)$$0);
                return Optional.empty();
            }
        }
        return Optional.of(new MinecraftServer.b((UUID)$$13, $$1, $$8, $$4, $$9));
    }

    private static dck b(String $$0, String $$1) {
        List $$2 = af.splitToList((CharSequence)$$0);
        List $$3 = af.splitToList((CharSequence)$$1);
        return new dck($$2, $$3);
    }

    public dzt a(ka $$0) {
        return this.ag.a($$0);
    }

    @Override
    protected /* synthetic */ apr b(ka ka2, Properties properties) {
        return this.a(ka2, properties);
    }

    record a(JsonObject a, String b) {
        private static final Map<String, akq<ejg>> c = Map.of("default", ejh.a, "largebiomes", ejh.c);

        public dzt a(ka $$02) {
            jz<ejg> $$1 = $$02.d(lu.aY);
            jm.c<ejg> $$2 = $$1.b(ejh.a).or(() -> $$1.i().findAny()).orElseThrow(() -> new IllegalStateException("Invalid datapack contents: can't find default preset"));
            jm $$3 = Optional.ofNullable(akr.c(this.b)).map($$0 -> akq.a(lu.aY, $$0)).or(() -> Optional.ofNullable(c.get(this.b))).flatMap($$1::b).orElseGet(() -> {
                ad.warn("Failed to parse level-type {}, defaulting to {}", (Object)this.b, (Object)$$2.h().a());
                return $$2;
            });
            dzt $$4 = ((ejg)$$3.a()).a();
            if ($$3.a(ejh.b)) {
                akp $$5 = $$02.a(JsonOps.INSTANCE);
                Optional $$6 = eht.a.parse(new Dynamic($$5, (Object)this.a())).resultOrPartial(arg_0 -> ((Logger)ad).error(arg_0));
                if ($$6.isPresent()) {
                    return $$4.a($$02, new dyt((eht)$$6.get()));
                }
            }
            return $$4;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "generatorSettings;levelType", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "generatorSettings;levelType", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "generatorSettings;levelType", "a", "b"}, this, $$0);
        }
    }
}

