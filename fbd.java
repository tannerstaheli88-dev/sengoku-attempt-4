/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  org.lwjgl.system.MemoryUtil
 */
import java.nio.ByteOrder;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public class fbd
implements fbm {
    private static final long a = -1L;
    private static final long b = -1L;
    private static final boolean c = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
    private final fbf d;
    private long e = -1L;
    private int f;
    private final fbn g;
    private final fbn.c h;
    private final boolean i;
    private final boolean j;
    private final int k;
    private final int l;
    private final int[] m;
    private int n;
    private boolean o = true;

    public fbd(fbf $$0, fbn.c $$1, fbn $$2) {
        if (!$$2.b(fbo.b)) {
            throw new IllegalArgumentException("Cannot build mesh with no position element");
        }
        this.d = $$0;
        this.h = $$1;
        this.g = $$2;
        this.k = $$2.b();
        this.l = $$2.f() & ~fbo.b.a();
        this.m = $$2.e();
        boolean $$3 = $$2 == fbg.c;
        boolean $$4 = $$2 == fbg.b;
        this.i = $$3 || $$4;
        this.j = $$3;
    }

    @Nullable
    public fbh a() {
        this.c();
        this.f();
        fbh $$0 = this.d();
        this.o = false;
        this.e = -1L;
        return $$0;
    }

    public fbh b() {
        fbh $$0 = this.a();
        if ($$0 == null) {
            throw new IllegalStateException("BufferBuilder was empty");
        }
        return $$0;
    }

    private void c() {
        if (!this.o) {
            throw new IllegalStateException("Not building!");
        }
    }

    @Nullable
    private fbh d() {
        if (this.f == 0) {
            return null;
        }
        fbf.a $$0 = this.d.a();
        if ($$0 == null) {
            return null;
        }
        int $$1 = this.h.a(this.f);
        fbn.b $$2 = fbn.b.a(this.f);
        return new fbh($$0, new fbh.a(this.g, this.f, $$1, this.h, $$2));
    }

    private long e() {
        long $$0;
        this.c();
        this.f();
        ++this.f;
        this.e = $$0 = this.d.a(this.k);
        return $$0;
    }

    private long a(fbo $$0) {
        int $$1 = this.n;
        int $$2 = $$1 & ~$$0.a();
        if ($$2 == $$1) {
            return -1L;
        }
        this.n = $$2;
        long $$3 = this.e;
        if ($$3 == -1L) {
            throw new IllegalArgumentException("Not currently building vertex");
        }
        return $$3 + (long)this.m[$$0.c()];
    }

    private void f() {
        if (this.f == 0) {
            return;
        }
        if (this.n != 0) {
            String $$0 = fbo.b(this.n).map(this.g::c).collect(Collectors.joining(", "));
            throw new IllegalStateException("Missing elements in vertex: " + $$0);
        }
        if (this.h == fbn.c.a || this.h == fbn.c.b) {
            long $$1 = this.d.a(this.k);
            MemoryUtil.memCopy((long)($$1 - (long)this.k), (long)$$1, (long)this.k);
            ++this.f;
        }
    }

    private static void a(long $$0, int $$1) {
        int $$2 = axy.a.g($$1);
        MemoryUtil.memPutInt((long)$$0, (int)(c ? $$2 : Integer.reverseBytes($$2)));
    }

    private static void b(long $$0, int $$1) {
        if (c) {
            MemoryUtil.memPutInt((long)$$0, (int)$$1);
        } else {
            MemoryUtil.memPutShort((long)$$0, (short)((short)($$1 & 0xFFFF)));
            MemoryUtil.memPutShort((long)($$0 + 2L), (short)((short)($$1 >> 16 & 0xFFFF)));
        }
    }

    @Override
    public fbm a(float $$0, float $$1, float $$2) {
        long $$3 = this.e() + (long)this.m[fbo.b.c()];
        this.n = this.l;
        MemoryUtil.memPutFloat((long)$$3, (float)$$0);
        MemoryUtil.memPutFloat((long)($$3 + 4L), (float)$$1);
        MemoryUtil.memPutFloat((long)($$3 + 8L), (float)$$2);
        return this;
    }

    @Override
    public fbm a(int $$0, int $$1, int $$2, int $$3) {
        long $$4 = this.a(fbo.c);
        if ($$4 != -1L) {
            MemoryUtil.memPutByte((long)$$4, (byte)((byte)$$0));
            MemoryUtil.memPutByte((long)($$4 + 1L), (byte)((byte)$$1));
            MemoryUtil.memPutByte((long)($$4 + 2L), (byte)((byte)$$2));
            MemoryUtil.memPutByte((long)($$4 + 3L), (byte)((byte)$$3));
        }
        return this;
    }

    @Override
    public fbm a(int $$0) {
        long $$1 = this.a(fbo.c);
        if ($$1 != -1L) {
            fbd.a($$1, $$0);
        }
        return this;
    }

    @Override
    public fbm a(float $$0, float $$1) {
        long $$2 = this.a(fbo.d);
        if ($$2 != -1L) {
            MemoryUtil.memPutFloat((long)$$2, (float)$$0);
            MemoryUtil.memPutFloat((long)($$2 + 4L), (float)$$1);
        }
        return this;
    }

    @Override
    public fbm a(int $$0, int $$1) {
        return this.a((short)$$0, (short)$$1, fbo.f);
    }

    @Override
    public fbm b(int $$0) {
        long $$1 = this.a(fbo.f);
        if ($$1 != -1L) {
            fbd.b($$1, $$0);
        }
        return this;
    }

    @Override
    public fbm b(int $$0, int $$1) {
        return this.a((short)$$0, (short)$$1, fbo.g);
    }

    @Override
    public fbm c(int $$0) {
        long $$1 = this.a(fbo.g);
        if ($$1 != -1L) {
            fbd.b($$1, $$0);
        }
        return this;
    }

    private fbm a(short $$0, short $$1, fbo $$2) {
        long $$3 = this.a($$2);
        if ($$3 != -1L) {
            MemoryUtil.memPutShort((long)$$3, (short)$$0);
            MemoryUtil.memPutShort((long)($$3 + 2L), (short)$$1);
        }
        return this;
    }

    @Override
    public fbm b(float $$0, float $$1, float $$2) {
        long $$3 = this.a(fbo.h);
        if ($$3 != -1L) {
            MemoryUtil.memPutByte((long)$$3, (byte)fbd.a($$0));
            MemoryUtil.memPutByte((long)($$3 + 1L), (byte)fbd.a($$1));
            MemoryUtil.memPutByte((long)($$3 + 2L), (byte)fbd.a($$2));
        }
        return this;
    }

    private static byte a(float $$0) {
        return (byte)((int)(ayo.a($$0, -1.0f, 1.0f) * 127.0f) & 0xFF);
    }

    @Override
    public void a(float $$0, float $$1, float $$2, int $$3, float $$4, float $$5, int $$6, int $$7, float $$8, float $$9, float $$10) {
        if (this.i) {
            long $$13;
            long $$11 = this.e();
            MemoryUtil.memPutFloat((long)($$11 + 0L), (float)$$0);
            MemoryUtil.memPutFloat((long)($$11 + 4L), (float)$$1);
            MemoryUtil.memPutFloat((long)($$11 + 8L), (float)$$2);
            fbd.a($$11 + 12L, $$3);
            MemoryUtil.memPutFloat((long)($$11 + 16L), (float)$$4);
            MemoryUtil.memPutFloat((long)($$11 + 20L), (float)$$5);
            if (this.j) {
                fbd.b($$11 + 24L, $$6);
                long $$12 = $$11 + 28L;
            } else {
                $$13 = $$11 + 24L;
            }
            fbd.b($$13 + 0L, $$7);
            MemoryUtil.memPutByte((long)($$13 + 4L), (byte)fbd.a($$8));
            MemoryUtil.memPutByte((long)($$13 + 5L), (byte)fbd.a($$9));
            MemoryUtil.memPutByte((long)($$13 + 6L), (byte)fbd.a($$10));
            return;
        }
        fbm.super.a($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7, $$8, $$9, $$10);
    }
}

