/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Suppliers
 *  com.mojang.datafixers.util.Function3
 *  com.mojang.datafixers.util.Function4
 *  com.mojang.datafixers.util.Function5
 *  com.mojang.datafixers.util.Function6
 *  io.netty.buffer.ByteBuf
 */
import com.google.common.base.Suppliers;
import com.mojang.datafixers.util.Function3;
import com.mojang.datafixers.util.Function4;
import com.mojang.datafixers.util.Function5;
import com.mojang.datafixers.util.Function6;
import io.netty.buffer.ByteBuf;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public interface yx<B, V>
extends yy<B, V>,
yz<B, V> {
    public static <B, V> yx<B, V> a(final yz<B, V> $$0, final yy<B, V> $$1) {
        return new yx<B, V>(){

            @Override
            public V decode(B $$02) {
                return $$1.decode($$02);
            }

            @Override
            public void encode(B $$02, V $$12) {
                $$0.encode($$02, $$12);
            }
        };
    }

    public static <B, V> yx<B, V> a(final za<B, V> $$0, final yy<B, V> $$1) {
        return new yx<B, V>(){

            @Override
            public V decode(B $$02) {
                return $$1.decode($$02);
            }

            @Override
            public void encode(B $$02, V $$12) {
                $$0.encode($$12, $$02);
            }
        };
    }

    public static <B, V> yx<B, V> a(final V $$0) {
        return new yx<B, V>(){

            @Override
            public V decode(B $$02) {
                return $$0;
            }

            @Override
            public void encode(B $$02, V $$1) {
                if (!$$1.equals($$0)) {
                    throw new IllegalStateException("Can't encode '" + String.valueOf($$1) + "', expected '" + String.valueOf($$0) + "'");
                }
            }
        };
    }

    default public <O> yx<B, O> a(a<B, V, O> $$0) {
        return $$0.apply(this);
    }

    default public <O> yx<B, O> a(final Function<? super V, ? extends O> $$0, final Function<? super O, ? extends V> $$1) {
        return new yx<B, O>(){

            @Override
            public O decode(B $$02) {
                return $$0.apply(yx.this.decode($$02));
            }

            @Override
            public void encode(B $$02, O $$12) {
                yx.this.encode($$02, $$1.apply($$12));
            }
        };
    }

    default public <O extends ByteBuf> yx<O, V> b(final Function<O, ? extends B> $$0) {
        return new yx<O, V>(){

            public V a(O $$02) {
                Object $$1 = $$0.apply($$02);
                return yx.this.decode($$1);
            }

            public void a(O $$02, V $$1) {
                Object $$2 = $$0.apply($$02);
                yx.this.encode($$2, $$1);
            }

            @Override
            public /* synthetic */ void encode(Object object, Object object2) {
                this.a((ByteBuf)object, object2);
            }

            @Override
            public /* synthetic */ Object decode(Object object) {
                return this.a((ByteBuf)object);
            }
        };
    }

    default public <U> yx<B, U> b(final Function<? super U, ? extends V> $$0, final Function<? super V, ? extends yx<? super B, ? extends U>> $$1) {
        return new yx<B, U>(){

            @Override
            public U decode(B $$02) {
                Object $$12 = yx.this.decode($$02);
                yx $$2 = (yx)$$1.apply($$12);
                return $$2.decode($$02);
            }

            @Override
            public void encode(B $$02, U $$12) {
                Object $$2 = $$0.apply($$12);
                yx $$3 = (yx)$$1.apply($$2);
                yx.this.encode($$02, $$2);
                $$3.encode($$02, $$12);
            }
        };
    }

    public static <B, C, T1> yx<B, C> a(final yx<? super B, T1> $$0, final Function<C, T1> $$1, final Function<T1, C> $$2) {
        return new yx<B, C>(){

            @Override
            public C decode(B $$02) {
                Object $$12 = $$0.decode($$02);
                return $$2.apply($$12);
            }

            @Override
            public void encode(B $$02, C $$12) {
                $$0.encode($$02, $$1.apply($$12));
            }
        };
    }

    public static <B, C, T1, T2> yx<B, C> a(final yx<? super B, T1> $$0, final Function<C, T1> $$1, final yx<? super B, T2> $$2, final Function<C, T2> $$3, final BiFunction<T1, T2, C> $$4) {
        return new yx<B, C>(){

            @Override
            public C decode(B $$02) {
                Object $$12 = $$0.decode($$02);
                Object $$22 = $$2.decode($$02);
                return $$4.apply($$12, $$22);
            }

            @Override
            public void encode(B $$02, C $$12) {
                $$0.encode($$02, $$1.apply($$12));
                $$2.encode($$02, $$3.apply($$12));
            }
        };
    }

    public static <B, C, T1, T2, T3> yx<B, C> a(final yx<? super B, T1> $$0, final Function<C, T1> $$1, final yx<? super B, T2> $$2, final Function<C, T2> $$3, final yx<? super B, T3> $$4, final Function<C, T3> $$5, final Function3<T1, T2, T3, C> $$6) {
        return new yx<B, C>(){

            @Override
            public C decode(B $$02) {
                Object $$12 = $$0.decode($$02);
                Object $$22 = $$2.decode($$02);
                Object $$32 = $$4.decode($$02);
                return $$6.apply($$12, $$22, $$32);
            }

            @Override
            public void encode(B $$02, C $$12) {
                $$0.encode($$02, $$1.apply($$12));
                $$2.encode($$02, $$3.apply($$12));
                $$4.encode($$02, $$5.apply($$12));
            }
        };
    }

    public static <B, C, T1, T2, T3, T4> yx<B, C> a(final yx<? super B, T1> $$0, final Function<C, T1> $$1, final yx<? super B, T2> $$2, final Function<C, T2> $$3, final yx<? super B, T3> $$4, final Function<C, T3> $$5, final yx<? super B, T4> $$6, final Function<C, T4> $$7, final Function4<T1, T2, T3, T4, C> $$8) {
        return new yx<B, C>(){

            @Override
            public C decode(B $$02) {
                Object $$12 = $$0.decode($$02);
                Object $$22 = $$2.decode($$02);
                Object $$32 = $$4.decode($$02);
                Object $$42 = $$6.decode($$02);
                return $$8.apply($$12, $$22, $$32, $$42);
            }

            @Override
            public void encode(B $$02, C $$12) {
                $$0.encode($$02, $$1.apply($$12));
                $$2.encode($$02, $$3.apply($$12));
                $$4.encode($$02, $$5.apply($$12));
                $$6.encode($$02, $$7.apply($$12));
            }
        };
    }

    public static <B, C, T1, T2, T3, T4, T5> yx<B, C> a(final yx<? super B, T1> $$0, final Function<C, T1> $$1, final yx<? super B, T2> $$2, final Function<C, T2> $$3, final yx<? super B, T3> $$4, final Function<C, T3> $$5, final yx<? super B, T4> $$6, final Function<C, T4> $$7, final yx<? super B, T5> $$8, final Function<C, T5> $$9, final Function5<T1, T2, T3, T4, T5, C> $$10) {
        return new yx<B, C>(){

            @Override
            public C decode(B $$02) {
                Object $$12 = $$0.decode($$02);
                Object $$22 = $$2.decode($$02);
                Object $$32 = $$4.decode($$02);
                Object $$42 = $$6.decode($$02);
                Object $$52 = $$8.decode($$02);
                return $$10.apply($$12, $$22, $$32, $$42, $$52);
            }

            @Override
            public void encode(B $$02, C $$12) {
                $$0.encode($$02, $$1.apply($$12));
                $$2.encode($$02, $$3.apply($$12));
                $$4.encode($$02, $$5.apply($$12));
                $$6.encode($$02, $$7.apply($$12));
                $$8.encode($$02, $$9.apply($$12));
            }
        };
    }

    public static <B, C, T1, T2, T3, T4, T5, T6> yx<B, C> a(final yx<? super B, T1> $$0, final Function<C, T1> $$1, final yx<? super B, T2> $$2, final Function<C, T2> $$3, final yx<? super B, T3> $$4, final Function<C, T3> $$5, final yx<? super B, T4> $$6, final Function<C, T4> $$7, final yx<? super B, T5> $$8, final Function<C, T5> $$9, final yx<? super B, T6> $$10, final Function<C, T6> $$11, final Function6<T1, T2, T3, T4, T5, T6, C> $$12) {
        return new yx<B, C>(){

            @Override
            public C decode(B $$02) {
                Object $$13 = $$0.decode($$02);
                Object $$22 = $$2.decode($$02);
                Object $$32 = $$4.decode($$02);
                Object $$42 = $$6.decode($$02);
                Object $$52 = $$8.decode($$02);
                Object $$62 = $$10.decode($$02);
                return $$12.apply($$13, $$22, $$32, $$42, $$52, $$62);
            }

            @Override
            public void encode(B $$02, C $$13) {
                $$0.encode($$02, $$1.apply($$13));
                $$2.encode($$02, $$3.apply($$13));
                $$4.encode($$02, $$5.apply($$13));
                $$6.encode($$02, $$7.apply($$13));
                $$8.encode($$02, $$9.apply($$13));
                $$10.encode($$02, $$11.apply($$13));
            }
        };
    }

    public static <B, T> yx<B, T> a(final UnaryOperator<yx<B, T>> $$0) {
        return new yx<B, T>(){
            private final Supplier<yx<B, T>> b = Suppliers.memoize(() -> (yx)$$0.apply(this));

            @Override
            public T decode(B $$02) {
                return this.b.get().decode($$02);
            }

            @Override
            public void encode(B $$02, T $$1) {
                this.b.get().encode($$02, $$1);
            }
        };
    }

    default public <S extends B> yx<S, V> a() {
        return this;
    }

    @FunctionalInterface
    public static interface a<B, S, T> {
        public yx<B, T> apply(yx<B, S> var1);
    }
}

