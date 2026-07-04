/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class uj
extends ur {
    private static final int b = 16;
    public static final va<uj> a = new va.a<uj>(){

        public uj a(DataInput $$0, uk $$1) throws IOException {
            return uj.a(1.d($$0, $$1));
        }

        @Override
        public uv.b a(DataInput $$0, uv $$1, uk $$2) throws IOException {
            return $$1.a(1.d($$0, $$2));
        }

        private static long d(DataInput $$0, uk $$1) throws IOException {
            $$1.b(16L);
            return $$0.readLong();
        }

        @Override
        public int c() {
            return 8;
        }

        @Override
        public String a() {
            return "LONG";
        }

        @Override
        public String b() {
            return "TAG_Long";
        }

        @Override
        public boolean d() {
            return true;
        }

        @Override
        public /* synthetic */ uy c(DataInput dataInput, uk uk2) throws IOException {
            return this.a(dataInput, uk2);
        }
    };
    private final long c;

    uj(long $$0) {
        this.c = $$0;
    }

    public static uj a(long $$0) {
        if ($$0 >= -128L && $$0 <= 1024L) {
            return uj$a.a[(int)$$0 - -128];
        }
        return new uj($$0);
    }

    @Override
    public void a(DataOutput $$0) throws IOException {
        $$0.writeLong(this.c);
    }

    @Override
    public int a() {
        return 16;
    }

    @Override
    public byte b() {
        return 4;
    }

    public va<uj> c() {
        return a;
    }

    public uj e() {
        return this;
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        return $$0 instanceof uj && this.c == ((uj)$$0).c;
    }

    public int hashCode() {
        return (int)(this.c ^ this.c >>> 32);
    }

    @Override
    public void a(vc $$0) {
        $$0.a(this);
    }

    @Override
    public long f() {
        return this.c;
    }

    @Override
    public int g() {
        return (int)(this.c & 0xFFFFFFFFFFFFFFFFL);
    }

    @Override
    public short h() {
        return (short)(this.c & 0xFFFFL);
    }

    @Override
    public byte i() {
        return (byte)(this.c & 0xFFL);
    }

    @Override
    public double j() {
        return this.c;
    }

    @Override
    public float k() {
        return this.c;
    }

    @Override
    public Number l() {
        return this.c;
    }

    @Override
    public uv.b a(uv $$0) {
        return $$0.a(this.c);
    }

    @Override
    public /* synthetic */ uy d() {
        return this.e();
    }

    static class a {
        private static final int b = 1024;
        private static final int c = -128;
        static final uj[] a = new uj[1153];

        private a() {
        }

        static {
            for (int $$0 = 0; $$0 < a.length; ++$$0) {
                uj$a.a[$$0] = new uj(-128 + $$0);
            }
        }
    }
}

