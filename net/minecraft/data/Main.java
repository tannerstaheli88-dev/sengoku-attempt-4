/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  joptsimple.AbstractOptionSpec
 *  joptsimple.ArgumentAcceptingOptionSpec
 *  joptsimple.OptionParser
 *  joptsimple.OptionSet
 *  joptsimple.OptionSpec
 *  joptsimple.OptionSpecBuilder
 */
package net.minecraft.data;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import joptsimple.AbstractOptionSpec;
import joptsimple.ArgumentAcceptingOptionSpec;
import joptsimple.OptionParser;
import joptsimple.OptionSet;
import joptsimple.OptionSpec;
import joptsimple.OptionSpecBuilder;
import net.minecraft.obfuscate.DontObfuscate;

public class Main {
    @DontObfuscate
    public static void main(String[] $$02) throws IOException {
        ab.a();
        OptionParser $$1 = new OptionParser();
        AbstractOptionSpec $$2 = $$1.accepts("help", "Show the help menu").forHelp();
        OptionSpecBuilder $$3 = $$1.accepts("server", "Include server generators");
        OptionSpecBuilder $$4 = $$1.accepts("client", "Include client generators");
        OptionSpecBuilder $$5 = $$1.accepts("dev", "Include development tools");
        OptionSpecBuilder $$6 = $$1.accepts("reports", "Include data reports");
        OptionSpecBuilder $$7 = $$1.accepts("validate", "Validate inputs");
        OptionSpecBuilder $$8 = $$1.accepts("all", "Include all generators");
        ArgumentAcceptingOptionSpec $$9 = $$1.accepts("output", "Output folder").withRequiredArg().defaultsTo((Object)"generated", (Object[])new String[0]);
        ArgumentAcceptingOptionSpec $$10 = $$1.accepts("input", "Input folder").withRequiredArg();
        OptionSet $$11 = $$1.parse($$02);
        if ($$11.has((OptionSpec)$$2) || !$$11.hasOptions()) {
            $$1.printHelpOn((OutputStream)System.out);
            return;
        }
        Path $$12 = Paths.get((String)$$9.value($$11), new String[0]);
        boolean $$13 = $$11.has((OptionSpec)$$8);
        boolean $$14 = $$13 || $$11.has((OptionSpec)$$4);
        boolean $$15 = $$13 || $$11.has((OptionSpec)$$3);
        boolean $$16 = $$13 || $$11.has((OptionSpec)$$5);
        boolean $$17 = $$13 || $$11.has((OptionSpec)$$6);
        boolean $$18 = $$13 || $$11.has((OptionSpec)$$7);
        lz $$19 = Main.a($$12, $$11.valuesOf((OptionSpec)$$10).stream().map($$0 -> Paths.get($$0, new String[0])).collect(Collectors.toList()), $$14, $$15, $$16, $$17, $$18, ab.b(), true);
        $$19.a();
    }

    private static <T extends ma> ma.a<T> a(BiFunction<mc, CompletableFuture<jo.a>, T> $$0, CompletableFuture<jo.a> $$1) {
        return $$2 -> (ma)$$0.apply($$2, $$1);
    }

    public static lz a(Path $$02, Collection<Path> $$12, boolean $$22, boolean $$3, boolean $$4, boolean $$5, boolean $$6, ae $$7, boolean $$8) {
        lz $$9 = new lz($$02, $$7, $$8);
        lz.a $$10 = $$9.a($$22 || $$3);
        $$10.a($$1 -> new ph($$1, $$12).a(new pi()));
        CompletableFuture<jo.a> $$11 = CompletableFuture.supplyAsync(pd::a, ad.g());
        lz.a $$122 = $$9.a($$22);
        $$122.a(nq::new);
        lz.a $$13 = $$9.a($$3);
        $$13.a(Main.a(pa::new, $$11));
        $$13.a(Main.a(mg::a, $$11));
        $$13.a(Main.a(ni::a, $$11));
        $$13.a(Main.a(oy::new, $$11));
        pz $$14 = $$13.a(Main.a(qc::new, $$11));
        pz $$15 = $$13.a($$2 -> new qe($$2, $$11, $$14.c()));
        pz $$16 = $$13.a(Main.a(pl::new, $$11));
        pz $$17 = $$13.a(Main.a(pk::new, $$11));
        pz $$18 = $$13.a(Main.a(py::new, $$11));
        $$13.a(Main.a(pm::new, $$11));
        $$13.a(Main.a(pn::new, $$11));
        $$13.a(Main.a(pp::new, $$11));
        $$13.a(Main.a(pq::new, $$11));
        $$13.a(Main.a(pr::new, $$11));
        $$13.a(Main.a(ps::new, $$11));
        $$13.a(Main.a(pt::new, $$11));
        $$13.a(Main.a(pw::new, $$11));
        $$13.a(Main.a(px::new, $$11));
        $$13.a(Main.a(qf::new, $$11));
        $$13.a(Main.a(qd::new, $$11));
        lz.a $$19 = $$9.a($$4);
        $$19.a($$1 -> new pf($$1, $$12));
        lz.a $$20 = $$9.a($$5);
        $$20.a(Main.a(mn::new, $$11));
        $$20.a(Main.a(mq::new, $$11));
        $$20.a(Main.a(mo::new, $$11));
        $$20.a(Main.a(mp::new, $$11));
        $$20.a(ms::new);
        $$20.a(mr::new);
        lz.a $$21 = $$9.a($$3, "bundle");
        $$21.a(Main.a(ox::new, $$11));
        $$21.a($$0 -> nm.a($$0, wz.c("dataPack.bundle.description"), cpl.a(cpn.b)));
        CompletableFuture<kc.g> $$222 = pc.a($$11);
        CompletionStage $$23 = $$222.thenApply(kc.g::b);
        lz.a $$24 = $$9.a($$3, "trade_rebalance");
        $$24.a(Main.a(pa::new, (CompletableFuture<jo.a>)$$23));
        $$24.a($$0 -> nm.a($$0, wz.c("dataPack.trade_rebalance.description"), cpl.a(cpn.c)));
        $$24.a(Main.a(na::a, $$11));
        $$24.a(Main.a(qb::new, $$11));
        $$24.a(Main.a(qa::new, $$11));
        return $$9;
    }
}

