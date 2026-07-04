/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.util.Pair
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import javax.annotation.Nullable;
import jdk.jfr.consumer.RecordedEvent;
import jdk.jfr.consumer.RecordingFile;

public class bnu {
    private Instant a = Instant.EPOCH;
    private Instant b = Instant.EPOCH;
    private final List<bnz> c = Lists.newArrayList();
    private final List<bob> d = Lists.newArrayList();
    private final Map<bof, a> e = Maps.newHashMap();
    private final Map<bof, a> f = Maps.newHashMap();
    private final Map<boa, a> g = Maps.newHashMap();
    private final Map<boa, a> h = Maps.newHashMap();
    private final List<boc> i = Lists.newArrayList();
    private final List<boc> j = Lists.newArrayList();
    private int k;
    private Duration l = Duration.ZERO;
    private final List<bod> m = Lists.newArrayList();
    private final List<bog> n = Lists.newArrayList();
    private final List<boh> o = Lists.newArrayList();
    @Nullable
    private Duration p = null;

    private bnu(Stream<RecordedEvent> $$0) {
        this.a($$0);
    }

    public static bnv a(Path $$0) {
        bnv bnv2;
        final RecordingFile $$1 = new RecordingFile($$0);
        try {
            Iterator<RecordedEvent> $$2 = new Iterator<RecordedEvent>(){

                @Override
                public boolean hasNext() {
                    return $$1.hasMoreEvents();
                }

                public RecordedEvent a() {
                    if (!this.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    try {
                        return $$1.readEvent();
                    }
                    catch (IOException $$0) {
                        throw new UncheckedIOException($$0);
                    }
                }

                @Override
                public /* synthetic */ Object next() {
                    return this.a();
                }
            };
            Stream<RecordedEvent> $$3 = StreamSupport.stream(Spliterators.spliteratorUnknownSize($$2, 1297), false);
            bnv2 = new bnu($$3).a();
        }
        catch (Throwable throwable) {
            try {
                try {
                    $$1.close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw throwable;
            }
            catch (IOException $$4) {
                throw new UncheckedIOException($$4);
            }
        }
        $$1.close();
        return bnv2;
    }

    private bnv a() {
        Duration $$0 = Duration.between(this.a, this.b);
        return new bnv(this.a, this.b, $$0, this.p, this.o, this.d, bod.a($$0, this.m, this.l, this.k), bog.a(this.n), bnu.a($$0, this.e), bnu.a($$0, this.f), bnu.a($$0, this.h), bnu.a($$0, this.g), boc.a($$0, this.i), boc.a($$0, this.j), this.c);
    }

    private void a(Stream<RecordedEvent> $$02) {
        $$02.forEach($$0 -> {
            if ($$0.getEndTime().isAfter(this.b) || this.b.equals(Instant.EPOCH)) {
                this.b = $$0.getEndTime();
            }
            if ($$0.getStartTime().isBefore(this.a) || this.a.equals(Instant.EPOCH)) {
                this.a = $$0.getStartTime();
            }
            switch ($$0.getEventType().getName()) {
                case "minecraft.ChunkGeneration": {
                    this.c.add(bnz.a($$0));
                    break;
                }
                case "minecraft.LoadWorld": {
                    this.p = $$0.getDuration();
                    break;
                }
                case "minecraft.ServerTickTime": {
                    this.o.add(boh.a($$0));
                    break;
                }
                case "minecraft.PacketReceived": {
                    this.a((RecordedEvent)$$0, $$0.getInt("bytes"), this.e);
                    break;
                }
                case "minecraft.PacketSent": {
                    this.a((RecordedEvent)$$0, $$0.getInt("bytes"), this.f);
                    break;
                }
                case "minecraft.ChunkRegionRead": {
                    this.b((RecordedEvent)$$0, $$0.getInt("bytes"), this.g);
                    break;
                }
                case "minecraft.ChunkRegionWrite": {
                    this.b((RecordedEvent)$$0, $$0.getInt("bytes"), this.h);
                    break;
                }
                case "jdk.ThreadAllocationStatistics": {
                    this.n.add(bog.a($$0));
                    break;
                }
                case "jdk.GCHeapSummary": {
                    this.m.add(bod.a($$0));
                    break;
                }
                case "jdk.CPULoad": {
                    this.d.add(bob.a($$0));
                    break;
                }
                case "jdk.FileWrite": {
                    this.a((RecordedEvent)$$0, this.i, "bytesWritten");
                    break;
                }
                case "jdk.FileRead": {
                    this.a((RecordedEvent)$$0, this.j, "bytesRead");
                    break;
                }
                case "jdk.GarbageCollection": {
                    ++this.k;
                    this.l = this.l.plus($$0.getDuration());
                    break;
                }
            }
        });
    }

    private void a(RecordedEvent $$02, int $$1, Map<bof, a> $$2) {
        $$2.computeIfAbsent(bof.a($$02), $$0 -> new a()).a($$1);
    }

    private void b(RecordedEvent $$02, int $$1, Map<boa, a> $$2) {
        $$2.computeIfAbsent(boa.a($$02), $$0 -> new a()).a($$1);
    }

    private void a(RecordedEvent $$0, List<boc> $$1, String $$2) {
        $$1.add(new boc($$0.getDuration(), $$0.getString("path"), $$0.getLong($$2)));
    }

    private static <T> boe<T> a(Duration $$02, Map<T, a> $$1) {
        List $$2 = $$1.entrySet().stream().map($$0 -> Pair.of($$0.getKey(), (Object)((a)$$0.getValue()).a())).toList();
        return new boe($$02, $$2);
    }

    public static final class a {
        private long a;
        private long b;

        public void a(int $$0) {
            this.b += (long)$$0;
            ++this.a;
        }

        public boe.a a() {
            return new boe.a(this.a, this.b);
        }
    }
}

