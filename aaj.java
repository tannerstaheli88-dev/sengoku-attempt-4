/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public interface aaj {
    public b<? extends aaj> a();

    public static <B extends ByteBuf, T extends aaj> yx<B, T> a(za<B, T> $$0, yy<B, T> $$1) {
        return yx.a($$0, $$1);
    }

    public static <T extends aaj> b<T> a(String $$0) {
        return new b(akr.b($$0));
    }

    public static <B extends vw> yx<B, aaj> a(final a<B> $$02, List<c<? super B, ?>> $$1) {
        final Map<akr, yx> $$2 = $$1.stream().collect(Collectors.toUnmodifiableMap($$0 -> $$0.a().a(), c::b));
        return new yx<B, aaj>(){

            @Override
            private yx<? super B, ? extends aaj> a(akr $$0) {
                yx $$1 = (yx)$$2.get($$0);
                if ($$1 != null) {
                    return $$1;
                }
                return $$02.create($$0);
            }

            private <T extends aaj> void a(B $$0, b<T> $$1, aaj $$22) {
                ((vw)((Object)$$0)).a($$1.a());
                yx $$3 = this.a($$1.a);
                $$3.encode($$0, $$22);
            }

            public void a(B $$0, aaj $$1) {
                this.a($$0, $$1.a(), $$1);
            }

            public aaj a(B $$0) {
                akr $$1 = ((vw)((Object)$$0)).q();
                return (aaj)this.a($$1).decode($$0);
            }

            @Override
            public /* synthetic */ void encode(Object object, Object object2) {
                this.a((Object)((Object)((vw)((Object)object))), (aaj)object2);
            }

            @Override
            public /* synthetic */ Object decode(Object object) {
                return this.a((Object)((Object)((vw)((Object)object))));
            }
        };
    }

    public static final class b<T extends aaj>
    extends Record {
        final akr a;

        public b(akr $$0) {
            this.a = $$0;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "id", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "id", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "id", "a"}, this, $$0);
        }

        public akr a() {
            return this.a;
        }
    }

    public static interface a<B extends vw> {
        public yx<B, ? extends aaj> create(akr var1);
    }

    public record c<B extends vw, T extends aaj>(b<T> a, yx<B, T> b) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "type;codec", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "type;codec", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "type;codec", "a", "b"}, this, $$0);
        }
    }
}

