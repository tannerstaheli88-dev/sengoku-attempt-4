/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.Lifecycle
 *  it.unimi.dsi.fastutil.booleans.BooleanConsumer
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.Lifecycle;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Function;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class ftm {
    private static final Logger a = LogUtils.getLogger();
    private static final UUID b = UUID.fromString("640a6a92-b6cb-48a0-b391-831586500359");
    private final fgo c;
    private final erf d;

    public ftm(fgo $$0, erf $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    public void a(String $$0, dda $$1, dzw $$2, Function<ka, dzt> $$32, fod $$4) {
        this.c.d(new fno(wz.c("selectWorld.data_read")));
        erf.c $$5 = this.a($$0);
        if ($$5 == null) {
            return;
        }
        atp $$6 = ats.a($$5);
        ddr $$7 = $$1.g();
        try {
            alo.d $$8 = new alo.d($$6, $$7, false, false);
            alp $$9 = this.a($$8, (alo.a $$3) -> {
                dzt.b $$4 = ((dzt)$$32.apply($$3.c())).a($$3.d().d(lu.bb));
                return new alo.b<erj>(new erj($$1, $$2, $$4.d(), $$4.a()), $$4.b());
            }, alp::new);
            this.c.a($$5, $$6, $$9, true);
        }
        catch (Exception $$10) {
            a.warn("Failed to load datapacks, can't proceed with server load", (Throwable)$$10);
            $$5.c();
            this.c.a($$4);
        }
    }

    @Nullable
    private erf.c a(String $$0) {
        try {
            return this.d.d($$0);
        }
        catch (IOException $$1) {
            a.warn("Failed to read level {} data", (Object)$$0, (Object)$$1);
            fku.a(this.c, $$0);
            this.c.a((fod)null);
            return null;
        }
        catch (ewr $$2) {
            a.warn("{}", (Object)$$2.getMessage());
            this.c.a(fnv.a(() -> this.c.a((fod)null)));
            return null;
        }
    }

    public void a(erf.c $$0, alc $$1, jt<ala> $$2, erl $$3) {
        atp $$4 = ats.a($$0);
        atu $$5 = (atu)new alo.d($$4, $$3.D(), false, false).a().getSecond();
        this.c.a($$0, $$4, new alp($$5, $$1, $$2, $$3), true);
    }

    public alp a(Dynamic<?> $$0, boolean $$12, atp $$2) throws Exception {
        alo.d $$3 = erf.a($$0, $$2, $$12);
        return this.a($$3, (alo.a $$1) -> {
            jz<dwz> $$2 = $$1.d().d(lu.bb);
            erc $$3 = erf.a($$0, $$1.b(), $$2, $$1.c());
            return new alo.b<erl>($$3.a(), $$3.b().b());
        }, alp::new);
    }

    public Pair<dda, ftk> a(erf.c $$02) throws Exception {
        final class A
        extends Record {
            final dda a;
            final dzw b;
            final jz<dwz> c;

            A(dda $$0, dzw $$1, jz<dwz> $$2) {
                this.a = $$0;
                this.b = $$1;
                this.c = $$2;
            }

            @Override
            public final String toString() {
                return ObjectMethods.bootstrap("toString", new MethodHandle[]{A.class, "levelSettings;options;existingDimensions", "a", "b", "c"}, this);
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{A.class, "levelSettings;options;existingDimensions", "a", "b", "c"}, this);
            }

            @Override
            public final boolean equals(Object $$0) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{A.class, "levelSettings;options;existingDimensions", "a", "b", "c"}, this, $$0);
            }

            public dda a() {
                return this.a;
            }

            public dzw b() {
                return this.b;
            }

            public jz<dwz> c() {
                return this.c;
            }
        }
        atp $$12 = ats.a($$02);
        Dynamic<?> $$22 = $$02.h();
        alo.d $$32 = erf.a($$22, $$12, false);
        return this.a($$32, (alo.a $$1) -> {
            jz<dwz> $$2 = new ju<dwz>(lu.bb, Lifecycle.stable()).m();
            erc $$3 = erf.a($$22, $$1.b(), $$2, $$1.c());
            return new alo.b<A>(new A($$3.a().J(), $$3.a().y(), $$3.b().c()), $$1.d());
        }, (atu $$0, alc $$1, jt<ala> $$2, D $$3) -> {
            $$0.close();
            return Pair.of((Object)$$3.a, (Object)new ftk($$3.b, new dzt($$3.c), $$2, $$1, $$3.a.g()));
        });
    }

    private <D, R> R a(alo.d $$0, alo.f<D> $$1, alo.e<D, R> $$2) throws Exception {
        alo.c $$3 = new alo.c($$0, eu.a.c, 2);
        CompletableFuture<R> $$4 = alo.a($$3, $$1, $$2, ad.g(), this.c);
        this.c.b($$4::isDone);
        return $$4.get();
    }

    private void a(erf.c $$0, boolean $$1, Runnable $$22, Runnable $$32) {
        xn $$7;
        xn $$6;
        if ($$1) {
            xn $$4 = wz.c("selectWorld.backupQuestion.customized");
            xn $$5 = wz.c("selectWorld.backupWarning.customized");
        } else {
            $$6 = wz.c("selectWorld.backupQuestion.experimental");
            $$7 = wz.c("selectWorld.backupWarning.experimental");
        }
        this.c.a(new fmx($$32, ($$2, $$3) -> {
            if ($$2) {
                fte.a($$0);
            }
            $$22.run();
        }, $$6, $$7, false));
    }

    public static void a(fgo $$0, ftc $$1, Lifecycle $$2, Runnable $$32, boolean $$4) {
        BooleanConsumer $$5 = $$3 -> {
            if ($$3) {
                $$32.run();
            } else {
                $$0.a($$1);
            }
        };
        if ($$4 || $$2 == Lifecycle.stable()) {
            $$32.run();
        } else if ($$2 == Lifecycle.experimental()) {
            $$0.a(new fnb($$5, wz.c("selectWorld.warning.experimental.title"), wz.c("selectWorld.warning.experimental.question")));
        } else {
            $$0.a(new fnb($$5, wz.c("selectWorld.warning.deprecated.title"), wz.c("selectWorld.warning.deprecated.question")));
        }
    }

    public void a(String $$0, Runnable $$1) {
        this.c.d(new fno(wz.c("selectWorld.data_read")));
        erf.c $$2 = this.a($$0);
        if ($$2 == null) {
            return;
        }
        this.a($$2, $$1);
    }

    /*
     * WARNING - void declaration
     */
    private void a(erf.c $$0, Runnable $$1) {
        void $$10;
        void $$11;
        this.c.d(new fno(wz.c("selectWorld.data_read")));
        try {
            Dynamic<?> $$22 = $$0.h();
            erg $$3 = $$0.a($$22);
        }
        catch (IOException | um | us $$4) {
            this.c.a(new foc(this.c, $$2 -> {
                if ($$2) {
                    this.a($$0, $$1);
                } else {
                    $$0.c();
                    $$1.run();
                }
            }, $$0));
            return;
        }
        catch (OutOfMemoryError $$5) {
            aym.b();
            System.gc();
            String $$6 = "Ran out of memory trying to read level data of world folder \"" + $$0.f() + "\"";
            a.error(LogUtils.FATAL_MARKER, $$6);
            OutOfMemoryError $$7 = new OutOfMemoryError("Ran out of memory reading level data");
            $$7.initCause($$5);
            o $$8 = o.a($$7, $$6);
            p $$9 = $$8.a("World details");
            $$9.a("World folder", $$0.f());
            throw new z($$8);
        }
        this.a($$0, (erg)$$11, (Dynamic<?>)$$10, $$1);
    }

    private void a(erf.c $$0, erg $$1, Dynamic<?> $$2, Runnable $$32) {
        if (!$$1.r()) {
            $$0.c();
            this.c.a(new fmw($$32, wz.c("selectWorld.incompatible.title").b(-65536), wz.a("selectWorld.incompatible.description", $$1.k())));
            return;
        }
        erg.a $$42 = $$1.o();
        if ($$42.a()) {
            String $$5 = "selectWorld.backupQuestion." + $$42.c();
            String $$6 = "selectWorld.backupWarning." + $$42.c();
            xn $$7 = wz.c($$5);
            if ($$42.b()) {
                $$7.b(-2142128);
            }
            xn $$8 = wz.a($$6, $$1.k(), ab.b().c());
            this.c.a(new fmx(() -> {
                $$0.c();
                $$32.run();
            }, ($$3, $$4) -> {
                if ($$3) {
                    fte.a($$0);
                }
                this.a($$0, $$2, false, $$32);
            }, $$7, $$8, false));
        } else {
            this.a($$0, $$2, false, $$32);
        }
    }

    /*
     * WARNING - void declaration
     */
    private void a(erf.c $$0, Dynamic<?> $$1, boolean $$2, Runnable $$3) {
        void $$8;
        this.c.d(new fno(wz.c("selectWorld.resource_load")));
        atp $$4 = ats.a($$0);
        try {
            alp $$5 = this.a($$1, $$2, $$4);
            for (dwz $$6 : $$5.c().a().d(lu.bb)) {
                $$6.b().a();
            }
        }
        catch (Exception $$7) {
            a.warn("Failed to load level data or datapacks, can't proceed with server load", (Throwable)$$7);
            if (!$$2) {
                this.c.a(new fng(() -> {
                    $$0.c();
                    $$3.run();
                }, () -> this.a($$0, $$1, true, $$3)));
            } else {
                $$0.c();
                this.c.a(new fmw($$3, wz.c("datapackFailure.safeMode.failed.title"), wz.c("datapackFailure.safeMode.failed.description"), wy.k, true));
            }
            return;
        }
        this.a($$0, (alp)$$8, $$4, $$3);
    }

    private void a(erf.c $$0, alp $$1, atp $$2, Runnable $$3) {
        boolean $$6;
        erl $$4 = $$1.d();
        boolean $$5 = $$4.y().e();
        boolean bl2 = $$6 = $$4.B() != Lifecycle.stable();
        if ($$5 || $$6) {
            this.a($$0, $$5, () -> this.b($$0, $$1, $$2, $$3), () -> {
                $$1.close();
                $$0.c();
                $$3.run();
            });
            return;
        }
        this.b($$0, $$1, $$2, $$3);
    }

    private void b(erf.c $$02, alp $$1, atp $$2, Runnable $$3) {
        gtc $$4 = this.c.ae();
        ((CompletableFuture)((CompletableFuture)((CompletableFuture)this.a($$4, $$02).thenApply($$0 -> true)).exceptionallyComposeAsync($$0 -> {
            a.warn("Failed to load pack: ", $$0);
            return this.a();
        }, (Executor)this.c)).thenAcceptAsync($$5 -> {
            if ($$5.booleanValue()) {
                this.a($$02, $$1, $$4, $$2, $$3);
            } else {
                $$4.e();
                $$1.close();
                $$02.c();
                $$3.run();
            }
        }, (Executor)this.c)).exceptionally($$0 -> {
            this.c.a(o.a($$0, "Load world"));
            return null;
        });
    }

    private void a(erf.c $$0, alp $$1, gtc $$2, atp $$3, Runnable $$4) {
        if ($$0.b()) {
            this.c.a(new fnb($$5 -> {
                if ($$5) {
                    this.a($$0, $$1, $$3);
                } else {
                    $$2.e();
                    $$1.close();
                    $$0.c();
                    $$4.run();
                }
            }, wz.c("selectWorld.warning.lowDiskSpace.title").a(n.m), wz.c("selectWorld.warning.lowDiskSpace.description"), wy.j, wy.k));
        } else {
            this.a($$0, $$1, $$3);
        }
    }

    private void a(erf.c $$0, alp $$1, atp $$2) {
        this.c.a($$0, $$2, $$1, false);
    }

    private CompletableFuture<Void> a(gtc $$0, erf.c $$1) {
        Path $$2 = $$1.a(erd.k);
        if (Files.exists($$2, new LinkOption[0]) && !Files.isDirectory($$2, new LinkOption[0])) {
            $$0.f();
            CompletableFuture<Void> $$3 = $$0.b(b);
            $$0.a(b, $$2);
            return $$3;
        }
        return CompletableFuture.completedFuture(null);
    }

    private CompletableFuture<Boolean> a() {
        CompletableFuture<Boolean> $$0 = new CompletableFuture<Boolean>();
        this.c.a(new fnb($$0::complete, wz.c("multiplayer.texturePrompt.failure.line1"), wz.c("multiplayer.texturePrompt.failure.line2"), wy.i, wy.e));
        return $$0;
    }
}

