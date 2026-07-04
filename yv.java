/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Multimap
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.properties.Property
 *  com.mojang.authlib.properties.PropertyMap
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DynamicOps
 *  io.netty.buffer.ByteBuf
 *  io.netty.handler.codec.DecoderException
 *  io.netty.handler.codec.EncoderException
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 */
import com.google.common.collect.Multimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public interface yv {
    public static final int a = 65536;
    public static final yx<ByteBuf, Boolean> b = new yx<ByteBuf, Boolean>(){

        public Boolean a(ByteBuf $$0) {
            return $$0.readBoolean();
        }

        public void a(ByteBuf $$0, Boolean $$1) {
            $$0.writeBoolean($$1.booleanValue());
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (Boolean)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    public static final yx<ByteBuf, Byte> c = new yx<ByteBuf, Byte>(){

        public Byte a(ByteBuf $$0) {
            return $$0.readByte();
        }

        public void a(ByteBuf $$0, Byte $$1) {
            $$0.writeByte((int)$$1.byteValue());
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (Byte)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    public static final yx<ByteBuf, Short> d = new yx<ByteBuf, Short>(){

        public Short a(ByteBuf $$0) {
            return $$0.readShort();
        }

        public void a(ByteBuf $$0, Short $$1) {
            $$0.writeShort((int)$$1.shortValue());
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (Short)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    public static final yx<ByteBuf, Integer> e = new yx<ByteBuf, Integer>(){

        public Integer a(ByteBuf $$0) {
            return $$0.readUnsignedShort();
        }

        public void a(ByteBuf $$0, Integer $$1) {
            $$0.writeShort($$1.intValue());
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (Integer)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    public static final yx<ByteBuf, Integer> f = new yx<ByteBuf, Integer>(){

        public Integer a(ByteBuf $$0) {
            return $$0.readInt();
        }

        public void a(ByteBuf $$0, Integer $$1) {
            $$0.writeInt($$1.intValue());
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (Integer)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    public static final yx<ByteBuf, Integer> g = new yx<ByteBuf, Integer>(){

        public Integer a(ByteBuf $$0) {
            return wq.a($$0);
        }

        public void a(ByteBuf $$0, Integer $$1) {
            wq.a($$0, $$1);
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (Integer)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    public static final yx<ByteBuf, Long> h = new yx<ByteBuf, Long>(){

        public Long a(ByteBuf $$0) {
            return wr.a($$0);
        }

        public void a(ByteBuf $$0, Long $$1) {
            wr.a($$0, $$1);
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (Long)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    public static final yx<ByteBuf, Float> i = new yx<ByteBuf, Float>(){

        public Float a(ByteBuf $$0) {
            return Float.valueOf($$0.readFloat());
        }

        public void a(ByteBuf $$0, Float $$1) {
            $$0.writeFloat($$1.floatValue());
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (Float)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    public static final yx<ByteBuf, Double> j = new yx<ByteBuf, Double>(){

        public Double a(ByteBuf $$0) {
            return $$0.readDouble();
        }

        public void a(ByteBuf $$0, Double $$1) {
            $$0.writeDouble($$1.doubleValue());
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (Double)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    public static final yx<ByteBuf, byte[]> k = new yx<ByteBuf, byte[]>(){

        public byte[] a(ByteBuf $$0) {
            return vw.a($$0);
        }

        public void a(ByteBuf $$0, byte[] $$1) {
            vw.a($$0, $$1);
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (byte[])object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    public static final yx<ByteBuf, String> l = yv.b(Short.MAX_VALUE);
    public static final yx<ByteBuf, uy> m = yv.a(() -> uk.a(0x200000L));
    public static final yx<ByteBuf, uy> n = yv.a(uk::a);
    public static final yx<ByteBuf, ub> o = yv.b(() -> uk.a(0x200000L));
    public static final yx<ByteBuf, ub> p = yv.b(uk::a);
    public static final yx<ByteBuf, Optional<ub>> q = new yx<ByteBuf, Optional<ub>>(){

        public Optional<ub> a(ByteBuf $$0) {
            return Optional.ofNullable(vw.f($$0));
        }

        public void a(ByteBuf $$0, Optional<ub> $$1) {
            vw.a($$0, $$1.orElse(null));
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (Optional)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    public static final yx<ByteBuf, Vector3f> r = new yx<ByteBuf, Vector3f>(){

        public Vector3f a(ByteBuf $$0) {
            return vw.c($$0);
        }

        public void a(ByteBuf $$0, Vector3f $$1) {
            vw.a($$0, $$1);
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (Vector3f)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    public static final yx<ByteBuf, Quaternionf> s = new yx<ByteBuf, Quaternionf>(){

        public Quaternionf a(ByteBuf $$0) {
            return vw.d($$0);
        }

        public void a(ByteBuf $$0, Quaternionf $$1) {
            vw.a($$0, $$1);
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (Quaternionf)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    public static final yx<ByteBuf, PropertyMap> t = new yx<ByteBuf, PropertyMap>(){
        private static final int a = 64;
        private static final int b = Short.MAX_VALUE;
        private static final int c = 1024;
        private static final int d = 16;

        public PropertyMap a(ByteBuf $$02) {
            int $$1 = yv.a($$02, 16);
            PropertyMap $$2 = new PropertyMap();
            for (int $$3 = 0; $$3 < $$1; ++$$3) {
                String $$4 = wp.a($$02, 64);
                String $$5 = wp.a($$02, Short.MAX_VALUE);
                String $$6 = vw.a($$02, (? super B $$0) -> wp.a($$0, 1024));
                Property $$7 = new Property($$4, $$5, $$6);
                $$2.put((Object)$$7.name(), (Object)$$7);
            }
            return $$2;
        }

        public void a(ByteBuf $$02, PropertyMap $$12) {
            yv.a($$02, $$12.size(), 16);
            for (Property $$2 : $$12.values()) {
                wp.a($$02, $$2.name(), 64);
                wp.a($$02, $$2.value(), Short.MAX_VALUE);
                vw.a($$02, $$2.signature(), (? super B $$0, T $$1) -> wp.a($$0, $$1, 1024));
            }
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (PropertyMap)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    public static final yx<ByteBuf, GameProfile> u = new yx<ByteBuf, GameProfile>(){

        public GameProfile a(ByteBuf $$0) {
            UUID $$1 = (UUID)kg.g.decode($$0);
            String $$2 = wp.a($$0, 16);
            GameProfile $$3 = new GameProfile($$1, $$2);
            $$3.getProperties().putAll((Multimap)t.decode($$0));
            return $$3;
        }

        public void a(ByteBuf $$0, GameProfile $$1) {
            kg.g.encode($$0, $$1.getId());
            wp.a($$0, $$1.getName(), 16);
            t.encode($$0, $$1.getProperties());
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (GameProfile)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };

    public static yx<ByteBuf, byte[]> a(final int $$0) {
        return new yx<ByteBuf, byte[]>(){

            public byte[] a(ByteBuf $$02) {
                return vw.a($$02, $$0);
            }

            public void a(ByteBuf $$02, byte[] $$1) {
                if ($$1.length > $$0) {
                    throw new EncoderException("ByteArray with size " + $$1.length + " is bigger than allowed " + $$0);
                }
                vw.a($$02, $$1);
            }

            @Override
            public /* synthetic */ void encode(Object object, Object object2) {
                this.a((ByteBuf)object, (byte[])object2);
            }

            @Override
            public /* synthetic */ Object decode(Object object) {
                return this.a((ByteBuf)object);
            }
        };
    }

    public static yx<ByteBuf, String> b(final int $$0) {
        return new yx<ByteBuf, String>(){

            public String a(ByteBuf $$02) {
                return wp.a($$02, $$0);
            }

            public void a(ByteBuf $$02, String $$1) {
                wp.a($$02, $$1, $$0);
            }

            @Override
            public /* synthetic */ void encode(Object object, Object object2) {
                this.a((ByteBuf)object, (String)object2);
            }

            @Override
            public /* synthetic */ Object decode(Object object) {
                return this.a((ByteBuf)object);
            }
        };
    }

    public static yx<ByteBuf, uy> a(final Supplier<uk> $$0) {
        return new yx<ByteBuf, uy>(){

            public uy a(ByteBuf $$02) {
                uy $$1 = vw.a($$02, (uk)$$0.get());
                if ($$1 == null) {
                    throw new DecoderException("Expected non-null compound tag");
                }
                return $$1;
            }

            public void a(ByteBuf $$02, uy $$1) {
                if ($$1 == ud.b) {
                    throw new EncoderException("Expected non-null compound tag");
                }
                vw.a($$02, $$1);
            }

            @Override
            public /* synthetic */ void encode(Object object, Object object2) {
                this.a((ByteBuf)object, (uy)object2);
            }

            @Override
            public /* synthetic */ Object decode(Object object) {
                return this.a((ByteBuf)object);
            }
        };
    }

    public static yx<ByteBuf, ub> b(Supplier<uk> $$02) {
        return yv.a($$02).a($$0 -> {
            if ($$0 instanceof ub) {
                ub $$1 = (ub)$$0;
                return $$1;
            }
            throw new DecoderException("Not a compound tag: " + String.valueOf($$0));
        }, $$0 -> $$0);
    }

    public static <T> yx<ByteBuf, T> a(Codec<T> $$0) {
        return yv.a($$0, uk::a);
    }

    public static <T> yx<ByteBuf, T> b(Codec<T> $$0) {
        return yv.a($$0, () -> uk.a(0x200000L));
    }

    public static <T> yx<ByteBuf, T> a(Codec<T> $$0, Supplier<uk> $$1) {
        return yv.a($$1).a($$12 -> $$0.parse((DynamicOps)up.a, $$12).getOrThrow($$1 -> new DecoderException("Failed to decode: " + $$1 + " " + String.valueOf($$12))), $$12 -> (uy)$$0.encodeStart((DynamicOps)up.a, $$12).getOrThrow($$1 -> new EncoderException("Failed to encode: " + $$1 + " " + String.valueOf($$12))));
    }

    public static <T> yx<wk, T> c(Codec<T> $$0) {
        return yv.b($$0, uk::a);
    }

    public static <T> yx<wk, T> d(Codec<T> $$0) {
        return yv.b($$0, () -> uk.a(0x200000L));
    }

    public static <T> yx<wk, T> b(final Codec<T> $$0, Supplier<uk> $$1) {
        final yx<ByteBuf, uy> $$2 = yv.a($$1);
        return new yx<wk, T>(){

            public T a(wk $$02) {
                uy $$12 = (uy)$$2.decode($$02);
                akp<uy> $$22 = $$02.G().a(up.a);
                return $$0.parse($$22, (Object)$$12).getOrThrow($$1 -> new DecoderException("Failed to decode: " + $$1 + " " + String.valueOf($$12)));
            }

            public void a(wk $$02, T $$12) {
                akp<uy> $$22 = $$02.G().a(up.a);
                uy $$3 = (uy)$$0.encodeStart($$22, $$12).getOrThrow($$1 -> new EncoderException("Failed to encode: " + $$1 + " " + String.valueOf($$12)));
                $$2.encode($$02, $$3);
            }

            @Override
            public /* synthetic */ void encode(Object object, Object object2) {
                this.a((wk)((Object)object), object2);
            }

            @Override
            public /* synthetic */ Object decode(Object object) {
                return this.a((wk)((Object)object));
            }
        };
    }

    public static <B extends ByteBuf, V> yx<B, Optional<V>> a(final yx<B, V> $$0) {
        return new yx<B, Optional<V>>(){

            public Optional<V> a(B $$02) {
                if ($$02.readBoolean()) {
                    return Optional.of($$0.decode($$02));
                }
                return Optional.empty();
            }

            public void a(B $$02, Optional<V> $$1) {
                if ($$1.isPresent()) {
                    $$02.writeBoolean(true);
                    $$0.encode($$02, $$1.get());
                } else {
                    $$02.writeBoolean(false);
                }
            }

            @Override
            public /* synthetic */ void encode(Object object, Object object2) {
                this.a((ByteBuf)object, (Optional)object2);
            }

            @Override
            public /* synthetic */ Object decode(Object object) {
                return this.a((ByteBuf)object);
            }
        };
    }

    public static int a(ByteBuf $$0, int $$1) {
        int $$2 = wq.a($$0);
        if ($$2 > $$1) {
            throw new DecoderException($$2 + " elements exceeded max size of: " + $$1);
        }
        return $$2;
    }

    public static void a(ByteBuf $$0, int $$1, int $$2) {
        if ($$1 > $$2) {
            throw new EncoderException($$1 + " elements exceeded max size of: " + $$2);
        }
        wq.a($$0, $$1);
    }

    public static <B extends ByteBuf, V, C extends Collection<V>> yx<B, C> a(IntFunction<C> $$0, yx<? super B, V> $$1) {
        return yv.a($$0, $$1, Integer.MAX_VALUE);
    }

    public static <B extends ByteBuf, V, C extends Collection<V>> yx<B, C> a(final IntFunction<C> $$0, final yx<? super B, V> $$1, final int $$2) {
        return new yx<B, C>(){

            public C a(B $$02) {
                int $$12 = yv.a($$02, $$2);
                Collection $$22 = (Collection)$$0.apply(Math.min($$12, 65536));
                for (int $$3 = 0; $$3 < $$12; ++$$3) {
                    $$22.add($$1.decode($$02));
                }
                return $$22;
            }

            public void a(B $$02, C $$12) {
                yv.a($$02, $$12.size(), $$2);
                for (Object $$22 : $$12) {
                    $$1.encode($$02, $$22);
                }
            }

            @Override
            public /* synthetic */ void encode(Object object, Object object2) {
                this.a((ByteBuf)object, (Collection)object2);
            }

            @Override
            public /* synthetic */ Object decode(Object object) {
                return this.a((ByteBuf)object);
            }
        };
    }

    public static <B extends ByteBuf, V, C extends Collection<V>> yx.a<B, V, C> a(IntFunction<C> $$0) {
        return $$1 -> yv.a($$0, $$1);
    }

    public static <B extends ByteBuf, V> yx.a<B, V, List<V>> a() {
        return $$0 -> yv.a(ArrayList::new, $$0);
    }

    public static <B extends ByteBuf, V> yx.a<B, V, List<V>> c(int $$0) {
        return $$1 -> yv.a(ArrayList::new, $$1, $$0);
    }

    public static <B extends ByteBuf, K, V, M extends Map<K, V>> yx<B, M> a(IntFunction<? extends M> $$0, yx<? super B, K> $$1, yx<? super B, V> $$2) {
        return yv.a($$0, $$1, $$2, Integer.MAX_VALUE);
    }

    public static <B extends ByteBuf, K, V, M extends Map<K, V>> yx<B, M> a(final IntFunction<? extends M> $$0, final yx<? super B, K> $$1, final yx<? super B, V> $$2, final int $$3) {
        return new yx<B, M>(){

            public void a(B $$02, M $$12) {
                yv.a($$02, $$12.size(), $$3);
                $$12.forEach(($$3, $$4) -> {
                    $$1.encode($$02, $$3);
                    $$2.encode($$02, $$4);
                });
            }

            public M a(B $$02) {
                int $$12 = yv.a($$02, $$3);
                Map $$22 = (Map)$$0.apply(Math.min($$12, 65536));
                for (int $$32 = 0; $$32 < $$12; ++$$32) {
                    Object $$4 = $$1.decode($$02);
                    Object $$5 = $$2.decode($$02);
                    $$22.put($$4, $$5);
                }
                return $$22;
            }

            @Override
            public /* synthetic */ void encode(Object object, Object object2) {
                this.a((ByteBuf)object, (Map)object2);
            }

            @Override
            public /* synthetic */ Object decode(Object object) {
                return this.a((ByteBuf)object);
            }
        };
    }

    public static <B extends ByteBuf, L, R> yx<B, Either<L, R>> a(final yx<? super B, L> $$0, final yx<? super B, R> $$1) {
        return new yx<B, Either<L, R>>(){

            @Override
            public Either<L, R> a(B $$02) {
                if ($$02.readBoolean()) {
                    return Either.left($$0.decode($$02));
                }
                return Either.right($$1.decode($$02));
            }

            public void a(B $$02, Either<L, R> $$12) {
                $$12.ifLeft($$2 -> {
                    $$02.writeBoolean(true);
                    $$0.encode($$02, $$2);
                }).ifRight($$2 -> {
                    $$02.writeBoolean(false);
                    $$1.encode($$02, $$2);
                });
            }

            @Override
            public /* synthetic */ void encode(Object object, Object object2) {
                this.a((ByteBuf)object, (Either)object2);
            }

            @Override
            public /* synthetic */ Object decode(Object object) {
                return this.a((ByteBuf)object);
            }
        };
    }

    public static <T> yx<ByteBuf, T> a(final IntFunction<T> $$0, final ToIntFunction<T> $$1) {
        return new yx<ByteBuf, T>(){

            public T a(ByteBuf $$02) {
                int $$12 = wq.a($$02);
                return $$0.apply($$12);
            }

            public void a(ByteBuf $$02, T $$12) {
                int $$2 = $$1.applyAsInt($$12);
                wq.a($$02, $$2);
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

    public static <T> yx<ByteBuf, T> a(jr<T> $$0) {
        return yv.a($$0::b, $$0::c);
    }

    private static <T, R> yx<wk, R> a(final akq<? extends jz<T>> $$0, final Function<jz<T>, jr<R>> $$1) {
        return new yx<wk, R>(){

            private jr<R> b(wk $$02) {
                return (jr)$$1.apply($$02.G().d($$0));
            }

            public R a(wk $$02) {
                int $$12 = wq.a($$02);
                return this.b($$02).b($$12);
            }

            public void a(wk $$02, R $$12) {
                int $$2 = this.b($$02).c($$12);
                wq.a($$02, $$2);
            }

            @Override
            public /* synthetic */ void encode(Object object, Object object2) {
                this.a((wk)((Object)object), object2);
            }

            @Override
            public /* synthetic */ Object decode(Object object) {
                return this.a((wk)((Object)object));
            }
        };
    }

    public static <T> yx<wk, T> a(akq<? extends jz<T>> $$02) {
        return yv.a($$02, (jz<T> $$0) -> $$0);
    }

    public static <T> yx<wk, jm<T>> b(akq<? extends jz<T>> $$0) {
        return yv.a($$0, jz::u);
    }

    public static <T> yx<wk, jm<T>> a(final akq<? extends jz<T>> $$0, final yx<? super wk, T> $$1) {
        return new yx<wk, jm<T>>(){
            private static final int c = 0;

            private jr<jm<T>> b(wk $$02) {
                return $$02.G().d($$0).u();
            }

            public jm<T> a(wk $$02) {
                int $$12 = wq.a($$02);
                if ($$12 == 0) {
                    return jm.a($$1.decode($$02));
                }
                return this.b($$02).b($$12 - 1);
            }

            public void a(wk $$02, jm<T> $$12) {
                switch ($$12.f()) {
                    case a: {
                        int $$2 = this.b($$02).c($$12);
                        wq.a($$02, $$2 + 1);
                        break;
                    }
                    case b: {
                        wq.a($$02, 0);
                        $$1.encode($$02, $$12.a());
                    }
                }
            }

            @Override
            public /* synthetic */ void encode(Object object, Object object2) {
                this.a((wk)((Object)object), (jm)object2);
            }

            @Override
            public /* synthetic */ Object decode(Object object) {
                return this.a((wk)((Object)object));
            }
        };
    }

    public static <T> yx<wk, jq<T>> c(final akq<? extends jz<T>> $$0) {
        return new yx<wk, jq<T>>(){
            private static final int b = -1;
            private final yx<wk, jm<T>> c;
            {
                this.c = yv.b($$0);
            }

            public jq<T> a(wk $$02) {
                int $$1 = wq.a($$02) - 1;
                if ($$1 == -1) {
                    jz $$2 = $$02.G().d($$0);
                    return $$2.b(awu.a($$0, (akr)akr.b.decode($$02))).orElseThrow();
                }
                ArrayList<jm> $$3 = new ArrayList<jm>(Math.min($$1, 65536));
                for (int $$4 = 0; $$4 < $$1; ++$$4) {
                    $$3.add((jm)this.c.decode($$02));
                }
                return jq.a($$3);
            }

            public void a(wk $$02, jq<T> $$1) {
                Optional $$2 = $$1.d();
                if ($$2.isPresent()) {
                    wq.a($$02, 0);
                    akr.b.encode($$02, $$2.get().b());
                } else {
                    wq.a($$02, $$1.b() + 1);
                    for (jm jm2 : $$1) {
                        this.c.encode($$02, jm2);
                    }
                }
            }

            @Override
            public /* synthetic */ void encode(Object object, Object object2) {
                this.a((wk)((Object)object), (jq)object2);
            }

            @Override
            public /* synthetic */ Object decode(Object object) {
                return this.a((wk)((Object)object));
            }
        };
    }
}

