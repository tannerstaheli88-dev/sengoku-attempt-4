/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.stream.Stream;

public class eqw {
    private static final String a = "command_storage_";
    private final Map<String, a> b = Maps.newHashMap();
    private final eqz c;

    public eqw(eqz $$0) {
        this.c = $$0;
    }

    private a a(String $$0) {
        a $$1 = new a();
        this.b.put($$0, $$1);
        return $$1;
    }

    private eql.a<a> b(String $$0) {
        return new eql.a<a>(() -> this.a($$0), ($$1, $$2) -> this.a($$0).a((ub)$$1), azw.h);
    }

    public ub a(akr $$0) {
        String $$1 = $$0.b();
        a $$2 = this.c.b(this.b($$1), eqw.c($$1));
        return $$2 != null ? $$2.a($$0.a()) : new ub();
    }

    public void a(akr $$0, ub $$1) {
        String $$2 = $$0.b();
        this.c.a(this.b($$2), eqw.c($$2)).a($$0.a(), $$1);
    }

    public Stream<akr> a() {
        return this.b.entrySet().stream().flatMap($$0 -> ((a)$$0.getValue()).b((String)$$0.getKey()));
    }

    private static String c(String $$0) {
        return a + $$0;
    }

    static class a
    extends eql {
        private static final String a = "contents";
        private final Map<String, ub> b = Maps.newHashMap();

        a() {
        }

        a a(ub $$0) {
            ub $$1 = $$0.p(a);
            for (String $$2 : $$1.e()) {
                this.b.put($$2, $$1.p($$2));
            }
            return this;
        }

        @Override
        public ub a(ub $$0, jo.a $$12) {
            ub $$22 = new ub();
            this.b.forEach(($$1, $$2) -> $$22.a((String)$$1, $$2.i()));
            $$0.a(a, $$22);
            return $$0;
        }

        public ub a(String $$0) {
            ub $$1 = this.b.get($$0);
            return $$1 != null ? $$1 : new ub();
        }

        public void a(String $$0, ub $$1) {
            if ($$1.g()) {
                this.b.remove($$0);
            } else {
                this.b.put($$0, $$1);
            }
            this.c();
        }

        public Stream<akr> b(String $$0) {
            return this.b.keySet().stream().map($$1 -> akr.a($$0, $$1));
        }
    }
}

