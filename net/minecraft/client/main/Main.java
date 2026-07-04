/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Stopwatch
 *  com.google.common.base.Ticker
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.mojang.authlib.properties.PropertyMap
 *  com.mojang.authlib.properties.PropertyMap$Serializer
 *  com.mojang.logging.LogUtils
 *  com.mojang.util.UndashedUuid
 *  javax.annotation.Nullable
 *  joptsimple.ArgumentAcceptingOptionSpec
 *  joptsimple.NonOptionArgumentSpec
 *  joptsimple.OptionParser
 *  joptsimple.OptionSet
 *  joptsimple.OptionSpec
 *  joptsimple.OptionSpecBuilder
 *  org.apache.commons.lang3.StringEscapeUtils
 *  org.slf4j.Logger
 */
package net.minecraft.client.main;

import com.google.common.base.Stopwatch;
import com.google.common.base.Ticker;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import com.mojang.util.UndashedUuid;
import java.io.File;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import joptsimple.ArgumentAcceptingOptionSpec;
import joptsimple.NonOptionArgumentSpec;
import joptsimple.OptionParser;
import joptsimple.OptionSet;
import joptsimple.OptionSpec;
import joptsimple.OptionSpecBuilder;
import net.minecraft.obfuscate.DontObfuscate;
import org.apache.commons.lang3.StringEscapeUtils;
import org.slf4j.Logger;

public class Main {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @DontObfuscate
    public static void main(String[] $$0) {
        void $$73;
        void $$72;
        OptionParser $$1 = new OptionParser();
        $$1.allowsUnrecognizedOptions();
        $$1.accepts("demo");
        $$1.accepts("disableMultiplayer");
        $$1.accepts("disableChat");
        $$1.accepts("fullscreen");
        $$1.accepts("checkGlErrors");
        OptionSpecBuilder $$2 = $$1.accepts("jfrProfile");
        ArgumentAcceptingOptionSpec $$3 = $$1.accepts("quickPlayPath").withRequiredArg();
        ArgumentAcceptingOptionSpec $$4 = $$1.accepts("quickPlaySingleplayer").withRequiredArg();
        ArgumentAcceptingOptionSpec $$5 = $$1.accepts("quickPlayMultiplayer").withRequiredArg();
        ArgumentAcceptingOptionSpec $$6 = $$1.accepts("quickPlayRealms").withRequiredArg();
        ArgumentAcceptingOptionSpec $$7 = $$1.accepts("gameDir").withRequiredArg().ofType(File.class).defaultsTo((Object)new File("."), (Object[])new File[0]);
        ArgumentAcceptingOptionSpec $$8 = $$1.accepts("assetsDir").withRequiredArg().ofType(File.class);
        ArgumentAcceptingOptionSpec $$9 = $$1.accepts("resourcePackDir").withRequiredArg().ofType(File.class);
        ArgumentAcceptingOptionSpec $$10 = $$1.accepts("proxyHost").withRequiredArg();
        ArgumentAcceptingOptionSpec $$11 = $$1.accepts("proxyPort").withRequiredArg().defaultsTo((Object)"8080", (Object[])new String[0]).ofType(Integer.class);
        ArgumentAcceptingOptionSpec $$12 = $$1.accepts("proxyUser").withRequiredArg();
        ArgumentAcceptingOptionSpec $$13 = $$1.accepts("proxyPass").withRequiredArg();
        ArgumentAcceptingOptionSpec $$14 = $$1.accepts("username").withRequiredArg().defaultsTo((Object)("Player" + System.currentTimeMillis() % 1000L), (Object[])new String[0]);
        ArgumentAcceptingOptionSpec $$15 = $$1.accepts("uuid").withRequiredArg();
        ArgumentAcceptingOptionSpec $$16 = $$1.accepts("xuid").withOptionalArg().defaultsTo((Object)"", (Object[])new String[0]);
        ArgumentAcceptingOptionSpec $$17 = $$1.accepts("clientId").withOptionalArg().defaultsTo((Object)"", (Object[])new String[0]);
        ArgumentAcceptingOptionSpec $$18 = $$1.accepts("accessToken").withRequiredArg().required();
        ArgumentAcceptingOptionSpec $$19 = $$1.accepts("version").withRequiredArg().required();
        ArgumentAcceptingOptionSpec $$20 = $$1.accepts("width").withRequiredArg().ofType(Integer.class).defaultsTo((Object)854, (Object[])new Integer[0]);
        ArgumentAcceptingOptionSpec $$21 = $$1.accepts("height").withRequiredArg().ofType(Integer.class).defaultsTo((Object)480, (Object[])new Integer[0]);
        ArgumentAcceptingOptionSpec $$22 = $$1.accepts("fullscreenWidth").withRequiredArg().ofType(Integer.class);
        ArgumentAcceptingOptionSpec $$23 = $$1.accepts("fullscreenHeight").withRequiredArg().ofType(Integer.class);
        ArgumentAcceptingOptionSpec $$24 = $$1.accepts("userProperties").withRequiredArg().defaultsTo((Object)"{}", (Object[])new String[0]);
        ArgumentAcceptingOptionSpec $$25 = $$1.accepts("profileProperties").withRequiredArg().defaultsTo((Object)"{}", (Object[])new String[0]);
        ArgumentAcceptingOptionSpec $$26 = $$1.accepts("assetIndex").withRequiredArg();
        ArgumentAcceptingOptionSpec $$27 = $$1.accepts("userType").withRequiredArg().defaultsTo((Object)"legacy", (Object[])new String[0]);
        ArgumentAcceptingOptionSpec $$28 = $$1.accepts("versionType").withRequiredArg().defaultsTo((Object)"release", (Object[])new String[0]);
        NonOptionArgumentSpec $$29 = $$1.nonOptions();
        OptionSet $$30 = $$1.parse($$0);
        File $$31 = (File)Main.a($$30, $$7);
        String $$32 = (String)Main.a($$30, $$19);
        String $$33 = "Pre-bootstrap";
        try {
            String $$39;
            fhb.a $$40;
            if ($$30.has((OptionSpec)$$2)) {
                bnl.f.a(bnj.a);
            }
            Stopwatch $$34 = Stopwatch.createStarted((Ticker)Ticker.systemTicker());
            Stopwatch $$35 = Stopwatch.createStarted((Ticker)Ticker.systemTicker());
            gvu.a.a(gvq.z, $$34);
            gvu.a.a(gvq.A, $$35);
            ab.a();
            CompletableFuture<?> $$36 = azx.a(azw.t);
            o.g();
            Logger $$37 = LogUtils.getLogger();
            $$33 = "Bootstrap";
            akt.a();
            gvu.a.a(akt.b.get());
            akt.c();
            $$33 = "Argument parsing";
            List $$38 = $$30.valuesOf((OptionSpec)$$29);
            if (!$$38.isEmpty()) {
                $$37.info("Completely ignored arguments: {}", (Object)$$38);
            }
            if (($$40 = fhb.a.a($$39 = (String)$$27.value($$30))) == null) {
                $$37.warn("Unrecognized user type: {}", (Object)$$39);
            }
            String $$41 = (String)Main.a($$30, $$10);
            Proxy $$42 = Proxy.NO_PROXY;
            if ($$41 != null) {
                try {
                    $$42 = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress($$41, (int)((Integer)Main.a($$30, $$11))));
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            final String $$43 = (String)Main.a($$30, $$12);
            final String $$44 = (String)Main.a($$30, $$13);
            if (!$$42.equals(Proxy.NO_PROXY) && Main.c($$43) && Main.c($$44)) {
                Authenticator.setDefault(new Authenticator(){

                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication($$43, $$44.toCharArray());
                    }
                });
            }
            int $$45 = (Integer)Main.a($$30, $$20);
            int $$46 = (Integer)Main.a($$30, $$21);
            OptionalInt $$47 = Main.a((Integer)Main.a($$30, $$22));
            OptionalInt $$48 = Main.a((Integer)Main.a($$30, $$23));
            boolean $$49 = $$30.has("fullscreen");
            boolean $$50 = $$30.has("demo");
            boolean $$51 = $$30.has("disableMultiplayer");
            boolean $$52 = $$30.has("disableChat");
            Gson $$53 = new GsonBuilder().registerTypeAdapter(PropertyMap.class, (Object)new PropertyMap.Serializer()).create();
            PropertyMap $$54 = aye.a($$53, (String)Main.a($$30, $$24), PropertyMap.class);
            PropertyMap $$55 = aye.a($$53, (String)Main.a($$30, $$25), PropertyMap.class);
            String $$56 = (String)Main.a($$30, $$28);
            File $$57 = $$30.has((OptionSpec)$$8) ? (File)Main.a($$30, $$8) : new File($$31, "assets/");
            File $$58 = $$30.has((OptionSpec)$$9) ? (File)Main.a($$30, $$9) : new File($$31, "resourcepacks/");
            UUID $$59 = $$30.has((OptionSpec)$$15) ? UndashedUuid.fromStringLenient((String)((String)$$15.value($$30))) : kg.a((String)$$14.value($$30));
            String $$60 = $$30.has((OptionSpec)$$26) ? (String)$$26.value($$30) : null;
            String $$61 = (String)$$30.valueOf((OptionSpec)$$16);
            String $$62 = (String)$$30.valueOf((OptionSpec)$$17);
            String $$63 = (String)Main.a($$30, $$3);
            String $$64 = Main.a((String)Main.a($$30, $$4));
            String $$65 = Main.a((String)Main.a($$30, $$5));
            String $$66 = Main.a((String)Main.a($$30, $$6));
            fhb $$67 = new fhb((String)$$14.value($$30), $$59, (String)$$18.value($$30), Main.b($$61), Main.b($$62), $$40);
            fua $$68 = new fua(new fua.d($$67, $$54, $$55, $$42), new faa($$45, $$46, $$47, $$48, $$49), new fua.a($$31, $$58, $$57, $$60), new fua.b($$50, $$32, $$56, $$51, $$52), new fua.c($$63, $$64, $$65, $$66));
            ad.m();
            $$36.join();
        }
        catch (Throwable $$69) {
            o $$70 = o.a($$69, $$33);
            p $$71 = $$70.a("Initialization");
            ayp.a($$71);
            fgo.a(null, null, $$32, null, $$70);
            fgo.a(null, $$31, $$70);
            return;
        }
        Thread $$74 = new Thread("Client Shutdown Thread"){

            @Override
            public void run() {
                fgo $$0 = fgo.Q();
                if ($$0 == null) {
                    return;
                }
                guo $$1 = $$0.V();
                if ($$1 != null) {
                    $$1.a(true);
                }
            }
        };
        $$74.setUncaughtExceptionHandler(new r((Logger)$$72));
        Runtime.getRuntime().addShutdownHook($$74);
        fgo $$75 = null;
        try {
            Thread.currentThread().setName("Render thread");
            RenderSystem.initRenderThread();
            RenderSystem.beginInitialization();
            $$75 = new fgo((fua)$$73);
            RenderSystem.finishInitialization();
        }
        catch (fub $$76) {
            ad.j();
            $$72.warn("Failed to create window: ", (Throwable)$$76);
            return;
        }
        catch (Throwable $$77) {
            o $$78 = o.a($$77, "Initializing game");
            p $$79 = $$78.a("Initialization");
            ayp.a($$79);
            fgo.a($$75, null, $$73.d.b, null, $$78);
            fgo.a($$75, $$73.c.a, $$78);
            return;
        }
        fgo $$80 = $$75;
        $$80.f();
        fbe.a();
        try {
            $$80.q();
        }
        finally {
            $$80.n();
        }
    }

    @Nullable
    private static String a(@Nullable String $$0) {
        if ($$0 == null) {
            return null;
        }
        return StringEscapeUtils.unescapeJava((String)$$0);
    }

    private static Optional<String> b(String $$0) {
        return $$0.isEmpty() ? Optional.empty() : Optional.of($$0);
    }

    private static OptionalInt a(@Nullable Integer $$0) {
        return $$0 != null ? OptionalInt.of($$0) : OptionalInt.empty();
    }

    @Nullable
    private static <T> T a(OptionSet $$0, OptionSpec<T> $$1) {
        try {
            return (T)$$0.valueOf($$1);
        }
        catch (Throwable $$2) {
            ArgumentAcceptingOptionSpec $$3;
            List $$4;
            if ($$1 instanceof ArgumentAcceptingOptionSpec && !($$4 = ($$3 = (ArgumentAcceptingOptionSpec)$$1).defaultValues()).isEmpty()) {
                return (T)$$4.get(0);
            }
            throw $$2;
        }
    }

    private static boolean c(@Nullable String $$0) {
        return $$0 != null && !$$0.isEmpty();
    }

    static {
        System.setProperty("java.awt.headless", "true");
    }
}

