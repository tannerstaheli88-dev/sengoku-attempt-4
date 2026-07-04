/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import jdk.jfr.consumer.RecordedEvent;

public record bod(Instant a, long b, b c) {
    public static bod a(RecordedEvent $$0) {
        return new bod($$0.getStartTime(), $$0.getLong("heapUsed"), $$0.getString("when").equalsIgnoreCase("before gc") ? bod$b.a : bod$b.b);
    }

    public static a a(Duration $$0, List<bod> $$1, Duration $$2, int $$3) {
        return new a($$0, $$2, $$3, bod.a($$1));
    }

    private static double a(List<bod> $$02) {
        long $$1 = 0L;
        Map<b, List<bod>> $$2 = $$02.stream().collect(Collectors.groupingBy($$0 -> $$0.c));
        List<bod> $$3 = $$2.get((Object)bod$b.a);
        List<bod> $$4 = $$2.get((Object)bod$b.b);
        for (int $$5 = 1; $$5 < $$3.size(); ++$$5) {
            bod $$6 = $$3.get($$5);
            bod $$7 = $$4.get($$5 - 1);
            $$1 += $$6.b - $$7.b;
        }
        Duration $$8 = Duration.between($$02.get((int)1).a, $$02.get((int)($$02.size() - 1)).a);
        return (double)$$1 / (double)$$8.getSeconds();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{bod.class, "timestamp;heapUsed;timing", "a", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{bod.class, "timestamp;heapUsed;timing", "a", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{bod.class, "timestamp;heapUsed;timing", "a", "b", "c"}, this, $$0);
    }

    static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b();
        public static final /* enum */ b b = new b();
        private static final /* synthetic */ b[] c;

        public static b[] values() {
            return (b[])c.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b};
        }

        static {
            c = bod$b.a();
        }
    }

    public record a(Duration a, Duration b, int c, double d) {
        private final Duration a;
        private final Duration b;
        private final int c;
        private final double d;

        public float a() {
            return (float)this.b.toMillis() / (float)this.a.toMillis();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "duration;gcTotalDuration;totalGCs;allocationRateBytesPerSecond", "a", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "duration;gcTotalDuration;totalGCs;allocationRateBytesPerSecond", "a", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "duration;gcTotalDuration;totalGCs;allocationRateBytesPerSecond", "a", "b", "c", "d"}, this, $$0);
        }

        public Duration b() {
            return this.a;
        }

        public Duration c() {
            return this.b;
        }

        public int d() {
            return this.c;
        }

        public double e() {
            return this.d;
        }
    }
}

