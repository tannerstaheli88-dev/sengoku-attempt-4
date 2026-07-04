/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.IntConsumer
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.mutable.MutableLong
 *  org.joml.Vector3f
 *  org.lwjgl.system.MemoryUtil
 */
import it.unimi.dsi.fastutil.ints.IntConsumer;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import javax.annotation.Nullable;
import org.apache.commons.lang3.mutable.MutableLong;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryUtil;

public class fbh
implements AutoCloseable {
    private final fbf.a a;
    @Nullable
    private fbf.a b;
    private final a c;

    public fbh(fbf.a $$0, a $$1) {
        this.a = $$0;
        this.c = $$1;
    }

    private static Vector3f[] a(ByteBuffer $$0, int $$1, fbn $$2) {
        int $$3 = $$2.a(fbo.b);
        if ($$3 == -1) {
            throw new IllegalArgumentException("Cannot identify quad centers with no position element");
        }
        FloatBuffer $$4 = $$0.asFloatBuffer();
        int $$5 = $$2.b() / 4;
        int $$6 = $$5 * 4;
        int $$7 = $$1 / 4;
        Vector3f[] $$8 = new Vector3f[$$7];
        for (int $$9 = 0; $$9 < $$7; ++$$9) {
            int $$10 = $$9 * $$6 + $$3;
            int $$11 = $$10 + $$5 * 2;
            float $$12 = $$4.get($$10 + 0);
            float $$13 = $$4.get($$10 + 1);
            float $$14 = $$4.get($$10 + 2);
            float $$15 = $$4.get($$11 + 0);
            float $$16 = $$4.get($$11 + 1);
            float $$17 = $$4.get($$11 + 2);
            $$8[$$9] = new Vector3f(($$12 + $$15) / 2.0f, ($$13 + $$16) / 2.0f, ($$14 + $$17) / 2.0f);
        }
        return $$8;
    }

    public ByteBuffer a() {
        return this.a.a();
    }

    @Nullable
    public ByteBuffer b() {
        return this.b != null ? this.b.a() : null;
    }

    public a c() {
        return this.c;
    }

    @Nullable
    public b a(fbf $$0, fbq $$1) {
        if (this.c.d() != fbn.c.h) {
            return null;
        }
        Vector3f[] $$2 = fbh.a(this.a.a(), this.c.b(), this.c.a());
        b $$3 = new b($$2, this.c.e());
        this.b = $$3.a($$0, $$1);
        return $$3;
    }

    @Override
    public void close() {
        this.a.close();
        if (this.b != null) {
            this.b.close();
        }
    }

    public record a(fbn a, int b, int c, fbn.c d, fbn.b e) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "format;vertexCount;indexCount;mode;indexType", "a", "b", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "format;vertexCount;indexCount;mode;indexType", "a", "b", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "format;vertexCount;indexCount;mode;indexType", "a", "b", "c", "d", "e"}, this, $$0);
        }
    }

    public record b(Vector3f[] a, fbn.b b) {
        @Nullable
        public fbf.a a(fbf $$0, fbq $$1) {
            int[] $$2 = $$1.sort(this.a);
            long $$3 = $$0.a($$2.length * 6 * this.b.d);
            IntConsumer $$4 = this.a($$3, this.b);
            for (int $$5 : $$2) {
                $$4.accept($$5 * 4 + 0);
                $$4.accept($$5 * 4 + 1);
                $$4.accept($$5 * 4 + 2);
                $$4.accept($$5 * 4 + 2);
                $$4.accept($$5 * 4 + 3);
                $$4.accept($$5 * 4 + 0);
            }
            return $$0.a();
        }

        private IntConsumer a(long $$0, fbn.b $$12) {
            MutableLong $$2 = new MutableLong($$0);
            return switch ($$12) {
                default -> throw new MatchException(null, null);
                case fbn.b.a -> $$1 -> MemoryUtil.memPutShort((long)$$2.getAndAdd(2L), (short)((short)$$1));
                case fbn.b.b -> $$1 -> MemoryUtil.memPutInt((long)$$2.getAndAdd(4L), (int)$$1);
            };
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "centroids;indexType", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "centroids;indexType", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "centroids;indexType", "a", "b"}, this, $$0);
        }
    }
}

