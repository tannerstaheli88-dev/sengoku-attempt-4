/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class ue
extends ur {
    private static final int c = 12;
    public static final ue a = new ue(0.0f);
    public static final va<ue> b = new va.a<ue>(){

        public ue a(DataInput $$0, uk $$1) throws IOException {
            return ue.a(1.d($$0, $$1));
        }

        @Override
        public uv.b a(DataInput $$0, uv $$1, uk $$2) throws IOException {
            return $$1.a(1.d($$0, $$2));
        }

        private static float d(DataInput $$0, uk $$1) throws IOException {
            $$1.b(12L);
            return $$0.readFloat();
        }

        @Override
        public int c() {
            return 4;
        }

        @Override
        public String a() {
            return "FLOAT";
        }

        @Override
        public String b() {
            return "TAG_Float";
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
    private final float w;

    private ue(float $$0) {
        this.w = $$0;
    }

    public static ue a(float $$0) {
        if ($$0 == 0.0f) {
            return a;
        }
        return new ue($$0);
    }

    @Override
    public void a(DataOutput $$0) throws IOException {
        $$0.writeFloat(this.w);
    }

    @Override
    public int a() {
        return 12;
    }

    @Override
    public byte b() {
        return 5;
    }

    public va<ue> c() {
        return b;
    }

    public ue e() {
        return this;
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        return $$0 instanceof ue && this.w == ((ue)$$0).w;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.w);
    }

    @Override
    public void a(vc $$0) {
        $$0.a(this);
    }

    @Override
    public long f() {
        return (long)this.w;
    }

    @Override
    public int g() {
        return ayo.d(this.w);
    }

    @Override
    public short h() {
        return (short)(ayo.d(this.w) & 0xFFFF);
    }

    @Override
    public byte i() {
        return (byte)(ayo.d(this.w) & 0xFF);
    }

    @Override
    public double j() {
        return this.w;
    }

    @Override
    public float k() {
        return this.w;
    }

    @Override
    public Number l() {
        return Float.valueOf(this.w);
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

