/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Stopwatch
 *  com.google.common.base.Ticker
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.ImmutableSet$Builder
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.objects.ObjectOpenHashSet
 *  org.slf4j.Logger
 *  oshi.SystemInfo
 *  oshi.hardware.CentralProcessor
 */
import com.google.common.base.Stopwatch;
import com.google.common.base.Ticker;
import com.google.common.collect.ImmutableSet;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.stream.IntStream;
import org.slf4j.Logger;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;

public class bov
implements boo {
    private static final Logger a = LogUtils.getLogger();
    private final Set<bom> b = new ObjectOpenHashSet();
    private final bou c = new bou();

    public bov(LongSupplier $$0, boolean $$1) {
        this.b.add(bov.a($$0));
        if ($$1) {
            this.b.addAll(bov.a());
        }
    }

    public static Set<bom> a() {
        ImmutableSet.Builder $$0 = ImmutableSet.builder();
        try {
            a $$12 = new a();
            IntStream.range(0, $$12.a).mapToObj($$1 -> bom.a("cpu#" + $$1, bol.h, () -> $$12.a($$1))).forEach(arg_0 -> ((ImmutableSet.Builder)$$0).add(arg_0));
        }
        catch (Throwable $$2) {
            a.warn("Failed to query cpu, no cpu stats will be recorded", $$2);
        }
        $$0.add((Object)bom.a("heap MiB", bol.e, () -> ac.a(Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory())));
        $$0.addAll(bon.a.a());
        return $$0.build();
    }

    @Override
    public Set<bom> a(Supplier<bnd> $$0) {
        this.b.addAll(this.c.a($$0));
        return this.b;
    }

    public static bom a(final LongSupplier $$02) {
        Stopwatch $$1 = Stopwatch.createUnstarted((Ticker)new Ticker(){

            public long read() {
                return $$02.getAsLong();
            }
        });
        ToDoubleFunction<Stopwatch> $$2 = $$0 -> {
            if ($$0.isRunning()) {
                $$0.stop();
            }
            long $$1 = $$0.elapsed(TimeUnit.NANOSECONDS);
            $$0.reset();
            return $$1;
        };
        bom.d $$3 = new bom.d(2.0f);
        return bom.a("ticktime", bol.d, $$2, $$1).a(Stopwatch::start).a($$3).a();
    }

    static class a {
        private final SystemInfo b = new SystemInfo();
        private final CentralProcessor c = this.b.getHardware().getProcessor();
        public final int a = this.c.getLogicalProcessorCount();
        private long[][] d = this.c.getProcessorCpuLoadTicks();
        private double[] e = this.c.getProcessorCpuLoadBetweenTicks(this.d);
        private long f;

        a() {
        }

        public double a(int $$0) {
            long $$1 = System.currentTimeMillis();
            if (this.f == 0L || this.f + 501L < $$1) {
                this.e = this.c.getProcessorCpuLoadBetweenTicks(this.d);
                this.d = this.c.getProcessorCpuLoadTicks();
                this.f = $$1;
            }
            return this.e[$$0] * 100.0;
        }
    }
}

