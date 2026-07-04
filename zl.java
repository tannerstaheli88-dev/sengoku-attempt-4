/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  javax.annotation.Nullable
 */
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import javax.annotation.Nullable;

public class zl<T extends wf, B extends ByteBuf> {
    final vu a;
    final zh b;
    private final List<a<T, ?, B>> c = new ArrayList();
    @Nullable
    private zf d;

    public zl(vu $$0, zh $$1) {
        this.a = $$0;
        this.b = $$1;
    }

    public <P extends zg<? super T>> zl<T, B> a(zi<P> $$0, yx<? super B, P> $$1) {
        this.c.add(new a($$0, $$1));
        return this;
    }

    public <P extends ze<? super T>, D extends zd<? super T>> zl<T, B> a(zi<P> $$0, Function<Iterable<zg<? super T>>, P> $$1, D $$2) {
        yx $$3 = yx.a($$2);
        zi<zd<? super T>> $$4 = $$2.a();
        this.c.add(new a($$4, $$3));
        this.d = zf.a($$0, $$1, $$2);
        return this;
    }

    yx<ByteBuf, zg<? super T>> a(Function<ByteBuf, B> $$0, List<a<T, ?, B>> $$1) {
        zk $$2 = new zk(this.b);
        for (a a2 : $$1) {
            a2.a($$2, $$0);
        }
        return $$2.a();
    }

    public wh<T> a(Function<ByteBuf, B> $$0) {
        return new b(this.a, this.b, this.a($$0, this.c), this.d);
    }

    public wh.a<T, B> a() {
        final List<a<T, ?, B>> $$0 = List.copyOf(this.c);
        final zf $$1 = this.d;
        return new wh.a<T, B>(){

            @Override
            public wh<T> a(Function<ByteBuf, B> $$02) {
                return new b(zl.this.a, zl.this.b, zl.this.a($$02, $$0), $$1);
            }

            @Override
            public vu a() {
                return zl.this.a;
            }

            @Override
            public zh b() {
                return zl.this.b;
            }

            @Override
            public void a(wh.a.a $$02) {
                for (int $$12 = 0; $$12 < $$0.size(); ++$$12) {
                    a $$2 = (a)$$0.get($$12);
                    $$02.accept($$2.a, $$12);
                }
            }
        };
    }

    private static <L extends wf, B extends ByteBuf> wh.a<L, B> a(vu $$0, zh $$1, Consumer<zl<L, B>> $$2) {
        zl $$3 = new zl($$0, $$1);
        $$2.accept($$3);
        return $$3.a();
    }

    public static <T extends wl, B extends ByteBuf> wh.a<T, B> a(vu $$0, Consumer<zl<T, B>> $$1) {
        return zl.a($$0, zh.a, $$1);
    }

    public static <T extends vq, B extends ByteBuf> wh.a<T, B> b(vu $$0, Consumer<zl<T, B>> $$1) {
        return zl.a($$0, zh.b, $$1);
    }

    static final class a<T extends wf, P extends zg<? super T>, B extends ByteBuf>
    extends Record {
        final zi<P> a;
        private final yx<? super B, P> b;

        a(zi<P> $$0, yx<? super B, P> $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        public void a(zk<ByteBuf, T> $$0, Function<ByteBuf, B> $$1) {
            yx<ByteBuf, P> $$2 = this.b.b($$1);
            $$0.a(this.a, $$2);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "type;serializer", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "type;serializer", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "type;serializer", "a", "b"}, this, $$0);
        }

        public zi<P> a() {
            return this.a;
        }

        public yx<? super B, P> b() {
            return this.b;
        }
    }

    record b<L extends wf>(vu a, zh b, yx<ByteBuf, zg<? super L>> c, @Nullable zf d) implements wh<L>
    {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "id;flow;codec;bundlerInfo", "a", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "id;flow;codec;bundlerInfo", "a", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "id;flow;codec;bundlerInfo", "a", "b", "c", "d"}, this, $$0);
        }
    }
}

