/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  io.netty.buffer.ByteBuf
 */
import com.google.common.collect.Lists;
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class aga
implements zg<abu> {
    public static final yx<wk, aga> a = yx.a(yv.g, aga::b, aga$a.b.a(yv.a()), aga::e, aga::new);
    private final int b;
    private final List<a> c;

    public aga(int $$0, Collection<bus> $$1) {
        this.b = $$0;
        this.c = Lists.newArrayList();
        for (bus $$2 : $$1) {
            this.c.add(new a($$2.a(), $$2.b(), $$2.c()));
        }
    }

    private aga(int $$0, List<a> $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    public zi<aga> a() {
        return agg.bb;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    public int b() {
        return this.b;
    }

    public List<a> e() {
        return this.c;
    }

    public static final class a
    extends Record {
        private final jm<bur> c;
        private final double d;
        private final Collection<buu> e;
        public static final yx<ByteBuf, buu> a = yx.a(akr.b, buu::b, yv.j, buu::c, buu.a.e, buu::d, buu::new);
        public static final yx<wk, a> b = yx.a(bur.b, a::a, yv.j, a::b, a.a(yv.a(ArrayList::new)), a::c, a::new);

        public a(jm<bur> $$0, double $$1, Collection<buu> $$2) {
            this.c = $$0;
            this.d = $$1;
            this.e = $$2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "attribute;base;modifiers", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "attribute;base;modifiers", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "attribute;base;modifiers", "c", "d", "e"}, this, $$0);
        }

        public jm<bur> a() {
            return this.c;
        }

        public double b() {
            return this.d;
        }

        public Collection<buu> c() {
            return this.e;
        }
    }
}

