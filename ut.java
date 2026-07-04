/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class ut
extends ur {
    private static final int b = 10;
    public static final va<ut> a = new va.a<ut>(){

        public ut a(DataInput $$0, uk $$1) throws IOException {
            return ut.a(1.d($$0, $$1));
        }

        @Override
        public uv.b a(DataInput $$0, uv $$1, uk $$2) throws IOException {
            return $$1.a(1.d($$0, $$2));
        }

        private static short d(DataInput $$0, uk $$1) throws IOException {
            $$1.b(10L);
            return $$0.readShort();
        }

        @Override
        public int c() {
            return 2;
        }

        @Override
        public String a() {
            return "SHORT";
        }

        @Override
        public String b() {
            return "TAG_Short";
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
    private final short c;

    ut(short $$0) {
        this.c = $$0;
    }

    public static ut a(short $$0) {
        if ($$0 >= -128 && $$0 <= 1024) {
            return ut$a.a[$$0 - -128];
        }
        return new ut($$0);
    }

    @Override
    public void a(DataOutput $$0) throws IOException {
        $$0.writeShort(this.c);
    }

    @Override
    public int a() {
        return 10;
    }

    @Override
    public byte b() {
        return 2;
    }

    public va<ut> c() {
        return a;
    }

    public ut e() {
        return this;
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        return $$0 instanceof ut && this.c == ((ut)$$0).c;
    }

    public int hashCode() {
        return this.c;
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
        return this.c;
    }

    @Override
    public short h() {
        return this.c;
    }

    @Override
    public byte i() {
        return (byte)(this.c & 0xFF);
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
        static final ut[] a = new ut[1153];

        private a() {
        }

        static {
            for (int $$0 = 0; $$0 < a.length; ++$$0) {
                ut$a.a[$$0] = new ut((short)(-128 + $$0));
            }
        }
    }
}

