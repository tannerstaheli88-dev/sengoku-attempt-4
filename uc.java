/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class uc
extends ur {
    private static final int c = 16;
    public static final uc a = new uc(0.0);
    public static final va<uc> b = new va.a<uc>(){

        public uc a(DataInput $$0, uk $$1) throws IOException {
            return uc.a(1.d($$0, $$1));
        }

        @Override
        public uv.b a(DataInput $$0, uv $$1, uk $$2) throws IOException {
            return $$1.a(1.d($$0, $$2));
        }

        private static double d(DataInput $$0, uk $$1) throws IOException {
            $$1.b(16L);
            return $$0.readDouble();
        }

        @Override
        public int c() {
            return 8;
        }

        @Override
        public String a() {
            return "DOUBLE";
        }

        @Override
        public String b() {
            return "TAG_Double";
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
    private final double w;

    private uc(double $$0) {
        this.w = $$0;
    }

    public static uc a(double $$0) {
        if ($$0 == 0.0) {
            return a;
        }
        return new uc($$0);
    }

    @Override
    public void a(DataOutput $$0) throws IOException {
        $$0.writeDouble(this.w);
    }

    @Override
    public int a() {
        return 16;
    }

    @Override
    public byte b() {
        return 6;
    }

    public va<uc> c() {
        return b;
    }

    public uc e() {
        return this;
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        return $$0 instanceof uc && this.w == ((uc)$$0).w;
    }

    public int hashCode() {
        long $$0 = Double.doubleToLongBits(this.w);
        return (int)($$0 ^ $$0 >>> 32);
    }

    @Override
    public void a(vc $$0) {
        $$0.a(this);
    }

    @Override
    public long f() {
        return (long)Math.floor(this.w);
    }

    @Override
    public int g() {
        return ayo.a(this.w);
    }

    @Override
    public short h() {
        return (short)(ayo.a(this.w) & 0xFFFF);
    }

    @Override
    public byte i() {
        return (byte)(ayo.a(this.w) & 0xFF);
    }

    @Override
    public double j() {
        return this.w;
    }

    @Override
    public float k() {
        return (float)this.w;
    }

    @Override
    public Number l() {
        return this.w;
    }

    @Override
    public uv.b a(uv $$0) {
        return $$0.a(this.w);
    }

    @Override
    public /* synthetic */ uy d() {
        return this.e();
    }
}

