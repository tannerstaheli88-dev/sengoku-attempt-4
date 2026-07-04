/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.MoreObjects
 *  com.google.common.collect.Multimap
 *  com.mojang.authlib.GameProfile
 *  javax.annotation.Nullable
 */
import com.google.common.base.MoreObjects;
import com.google.common.collect.Multimap;
import com.mojang.authlib.GameProfile;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;

public class aea
implements zg<abu> {
    public static final yx<wk, aea> a = zg.a(aea::a, aea::new);
    private final EnumSet<a> b;
    private final List<b> c;

    public aea(EnumSet<a> $$0, Collection<aqv> $$1) {
        this.b = $$0;
        this.c = $$1.stream().map(b::new).toList();
    }

    public aea(a $$0, aqv $$1) {
        this.b = EnumSet.of($$0);
        this.c = List.of(new b($$1));
    }

    public static aea a(Collection<aqv> $$0) {
        EnumSet<a[]> $$1 = EnumSet.of(aea$a.a, new a[]{aea$a.b, aea$a.c, aea$a.d, aea$a.e, aea$a.f});
        return new aea($$1, $$0);
    }

    private aea(wk $$02) {
        this.b = $$02.a(a.class);
        this.c = $$02.a((? super vw $$0) -> {
            c $$1 = new c($$0.n());
            for (a $$2 : this.b) {
                $$2.g.read($$1, (wk)((Object)$$0));
            }
            return $$1.a();
        });
    }

    @Override
    private void a(wk $$02) {
        $$02.a(this.b, a.class);
        $$02.a(this.c, (? super vw $$0, T $$1) -> {
            $$0.a($$1.a());
            for (a $$2 : this.b) {
                $$2.h.write((wk)((Object)$$0), (b)$$1);
            }
        });
    }

    @Override
    public zi<aea> a() {
        return agg.af;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    public EnumSet<a> b() {
        return this.b;
    }

    public List<b> e() {
        return this.c;
    }

    public List<b> f() {
        return this.b.contains((Object)aea$a.a) ? this.c : List.of();
    }

    public String toString() {
        return MoreObjects.toStringHelper((Object)this).add("actions", this.b).add("entries", this.c).toString();
    }

    public static final class b
    extends Record {
        private final UUID a;
        @Nullable
        private final GameProfile b;
        private final boolean c;
        private final int d;
        private final dct e;
        @Nullable
        private final wz f;
        @Nullable
        final xq.a g;

        b(aqv $$0) {
            this($$0.cz(), $$0.fX(), true, $$0.c.k(), $$0.e.b(), $$0.O(), x.a($$0.ac(), xq::a));
        }

        public b(UUID $$0, @Nullable GameProfile $$1, boolean $$2, int $$3, dct $$4, @Nullable wz $$5, @Nullable xq.a $$6) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
            this.e = $$4;
            this.f = $$5;
            this.g = $$6;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "profileId;profile;listed;latency;gameMode;displayName;chatSession", "a", "b", "c", "d", "e", "f", "g"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "profileId;profile;listed;latency;gameMode;displayName;chatSession", "a", "b", "c", "d", "e", "f", "g"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "profileId;profile;listed;latency;gameMode;displayName;chatSession", "a", "b", "c", "d", "e", "f", "g"}, this, $$0);
        }

        public UUID a() {
            return this.a;
        }

        @Nullable
        public GameProfile b() {
            return this.b;
        }

        public boolean c() {
            return this.c;
        }

        public int d() {
            return this.d;
        }

        public dct e() {
            return this.e;
        }

        @Nullable
        public wz f() {
            return this.f;
        }

        @Nullable
        public xq.a g() {
            return this.g;
        }
    }

    public static final class aea$a
    extends Enum<aea$a> {
        public static final /* enum */ aea$a a = new aea$a(($$0, $$1) -> {
            GameProfile $$2 = new GameProfile($$0.a, $$1.d(16));
            $$2.getProperties().putAll((Multimap)yv.t.decode($$1));
            $$0.b = $$2;
        }, ($$0, $$1) -> {
            GameProfile $$2 = Objects.requireNonNull($$1.b());
            $$0.a($$2.getName(), 16);
            yv.t.encode($$0, $$2.getProperties());
        });
        public static final /* enum */ aea$a b = new aea$a(($$0, $$1) -> {
            $$0.g = $$1.c(xq.a::a);
        }, ($$0, $$1) -> $$0.a($$1.g, xq.a::a));
        public static final /* enum */ aea$a c = new aea$a(($$0, $$1) -> {
            $$0.e = dct.a($$1.l());
        }, ($$0, $$1) -> $$0.c($$1.e().a()));
        public static final /* enum */ aea$a d = new aea$a(($$0, $$1) -> {
            $$0.c = $$1.readBoolean();
        }, ($$0, $$1) -> $$0.a($$1.c()));
        public static final /* enum */ aea$a e = new aea$a(($$0, $$1) -> {
            $$0.d = $$1.l();
        }, ($$0, $$1) -> $$0.c($$1.d()));
        public static final /* enum */ aea$a f = new aea$a(($$0, $$1) -> {
            $$0.f = vw.a($$1, xb.d);
        }, ($$0, $$1) -> vw.a($$0, $$1.f(), xb.d));
        final a g;
        final b h;
        private static final /* synthetic */ aea$a[] i;

        public static aea$a[] values() {
            return (aea$a[])i.clone();
        }

        public static aea$a valueOf(String $$0) {
            return Enum.valueOf(aea$a.class, $$0);
        }

        private aea$a(a $$0, b $$1) {
            this.g = $$0;
            this.h = $$1;
        }

        private static /* synthetic */ aea$a[] a() {
            return new aea$a[]{a, b, c, d, e, f};
        }

        static {
            i = aea$a.a();
        }

        public static interface a {
            public void read(c var1, wk var2);
        }

        public static interface b {
            public void write(wk var1, aea$b var2);
        }
    }

    static class c {
        final UUID a;
        @Nullable
        GameProfile b;
        boolean c;
        int d;
        dct e = dct.e;
        @Nullable
        wz f;
        @Nullable
        xq.a g;

        c(UUID $$0) {
            this.a = $$0;
        }

        b a() {
            return new b(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }
    }
}

