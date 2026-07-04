/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;

public class alo {
    private static final Logger a = LogUtils.getLogger();

    public static <D, R> CompletableFuture<R> a(c $$0, f<D> $$12, e<D, R> $$22, Executor $$3, Executor $$42) {
        try {
            Pair<ddr, atu> $$5 = $$0.a.a();
            atu $$6 = (atu)$$5.getSecond();
            jt<ala> $$7 = ala.a();
            jt<ala> $$8 = alo.b($$6, $$7, ala.b, akm.a);
            ka.b $$9 = $$8.b(ala.c);
            ka.b $$10 = akm.a((aue)$$6, (ka)$$9, akm.b);
            ddr $$11 = (ddr)$$5.getFirst();
            b<D> $$122 = $$12.get(new a($$6, $$11, $$9, $$10));
            jt<ala> $$13 = $$8.a(ala.c, $$122.b);
            return ((CompletableFuture)alc.a($$6, $$13, $$11.b(), $$0.b(), $$0.c(), $$3, $$42).whenComplete(($$1, $$2) -> {
                if ($$2 != null) {
                    $$6.close();
                }
            })).thenApplyAsync($$4 -> {
                $$4.g();
                return $$22.create($$6, (alc)$$4, $$13, $$3.a);
            }, $$42);
        }
        catch (Exception $$14) {
            return CompletableFuture.failedFuture($$14);
        }
    }

    private static ka.b a(aue $$0, jt<ala> $$1, ala $$2, List<akm.c<?>> $$3) {
        ka.b $$4 = $$1.b($$2);
        return akm.a($$0, (ka)$$4, $$3);
    }

    private static jt<ala> b(aue $$0, jt<ala> $$1, ala $$2, List<akm.c<?>> $$3) {
        ka.b $$4 = alo.a($$0, $$1, $$2, $$3);
        return $$1.a($$2, $$4);
    }

    public static final class c
    extends Record {
        final d a;
        private final eu.a b;
        private final int c;

        public c(d $$0, eu.a $$1, int $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "packConfig;commandSelection;functionCompilationLevel", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "packConfig;commandSelection;functionCompilationLevel", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "packConfig;commandSelection;functionCompilationLevel", "a", "b", "c"}, this, $$0);
        }

        public d a() {
            return this.a;
        }

        public eu.a b() {
            return this.b;
        }

        public int c() {
            return this.c;
        }
    }

    public record d(atp a, ddr b, boolean c, boolean d) {
        private final atp a;
        private final ddr b;
        private final boolean c;
        private final boolean d;

        public Pair<ddr, atu> a() {
            ddr $$0 = MinecraftServer.a(this.a, this.b, this.d, this.c);
            List<asq> $$1 = this.a.g();
            atx $$2 = new atx(ass.b, $$1);
            return Pair.of((Object)$$0, (Object)$$2);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{d.class, "packRepository;initialDataConfig;safeMode;initMode", "a", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{d.class, "packRepository;initialDataConfig;safeMode;initMode", "a", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{d.class, "packRepository;initialDataConfig;safeMode;initMode", "a", "b", "c", "d"}, this, $$0);
        }

        public atp b() {
            return this.a;
        }

        public ddr c() {
            return this.b;
        }

        public boolean d() {
            return this.c;
        }

        public boolean e() {
            return this.d;
        }
    }

    public record a(aue a, ddr b, ka.b c, ka.b d) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "resources;dataConfiguration;datapackWorldgen;datapackDimensions", "a", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "resources;dataConfiguration;datapackWorldgen;datapackDimensions", "a", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "resources;dataConfiguration;datapackWorldgen;datapackDimensions", "a", "b", "c", "d"}, this, $$0);
        }
    }

    @FunctionalInterface
    public static interface f<D> {
        public b<D> get(a var1);
    }

    public static final class b<D>
    extends Record {
        final D a;
        final ka.b b;

        public b(D $$0, ka.b $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "cookie;finalDimensions", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "cookie;finalDimensions", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "cookie;finalDimensions", "a", "b"}, this, $$0);
        }

        public D a() {
            return this.a;
        }

        public ka.b b() {
            return this.b;
        }
    }

    @FunctionalInterface
    public static interface e<D, R> {
        public R create(atu var1, alc var2, jt<ala> var3, D var4);
    }
}

