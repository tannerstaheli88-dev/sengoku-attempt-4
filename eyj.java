/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class eyj {
    private static final Map<String, eyj> a = Maps.newHashMap();
    private static final Map<String, eyj> o = Maps.newHashMap();
    public static final eyj b = eyj.b("dummy");
    public static final eyj c = eyj.b("trigger");
    public static final eyj d = eyj.b("deathCount");
    public static final eyj e = eyj.b("playerKillCount");
    public static final eyj f = eyj.b("totalKillCount");
    public static final eyj g = eyj.a("health", true, eyj$a.b);
    public static final eyj h = eyj.a("food", true, eyj$a.a);
    public static final eyj i = eyj.a("air", true, eyj$a.a);
    public static final eyj j = eyj.a("armor", true, eyj$a.a);
    public static final eyj k = eyj.a("xp", true, eyj$a.a);
    public static final eyj l = eyj.a("level", true, eyj$a.a);
    public static final eyj[] m = new eyj[]{eyj.b("teamkill." + n.a.g()), eyj.b("teamkill." + n.b.g()), eyj.b("teamkill." + n.c.g()), eyj.b("teamkill." + n.d.g()), eyj.b("teamkill." + n.e.g()), eyj.b("teamkill." + n.f.g()), eyj.b("teamkill." + n.g.g()), eyj.b("teamkill." + n.h.g()), eyj.b("teamkill." + n.i.g()), eyj.b("teamkill." + n.j.g()), eyj.b("teamkill." + n.k.g()), eyj.b("teamkill." + n.l.g()), eyj.b("teamkill." + n.m.g()), eyj.b("teamkill." + n.n.g()), eyj.b("teamkill." + n.o.g()), eyj.b("teamkill." + n.p.g())};
    public static final eyj[] n = new eyj[]{eyj.b("killedByTeam." + n.a.g()), eyj.b("killedByTeam." + n.b.g()), eyj.b("killedByTeam." + n.c.g()), eyj.b("killedByTeam." + n.d.g()), eyj.b("killedByTeam." + n.e.g()), eyj.b("killedByTeam." + n.f.g()), eyj.b("killedByTeam." + n.g.g()), eyj.b("killedByTeam." + n.h.g()), eyj.b("killedByTeam." + n.i.g()), eyj.b("killedByTeam." + n.j.g()), eyj.b("killedByTeam." + n.k.g()), eyj.b("killedByTeam." + n.l.g()), eyj.b("killedByTeam." + n.m.g()), eyj.b("killedByTeam." + n.n.g()), eyj.b("killedByTeam." + n.o.g()), eyj.b("killedByTeam." + n.p.g())};
    private final String p;
    private final boolean q;
    private final a r;

    private static eyj a(String $$0, boolean $$1, a $$2) {
        eyj $$3 = new eyj($$0, $$1, $$2);
        a.put($$0, $$3);
        return $$3;
    }

    private static eyj b(String $$0) {
        return eyj.a($$0, false, eyj$a.a);
    }

    protected eyj(String $$0) {
        this($$0, false, eyj$a.a);
    }

    protected eyj(String $$0, boolean $$1, a $$2) {
        this.p = $$0;
        this.q = $$1;
        this.r = $$2;
        o.put($$0, this);
    }

    public static Set<String> c() {
        return ImmutableSet.copyOf(a.keySet());
    }

    public static Optional<eyj> a(String $$0) {
        eyj $$1 = o.get($$0);
        if ($$1 != null) {
            return Optional.of($$1);
        }
        int $$22 = $$0.indexOf(58);
        if ($$22 < 0) {
            return Optional.empty();
        }
        return lt.v.b(akr.a($$0.substring(0, $$22), '.')).flatMap($$2 -> eyj.a($$2, akr.a($$0.substring($$22 + 1), '.')));
    }

    private static <T> Optional<eyj> a(avy<T> $$0, akr $$1) {
        return $$0.b().b($$1).map($$0::b);
    }

    public String d() {
        return this.p;
    }

    public boolean e() {
        return this.q;
    }

    public a f() {
        return this.r;
    }

    public static final class a
    extends Enum<a>
    implements azk {
        public static final /* enum */ a a = new a("integer");
        public static final /* enum */ a b = new a("hearts");
        private final String d;
        public static final azk.a<a> c;
        private static final /* synthetic */ a[] e;

        public static a[] values() {
            return (a[])e.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0) {
            this.d = $$0;
        }

        public String a() {
            return this.d;
        }

        @Override
        public String c() {
            return this.d;
        }

        public static a a(String $$0) {
            return c.a($$0, a);
        }

        private static /* synthetic */ a[] b() {
            return new a[]{a, b};
        }

        static {
            e = eyj$a.b();
            c = azk.a(a::values);
        }
    }
}

