/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import java.io.PrintStream;
import java.time.Duration;
import java.time.Instant;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.function.Supplier;
import org.slf4j.Logger;

public class akt {
    public static final PrintStream a = System.out;
    private static volatile boolean c;
    private static final Logger d;
    public static final AtomicLong b;

    public static void a() {
        if (c) {
            return;
        }
        c = true;
        Instant $$0 = Instant.now();
        if (lt.aA.f().isEmpty()) {
            throw new IllegalStateException("Unable to load registries");
        }
        diy.b();
        dhj.b();
        if (bsx.a(bsx.by) == null) {
            throw new IllegalStateException("Failed loading EntityTypes");
        }
        hk.a();
        kx.a();
        kj.a();
        lt.a();
        ctb.a();
        akt.d();
        b.set(Duration.between($$0, Instant.now()).toMillis());
    }

    private static <T> void a(Iterable<T> $$0, Function<T, String> $$1, Set<String> $$2) {
        tw $$32 = tw.a();
        $$0.forEach($$3 -> {
            String $$4 = (String)$$1.apply($$3);
            if (!$$32.b($$4)) {
                $$2.add($$4);
            }
        });
    }

    private static void a(final Set<String> $$0) {
        final tw $$1 = tw.a();
        dcs.a(new dcs.c(){

            @Override
            public <T extends dcs.g<T>> void a(dcs.e<T> $$02, dcs.f<T> $$12) {
                if (!$$1.b($$02.b())) {
                    $$0.add($$02.a());
                }
            }
        });
    }

    public static Set<String> b() {
        TreeSet<String> $$02 = new TreeSet<String>();
        akt.a(lt.s, bur::c, $$02);
        akt.a(lt.f, bsx::g, $$02);
        akt.a(lt.d, brx::d, $$02);
        akt.a(lt.g, cul::a, $$02);
        akt.a(lt.e, dfy::g, $$02);
        akt.a(lt.k, $$0 -> "stat." + $$0.toString().replace(':', '.'), $$02);
        akt.a($$02);
        return $$02;
    }

    public static void a(Supplier<String> $$0) {
        if (!c) {
            throw akt.b($$0);
        }
    }

    private static RuntimeException b(Supplier<String> $$0) {
        try {
            String $$1 = $$0.get();
            return new IllegalArgumentException("Not bootstrapped (called from " + $$1 + ")");
        }
        catch (Exception $$2) {
            IllegalArgumentException $$3 = new IllegalArgumentException("Not bootstrapped (failed to resolve location)");
            $$3.addSuppressed($$2);
            return $$3;
        }
    }

    public static void c() {
        akt.a(() -> "validate");
        if (ab.aV) {
            akt.b().forEach($$0 -> d.error("Missing translations: {}", $$0));
            eu.b();
        }
        bux.a();
    }

    private static void d() {
        if (d.isDebugEnabled()) {
            System.setErr(new akw("STDERR", System.err));
            System.setOut(new akw("STDOUT", a));
        } else {
            System.setErr(new aky("STDERR", System.err));
            System.setOut(new aky("STDOUT", a));
        }
    }

    public static void a(String $$0) {
        a.println($$0);
    }

    static {
        d = LogUtils.getLogger();
        b = new AtomicLong(-1L);
    }
}

