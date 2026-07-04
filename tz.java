/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class tz
extends ur {
    private static final int w = 9;
    public static final va<tz> a = new va.a<tz>(){

        public tz a(DataInput $$0, uk $$1) throws IOException {
            return tz.a(1.d($$0, $$1));
        }

        @Override
        public uv.b a(DataInput $$0, uv $$1, uk $$2) throws IOException {
            return $$1.a(1.d($$0, $$2));
        }

        private static byte d(DataInput $$0, uk $$1) throws IOException {
            $$1.b(9L);
            return $$0.readByte();
        }

        @Override
        public int c() {
            return 1;
        }

        @Override
        public String a() {
            return "BYTE";
        }

        @Override
        public String b() {
            return "TAG_Byte";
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
    public static final tz b = tz.a((byte)0);
    public static final tz c = tz.a((byte)1);
    private final byte x;

    tz(byte $$0) {
        this.x = $$0;
    }

    public static tz a(byte $$0) {
        return tz$a.a[128 + $$0];
    }

    public static tz a(boolean $$0) {
        return $$0 ? c : b;
    }

    @Override
    public void a(DataOutput $$0) throws IOException {
        $$0.writeByte(this.x);
    }

    @Override
    public int a() {
        return 9;
    }

    @Override
    public byte b() {
        return 1;
    }

    public va<tz> c() {
        return a;
    }

    public tz e() {
        return this;
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        return $$0 instanceof tz && this.x == ((tz)$$0).x;
    }

    public int hashCode() {
        return this.x;
    }

    @Override
    public void a(vc $$0) {
        $$0.a(this);
    }

    @Override
    public long f() {
        return this.x;
    }

    @Override
    public int g() {
        return this.x;
    }

    @Override
    public short h() {
        return this.x;
    }

    @Override
    public byte i() {
        return this.x;
    }

    @Override
    public double j() {
        return this.x;
    }

    @Override
    public float k() {
        return this.x;
    }

    @Override
    public Number l() {
        return this.x;
    }

    @Override
    public uv.b a(uv $$0) {
        return $$0.a(this.x);
    }

    @Override
    public /* synthetic */ uy d() {
        return this.e();
    }

    static class a {
        static final tz[] a = new tz[256];

        private a() {
        }

        static {
            for (int $$0 = 0; $$0 < a.length; ++$$0) {
                tz$a.a[$$0] = new tz((byte)($$0 - 128));
            }
        }
    }
}

