/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.slf4j.Logger;

public class alc {
    private static final Logger a = LogUtils.getLogger();
    private static final CompletableFuture<azs> b = CompletableFuture.completedFuture(azs.a);
    private final alb.b c;
    private final a d;
    private final eu e;
    private final czd f;
    private final aww g;
    private final ale h;
    private final alf i;

    private alc(ka.b $$0, cpl $$1, eu.a $$2, int $$3) {
        this.c = new alb.b($$0);
        this.d = new a($$0);
        this.d.a(alc$b.a);
        this.f = new czd(this.d);
        this.g = new aww($$0);
        this.e = new eu($$2, ep.a(this.d, $$1));
        this.h = new ale(this.d);
        this.i = new alf($$3, this.e.a());
    }

    public alf a() {
        return this.i;
    }

    public alb.b b() {
        return this.c;
    }

    public czd c() {
        return this.f;
    }

    public eu d() {
        return this.e;
    }

    public ale e() {
        return this.h;
    }

    public List<aty> f() {
        return List.of(this.g, this.f, this.i, this.h);
    }

    public static CompletableFuture<alc> a(aue $$0, jt<ala> $$1, cpl $$2, eu.a $$3, int $$4, Executor $$5, Executor $$62) {
        return alb.a($$1, $$0, $$5).thenCompose($$6 -> {
            alc $$7 = new alc($$6.a(), $$2, $$3, $$4);
            return ((CompletableFuture)auk.a($$0, $$7.f(), $$5, $$62, b, a.isDebugEnabled()).a().whenComplete(($$1, $$2) -> $$0.d.a(alc$b.b))).thenApply($$1 -> $$7);
        });
    }

    public void g() {
        this.g.a().forEach($$0 -> alc.a(this.c.a(), $$0));
        dpv.f();
        dga.a();
    }

    private static <T> void a(ka $$02, aww.a<T> $$12) {
        akq $$2 = $$12.a();
        Map $$3 = $$12.b().entrySet().stream().collect(Collectors.toUnmodifiableMap($$1 -> awu.a($$2, (akr)$$1.getKey()), $$0 -> List.copyOf((Collection)$$0.getValue())));
        $$02.d($$2).a($$3);
    }

    static class a
    implements jo.a {
        private final ka a;
        b b = alc$b.b;

        a(ka $$0) {
            this.a = $$0;
        }

        public void a(b $$0) {
            this.b = $$0;
        }

        @Override
        public Stream<akq<? extends jz<?>>> a() {
            return this.a.a();
        }

        @Override
        public <T> Optional<jo.b<T>> a(akq<? extends jz<? extends T>> $$02) {
            return this.a.c($$02).map($$0 -> this.a($$0.q(), $$0.v()));
        }

        private <T> jo.b<T> a(final jo.b<T> $$0, final jo.b<T> $$1) {
            return new jo.b.a<T>(){

                @Override
                public jo.b<T> a() {
                    return switch (b.ordinal()) {
                        default -> throw new MatchException(null, null);
                        case 1 -> $$0;
                        case 0 -> $$1;
                    };
                }
            };
        }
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
            c = alc$b.a();
        }
    }
}

