/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.util.Pair;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Duration;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.annotation.Nullable;

public record bnv(Instant a, Instant b, Duration c, @Nullable Duration d, List<boh> e, List<bob> f, bod.a g, bog.a h, boe<bof> i, boe<bof> j, boe<boa> k, boe<boa> l, boc.a m, boc.a n, List<bnz> o) {
    private final Instant a;
    private final Instant b;
    private final Duration c;
    @Nullable
    private final Duration d;
    private final List<boh> e;
    private final List<bob> f;
    private final bod.a g;
    private final bog.a h;
    private final boe<bof> i;
    private final boe<bof> j;
    private final boe<boa> k;
    private final boe<boa> l;
    private final boc.a m;
    private final boc.a n;
    private final List<bnz> o;

    public List<Pair<dvz, boj<bnz>>> a() {
        Map<dvz, List<bnz>> $$02 = this.o.stream().collect(Collectors.groupingBy(bnz::d));
        return $$02.entrySet().stream().map($$0 -> Pair.of((Object)((dvz)$$0.getKey()), boj.a((List)$$0.getValue()))).sorted(Comparator.comparing($$0 -> ((boj)$$0.getSecond()).f()).reversed()).toList();
    }

    public String b() {
        return new bnx().a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{bnv.class, "recordingStarted;recordingEnded;recordingDuration;worldCreationDuration;tickTimes;cpuLoadStats;heapSummary;threadAllocationSummary;receivedPacketsSummary;sentPacketsSummary;writtenChunks;readChunks;fileWrites;fileReads;chunkGenStats", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{bnv.class, "recordingStarted;recordingEnded;recordingDuration;worldCreationDuration;tickTimes;cpuLoadStats;heapSummary;threadAllocationSummary;receivedPacketsSummary;sentPacketsSummary;writtenChunks;readChunks;fileWrites;fileReads;chunkGenStats", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{bnv.class, "recordingStarted;recordingEnded;recordingDuration;worldCreationDuration;tickTimes;cpuLoadStats;heapSummary;threadAllocationSummary;receivedPacketsSummary;sentPacketsSummary;writtenChunks;readChunks;fileWrites;fileReads;chunkGenStats", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o"}, this, $$0);
    }

    public Instant c() {
        return this.a;
    }

    public Instant d() {
        return this.b;
    }

    public Duration e() {
        return this.c;
    }

    @Nullable
    public Duration f() {
        return this.d;
    }

    public List<boh> g() {
        return this.e;
    }

    public List<bob> h() {
        return this.f;
    }

    public bod.a i() {
        return this.g;
    }

    public bog.a j() {
        return this.h;
    }

    public boe<bof> k() {
        return this.i;
    }

    public boe<bof> l() {
        return this.j;
    }

    public boe<boa> m() {
        return this.k;
    }

    public boe<boa> n() {
        return this.l;
    }

    public boc.a o() {
        return this.m;
    }

    public boc.a p() {
        return this.n;
    }

    public List<bnz> q() {
        return this.o;
    }
}

