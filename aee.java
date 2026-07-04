/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

public class aee
implements zg<abu> {
    public static final yx<vw, aee> a = zg.a(aee::a, aee::new);
    private final a b;
    private final List<akr> c;
    private final List<akr> d;
    private final avt e;

    public aee(a $$0, Collection<akr> $$1, Collection<akr> $$2, avt $$3) {
        this.b = $$0;
        this.c = ImmutableList.copyOf($$1);
        this.d = ImmutableList.copyOf($$2);
        this.e = $$3;
    }

    private aee(vw $$0) {
        this.b = $$0.b(a.class);
        this.e = avt.a($$0);
        this.c = $$0.a(vw::q);
        this.d = this.b == aee$a.a ? $$0.a(vw::q) : ImmutableList.of();
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b);
        this.e.b($$0);
        $$0.a(this.c, vw::a);
        if (this.b == aee$a.a) {
            $$0.a(this.d, vw::a);
        }
    }

    @Override
    public zi<aee> a() {
        return agg.ai;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    public List<akr> b() {
        return this.c;
    }

    public List<akr> e() {
        return this.d;
    }

    public avt f() {
        return this.e;
    }

    public a g() {
        return this.b;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c};
        }

        static {
            d = aee$a.a();
        }
    }
}

