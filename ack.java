/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 */
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;

public record ack(List<a> b) implements zg<abu>
{
    public static final yx<vw, ack> a = zg.a(ack::a, ack::new);
    private static final int c = 0x200000;

    private ack(vw $$0) {
        this($$0.a(a::new));
    }

    public static ack a(List<dvi> $$0) {
        return new ack($$0.stream().map(a::new).toList());
    }

    @Override
    private void a(vw $$02) {
        $$02.a(this.b, ($$0, $$1) -> $$1.a((vw)((Object)$$0)));
    }

    @Override
    public zi<ack> a() {
        return agg.p;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ack.class, "chunkBiomeData", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ack.class, "chunkBiomeData", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ack.class, "chunkBiomeData", "b"}, this, $$0);
    }

    public record a(dcd a, byte[] b) {
        private final dcd a;
        private final byte[] b;

        public a(dvi $$0) {
            this($$0.f(), new byte[ack$a.a($$0)]);
            ack$a.a(new vw(this.d()), $$0);
        }

        public a(vw $$0) {
            this($$0.f(), $$0.a(0x200000));
        }

        private static int a(dvi $$0) {
            int $$1 = 0;
            for (dvj $$2 : $$0.d()) {
                $$1 += $$2.i().c();
            }
            return $$1;
        }

        public vw a() {
            return new vw(Unpooled.wrappedBuffer((byte[])this.b));
        }

        private ByteBuf d() {
            ByteBuf $$0 = Unpooled.wrappedBuffer((byte[])this.b);
            $$0.writerIndex(0);
            return $$0;
        }

        public static void a(vw $$0, dvi $$1) {
            for (dvj $$2 : $$1.d()) {
                $$2.i().b($$0);
            }
        }

        public void a(vw $$0) {
            $$0.a(this.a);
            $$0.a(this.b);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "pos;buffer", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "pos;buffer", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "pos;buffer", "a", "b"}, this, $$0);
        }

        public dcd b() {
            return this.a;
        }

        public byte[] c() {
            return this.b;
        }
    }
}

