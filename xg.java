/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Ints
 *  com.mojang.serialization.Codec
 */
import com.google.common.primitives.Ints;
import com.mojang.serialization.Codec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.security.SignatureException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Optional;

public final class xg
extends Record {
    private final List<xl> d;
    public static final Codec<xg> a = xl.a.listOf().xmap(xg::new, xg::a);
    public static xg b = new xg(List.of());
    public static final int c = 20;

    public xg(List<xl> $$0) {
        this.d = $$0;
    }

    public void a(aza.a $$0) throws SignatureException {
        $$0.update(Ints.toByteArray((int)this.d.size()));
        for (xl $$1 : this.d) {
            $$0.update($$1.b());
        }
    }

    public a a(xm $$0) {
        return new a(this.d.stream().map($$1 -> $$1.a($$0)).toList());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{xg.class, "entries", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{xg.class, "entries", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{xg.class, "entries", "d"}, this, $$0);
    }

    public List<xl> a() {
        return this.d;
    }

    public static final class a
    extends Record {
        private final List<xl.a> b;
        public static final a a = new a(List.of());

        public a(vw $$0) {
            this((List)((Object)$$0.a(vw.a(ArrayList::new, 20), xl.a::a)));
        }

        public a(List<xl.a> $$0) {
            this.b = $$0;
        }

        public void a(vw $$0) {
            $$0.a(this.b, xl.a::a);
        }

        public Optional<xg> a(xm $$0) {
            ArrayList<xl> $$1 = new ArrayList<xl>(this.b.size());
            for (xl.a $$2 : this.b) {
                Optional<xl> $$3 = $$2.a($$0);
                if ($$3.isEmpty()) {
                    return Optional.empty();
                }
                $$1.add($$3.get());
            }
            return Optional.of(new xg($$1));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "entries", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "entries", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "entries", "b"}, this, $$0);
        }

        public List<xl.a> a() {
            return this.b;
        }
    }

    public record b(int a, BitSet b) {
        public b(vw $$0) {
            this($$0.l(), $$0.e(20));
        }

        public void a(vw $$0) {
            $$0.c(this.a);
            $$0.a(this.b, 20);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "offset;acknowledged", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "offset;acknowledged", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "offset;acknowledged", "a", "b"}, this, $$0);
        }
    }
}

