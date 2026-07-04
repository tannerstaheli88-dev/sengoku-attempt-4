/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.BoolArgumentType
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.logging.LogUtils
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.slf4j.Logger
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.logging.LogUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Stream;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.slf4j.Logger;

public class tp {
    public static final int a = 15;
    public static final int b = 200;
    private static final Logger c = LogUtils.getLogger();
    private static final int d = 200;
    private static final int e = 1024;
    private static final int f = 3;
    private static final int g = 10000;
    private static final int h = 5;
    private static final int i = 5;
    private static final int j = 5;
    private static final String k = "Structure block entity could not be found";
    private static final tq.a<a> l = new tq.a<a>(a::new);

    private static ArgumentBuilder<et, ?> a(ArgumentBuilder<et, ?> $$0, Function<CommandContext<et>, a> $$12, Function<ArgumentBuilder<et, ?>, ArgumentBuilder<et, ?>> $$2) {
        return $$0.executes($$1 -> ((a)$$12.apply($$1)).d()).then(((RequiredArgumentBuilder)eu.a("numberOfTimes", IntegerArgumentType.integer((int)0)).executes($$1 -> ((a)$$12.apply($$1)).a(new tk(IntegerArgumentType.getInteger((CommandContext)$$1, (String)"numberOfTimes"), false)))).then($$2.apply(eu.a("untilFailed", BoolArgumentType.bool()).executes($$1 -> ((a)$$12.apply($$1)).a(new tk(IntegerArgumentType.getInteger((CommandContext)$$1, (String)"numberOfTimes"), BoolArgumentType.getBool((CommandContext)$$1, (String)"untilFailed")))))));
    }

    private static ArgumentBuilder<et, ?> a(ArgumentBuilder<et, ?> $$02, Function<CommandContext<et>, a> $$1) {
        return tp.a($$02, $$1, (ArgumentBuilder<et, ?> $$0) -> $$0);
    }

    private static ArgumentBuilder<et, ?> b(ArgumentBuilder<et, ?> $$0, Function<CommandContext<et>, a> $$1) {
        return tp.a($$0, $$1, (ArgumentBuilder<et, ?> $$12) -> $$12.then(((RequiredArgumentBuilder)eu.a("rotationSteps", IntegerArgumentType.integer()).executes($$1 -> ((a)$$1.apply($$1)).a(new tk(IntegerArgumentType.getInteger((CommandContext)$$1, (String)"numberOfTimes"), BoolArgumentType.getBool((CommandContext)$$1, (String)"untilFailed")), IntegerArgumentType.getInteger((CommandContext)$$1, (String)"rotationSteps")))).then(eu.a("testsPerRow", IntegerArgumentType.integer()).executes($$1 -> ((a)$$1.apply($$1)).a(new tk(IntegerArgumentType.getInteger((CommandContext)$$1, (String)"numberOfTimes"), BoolArgumentType.getBool((CommandContext)$$1, (String)"untilFailed")), IntegerArgumentType.getInteger((CommandContext)$$1, (String)"rotationSteps"), IntegerArgumentType.getInteger((CommandContext)$$1, (String)"testsPerRow"))))));
    }

    public static void a(CommandDispatcher<et> $$02) {
        ArgumentBuilder<et, ?> $$1 = tp.b(eu.a("onlyRequiredTests", BoolArgumentType.bool()), (CommandContext<et> $$0) -> l.a((CommandContext<et>)$$0, BoolArgumentType.getBool((CommandContext)$$0, (String)"onlyRequiredTests")));
        ArgumentBuilder<et, ?> $$2 = tp.b(eu.a("testClassName", to.a()), (CommandContext<et> $$0) -> l.a((CommandContext<et>)$$0, to.a((CommandContext<et>)$$0, "testClassName")));
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("test").then(eu.a("run").then(tp.b(eu.a("testName", ts.a()), (CommandContext<et> $$0) -> l.b((CommandContext<et>)$$0, "testName"))))).then(eu.a("runmultiple").then(((RequiredArgumentBuilder)eu.a("testName", ts.a()).executes($$0 -> l.b((CommandContext<et>)$$0, "testName").d())).then(eu.a("amount", IntegerArgumentType.integer()).executes($$0 -> l.a(IntegerArgumentType.getInteger((CommandContext)$$0, (String)"amount")).b((CommandContext<et>)$$0, "testName").d()))))).then(tp.b(eu.a("runall").then($$2), l::d))).then(tp.a(eu.a("runthese"), l::b))).then(tp.a(eu.a("runclosest"), l::a))).then(tp.a(eu.a("runthat"), l::c))).then(tp.b(eu.a("runfailed").then($$1), l::e))).then(eu.a("verify").then(eu.a("testName", ts.a()).executes($$0 -> l.b((CommandContext<et>)$$0, "testName").f())))).then(eu.a("verifyclass").then(eu.a("testClassName", to.a()).executes($$0 -> l.a((CommandContext<et>)$$0, to.a((CommandContext<et>)$$0, "testClassName")).f())))).then(eu.a("locate").then(eu.a("testName", ts.a()).executes($$0 -> l.c((CommandContext<et>)$$0, "minecraft:" + ts.a((CommandContext<et>)$$0, "testName").d()).e())))).then(eu.a("resetclosest").executes($$0 -> l.a((CommandContext<et>)$$0).a()))).then(eu.a("resetthese").executes($$0 -> l.b((CommandContext<et>)$$0).a()))).then(eu.a("resetthat").executes($$0 -> l.c((CommandContext<et>)$$0).a()))).then(eu.a("export").then(eu.a("testName", StringArgumentType.word()).executes($$0 -> tp.b((et)$$0.getSource(), "minecraft:" + StringArgumentType.getString((CommandContext)$$0, (String)"testName")))))).then(eu.a("exportclosest").executes($$0 -> l.a((CommandContext<et>)$$0).c()))).then(eu.a("exportthese").executes($$0 -> l.b((CommandContext<et>)$$0).c()))).then(eu.a("exportthat").executes($$0 -> l.c((CommandContext<et>)$$0).c()))).then(eu.a("clearthat").executes($$0 -> l.c((CommandContext<et>)$$0).b()))).then(eu.a("clearthese").executes($$0 -> l.b((CommandContext<et>)$$0).b()))).then(((LiteralArgumentBuilder)eu.a("clearall").executes($$0 -> l.a((CommandContext<et>)$$0, 200).b())).then(eu.a("radius", IntegerArgumentType.integer()).executes($$0 -> l.a((CommandContext<et>)$$0, ayo.a(IntegerArgumentType.getInteger((CommandContext)$$0, (String)"radius"), 0, 1024)).b())))).then(eu.a("import").then(eu.a("testName", StringArgumentType.word()).executes($$0 -> tp.d((et)$$0.getSource(), StringArgumentType.getString((CommandContext)$$0, (String)"testName")))))).then(eu.a("stop").executes($$0 -> tp.a()))).then(((LiteralArgumentBuilder)eu.a("pos").executes($$0 -> tp.a((et)$$0.getSource(), "pos"))).then(eu.a("var", StringArgumentType.word()).executes($$0 -> tp.a((et)$$0.getSource(), StringArgumentType.getString((CommandContext)$$0, (String)"var")))))).then(eu.a("create").then(((RequiredArgumentBuilder)eu.a("testName", StringArgumentType.word()).suggests(ts::a).executes($$0 -> tp.a((et)$$0.getSource(), StringArgumentType.getString((CommandContext)$$0, (String)"testName"), 5, 5, 5))).then(((RequiredArgumentBuilder)eu.a("width", IntegerArgumentType.integer()).executes($$0 -> tp.a((et)$$0.getSource(), StringArgumentType.getString((CommandContext)$$0, (String)"testName"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"width"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"width"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"width")))).then(eu.a("height", IntegerArgumentType.integer()).then(eu.a("depth", IntegerArgumentType.integer()).executes($$0 -> tp.a((et)$$0.getSource(), StringArgumentType.getString((CommandContext)$$0, (String)"testName"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"width"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"height"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"depth")))))))));
    }

    private static int a(sx $$02) {
        $$02.f().a_(null, $$02.d()).stream().forEach($$0 -> $$0.a(bsr.c.b));
        $$02.e().c($$02.f());
        tn.a($$02.d(), $$02.f());
        tp.a($$02.f(), "Reset succeded for: " + $$02.b(), n.k);
        return 1;
    }

    static Stream<sx> a(et $$0, tk $$1, tl $$22) {
        return $$22.findStructureBlockPos().map($$2 -> tp.a($$2, $$0.e(), $$1)).flatMap(Optional::stream);
    }

    static Stream<sx> a(et $$0, tk $$12, tt $$2, int $$32) {
        return $$2.findTestFunctions().filter($$1 -> tp.a($$0.e(), $$1.d())).map($$3 -> new sx((tr)$$3, tn.a($$32), $$0.e(), $$12));
    }

    private static Optional<sx> a(jd $$0, aqu $$1, tk $$2) {
        drx $$3 = (drx)$$1.c_($$0);
        if ($$3 == null) {
            tp.a($$1, k, n.m);
            return Optional.empty();
        }
        String $$4 = $$3.u();
        Optional<tr> $$5 = sz.e($$4);
        if ($$5.isEmpty()) {
            tp.a($$1, "Test function for test " + $$4 + " could not be found", n.m);
            return Optional.empty();
        }
        tr $$6 = $$5.get();
        sx $$7 = new sx($$6, $$3.l(), $$1, $$2);
        $$7.a($$0);
        if (!tp.a($$1, $$7.s())) {
            return Optional.empty();
        }
        return Optional.of($$7);
    }

    private static int a(et $$0, String $$12, int $$2, int $$3, int $$4) {
        if ($$2 > 48 || $$3 > 48 || $$4 > 48) {
            throw new IllegalArgumentException("The structure must be less than 48 blocks big in each axis");
        }
        aqu $$5 = $$0.e();
        jd $$6 = tp.a($$0).e();
        tn.a($$12.toLowerCase(), $$6, new kh($$2, $$3, $$4), dmm.a, $$5);
        jd $$7 = $$6.d();
        jd $$8 = $$7.b($$2 - 1, 0, $$4 - 1);
        jd.d($$7, $$8).forEach($$1 -> $$5.b((jd)$$1, dga.F.o()));
        tn.a($$6, new jd(1, 0, -1), dmm.a, $$5);
        return 0;
    }

    private static int a(et $$0, String $$1) throws CommandSyntaxException {
        aqu $$4;
        ewy $$2 = (ewy)$$0.h().a(10.0, 1.0f, false);
        jd $$3 = $$2.a();
        Optional<jd> $$5 = tn.a($$3, 15, $$4 = $$0.e());
        if ($$5.isEmpty()) {
            $$5 = tn.a($$3, 200, $$4);
        }
        if ($$5.isEmpty()) {
            $$0.b(wz.b("Can't find a structure block that contains the targeted pos " + String.valueOf($$3)));
            return 0;
        }
        drx $$6 = (drx)$$4.c_($$5.get());
        if ($$6 == null) {
            tp.a($$4, k, n.m);
            return 0;
        }
        jd $$7 = $$3.b($$5.get());
        String $$8 = $$7.u() + ", " + $$7.v() + ", " + $$7.w();
        String $$9 = $$6.u();
        xn $$10 = wz.b($$8).b(xw.a.a(true).a(n.k).a(new xf(xf.a.a, wz.b("Click to copy to clipboard"))).a(new wx(wx.a.f, "final BlockPos " + $$1 + " = new BlockPos(" + $$8 + ");")));
        $$0.a(() -> wz.b("Position relative to " + $$9 + ": ").b($$10), false);
        agf.a($$4, new jd($$3), $$8, -2147418368, 10000);
        return 1;
    }

    static int a() {
        td.a.a();
        return 1;
    }

    static int a(et $$02, aqu $$1, ta $$2) {
        $$2.a(new b($$02));
        ti $$3 = new ti($$2.a());
        $$3.a(new c($$1, $$3));
        $$3.a($$0 -> sz.a($$0.u()));
        $$2.b();
        return 1;
    }

    static int a(et $$0, drx $$1) {
        String $$2 = $$1.c();
        if (!$$1.b(true)) {
            tp.c($$0, "Failed to save structure " + $$2);
        }
        return tp.b($$0, $$2);
    }

    private static int b(et $$0, String $$1) {
        Path $$2 = Paths.get(tn.c, new String[0]);
        akr $$3 = akr.a($$1);
        Path $$4 = $$0.e().q().a($$3, ".nbt");
        Path $$5 = pf.a(ly.a, $$4, $$3.a(), $$2);
        if ($$5 == null) {
            tp.c($$0, "Failed to export " + String.valueOf($$4));
            return 1;
        }
        try {
            v.c($$5.getParent());
        }
        catch (IOException $$6) {
            tp.c($$0, "Could not create folder " + String.valueOf($$5.getParent()));
            c.error("Could not create export folder", (Throwable)$$6);
            return 1;
        }
        tp.c($$0, "Exported " + $$1 + " to " + String.valueOf($$5.toAbsolutePath()));
        return 0;
    }

    private static boolean a(aqu $$0, String $$1) {
        if ($$0.q().b(akr.a($$1)).isEmpty()) {
            tp.a($$0, "Test structure " + $$1 + " could not be found", n.m);
            return false;
        }
        return true;
    }

    static jd a(et $$0) {
        jd $$1 = jd.a($$0.d());
        int $$2 = $$0.e().a(dyy.a.b, $$1).v();
        return new jd($$1.u(), $$2 + 1, $$1.w() + 3);
    }

    static void c(et $$0, String $$1) {
        $$0.a(() -> wz.b($$1), false);
    }

    private static int d(et $$0, String $$1) {
        Path $$2 = Paths.get(tn.c, $$1 + ".snbt");
        akr $$3 = akr.b($$1);
        Path $$4 = $$0.e().q().a($$3, ".nbt");
        try {
            BufferedReader $$5 = Files.newBufferedReader($$2);
            String $$6 = IOUtils.toString((Reader)$$5);
            Files.createDirectories($$4.getParent(), new FileAttribute[0]);
            try (OutputStream $$7 = Files.newOutputStream($$4, new OpenOption[0]);){
                uo.a(uq.a($$6), $$7);
            }
            $$0.e().q().d($$3);
            tp.c($$0, "Imported to " + String.valueOf($$4.toAbsolutePath()));
            return 0;
        }
        catch (CommandSyntaxException | IOException $$8) {
            c.error("Failed to load structure {}", (Object)$$1, (Object)$$8);
            return 1;
        }
    }

    static void a(aqu $$02, String $$1, n $$22) {
        $$02.a($$0 -> true).forEach($$2 -> $$2.a(wz.b($$1).a($$22)));
    }

    record b(et a) implements st
    {
        @Override
        public void a(sr $$0) {
            tp.c(this.a, "Starting batch: " + $$0.a());
        }

        @Override
        public void b(sr $$0) {
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "source", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "source", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "source", "a"}, this, $$0);
        }
    }

    public record c(aqu a, ti b) implements sy
    {
        @Override
        public void a(sx $$0) {
        }

        @Override
        public void a(sx $$0, ta $$1) {
            tp$c.a(this.a, this.b);
        }

        @Override
        public void b(sx $$0, ta $$1) {
            tp$c.a(this.a, this.b);
        }

        @Override
        public void a(sx $$0, sx $$1, ta $$2) {
            this.b.a($$1);
        }

        private static void a(aqu $$0, ti $$1) {
            if ($$1.i()) {
                tp.a($$0, "GameTest done! " + $$1.h() + " tests were run", n.p);
                if ($$1.d()) {
                    tp.a($$0, $$1.a() + " required tests failed :(", n.m);
                } else {
                    tp.a($$0, "All required tests passed :)", n.k);
                }
                if ($$1.e()) {
                    tp.a($$0, $$1.b() + " optional tests failed", n.h);
                }
            }
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "level;tracker", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "level;tracker", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "level;tracker", "a", "b"}, this, $$0);
        }
    }

    public static class a {
        private final tq<a> a;

        public a(tq<a> $$0) {
            this.a = $$0;
        }

        public int a() {
            tp.a();
            return tp.a(this.a.a(), tk.a(), this.a).map(tp::a).toList().isEmpty() ? 0 : 1;
        }

        private <T> void a(Stream<T> $$0, ToIntFunction<T> $$1, Runnable $$2, Consumer<Integer> $$3) {
            int $$4 = $$0.mapToInt($$1).sum();
            if ($$4 == 0) {
                $$2.run();
            } else {
                $$3.accept($$4);
            }
        }

        public int b() {
            tp.a();
            et $$0 = this.a.a();
            aqu $$12 = $$0.e();
            ta.a($$12);
            this.a(this.a.findStructureBlockPos(), $$1 -> {
                drx $$2 = (drx)$$12.c_((jd)$$1);
                if ($$2 == null) {
                    return 0;
                }
                ejj $$3 = tn.b($$2);
                tn.a($$3, $$12);
                return 1;
            }, () -> tp.a($$12, "Could not find any structures to clear", n.m), $$1 -> tp.c($$0, "Cleared " + $$1 + " structures"));
            return 1;
        }

        public int c() {
            MutableBoolean $$0 = new MutableBoolean(true);
            et $$12 = this.a.a();
            aqu $$2 = $$12.e();
            this.a(this.a.findStructureBlockPos(), $$3 -> {
                drx $$4 = (drx)$$2.c_((jd)$$3);
                if ($$4 == null) {
                    tp.a($$2, tp.k, n.m);
                    $$0.setFalse();
                    return 0;
                }
                if (tp.a($$12, $$4) != 0) {
                    $$0.setFalse();
                }
                return 1;
            }, () -> tp.a($$2, "Could not find any structures to export", n.m), $$1 -> tp.c($$12, "Exported " + $$1 + " structures"));
            return $$0.getValue() != false ? 0 : 1;
        }

        int f() {
            tp.a();
            et $$0 = this.a.a();
            aqu $$1 = $$0.e();
            jd $$2 = tp.a($$0);
            List<sx> $$3 = Stream.concat(tp.a($$0, tk.a(), this.a), tp.a($$0, tk.a(), this.a, 0)).toList();
            int $$4 = 10;
            ta.a($$1);
            sz.d();
            ArrayList<sr> $$5 = new ArrayList<sr>();
            for (sx $$6 : $$3) {
                for (dmm $$7 : dmm.values()) {
                    ArrayList<sx> $$8 = new ArrayList<sx>();
                    for (int $$9 = 0; $$9 < 100; ++$$9) {
                        sx $$10 = new sx($$6.u(), $$7, $$1, new tk(1, true));
                        $$8.add($$10);
                    }
                    sr $$11 = ss.a($$8, $$6.u().b(), (long)$$7.ordinal());
                    $$5.add($$11);
                }
            }
            tm $$12 = new tm($$2, 10, true);
            ta $$13 = ta.a.a($$5, $$1).a(ss.a(100)).a((ta.c)$$12).a($$12).a(true).a();
            return tp.a($$0, $$1, $$13);
        }

        public int a(tk $$0, int $$1, int $$2) {
            tp.a();
            et $$3 = this.a.a();
            aqu $$4 = $$3.e();
            jd $$5 = tp.a($$3);
            List<sx> $$6 = Stream.concat(tp.a($$3, $$0, this.a), tp.a($$3, $$0, this.a, $$1)).toList();
            if ($$6.isEmpty()) {
                tp.c($$3, "No tests found");
                return 0;
            }
            ta.a($$4);
            sz.d();
            tp.c($$3, "Running " + $$6.size() + " tests...");
            ta $$7 = ta.a.b($$6, $$4).a((ta.c)new tm($$5, $$2, false)).a();
            return tp.a($$3, $$4, $$7);
        }

        public int a(int $$0, int $$1) {
            return this.a(tk.a(), $$0, $$1);
        }

        public int a(int $$0) {
            return this.a(tk.a(), $$0, 8);
        }

        public int a(tk $$0, int $$1) {
            return this.a($$0, $$1, 8);
        }

        public int a(tk $$0) {
            return this.a($$0, 0, 8);
        }

        public int d() {
            return this.a(tk.a());
        }

        public int e() {
            tp.c(this.a.a(), "Started locating test structures, this might take a while..");
            MutableInt $$0 = new MutableInt(0);
            jd $$1 = jd.a(this.a.a().d());
            this.a.findStructureBlockPos().forEach($$2 -> {
                drx $$3 = (drx)this.a.a().e().c_((jd)$$2);
                if ($$3 == null) {
                    return;
                }
                ji $$4 = $$3.l().a(ji.c);
                jd $$5 = $$3.aD_().a($$4, 2);
                int $$6 = (int)$$4.g().p();
                String $$7 = String.format("/tp @s %d %d %d %d 0", $$5.u(), $$5.v(), $$5.w(), $$6);
                int $$8 = $$1.u() - $$2.u();
                int $$9 = $$1.w() - $$2.w();
                int $$10 = ayo.d(ayo.c((float)($$8 * $$8 + $$9 * $$9)));
                xn $$11 = xc.a(wz.a("chat.coordinates", $$2.u(), $$2.v(), $$2.w())).a($$1 -> $$1.a(n.k).a(new wx(wx.a.d, $$7)).a(new xf(xf.a.a, wz.c("chat.coordinates.tooltip"))));
                xn $$122 = wz.b("Found structure at: ").b($$11).f(" (distance: " + $$10 + ")");
                this.a.a().a(() -> $$122, false);
                $$0.increment();
            });
            int $$22 = $$0.intValue();
            if ($$22 == 0) {
                tp.a(this.a.a().e(), "No such test structure found", n.m);
                return 0;
            }
            tp.a(this.a.a().e(), "Finished locating, found " + $$22 + " structure(s)", n.k);
            return 1;
        }
    }
}

