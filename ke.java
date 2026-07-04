/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
import io.netty.buffer.ByteBuf;

public class ke {
    public static final yx<ByteBuf, ke> a = new yx<ByteBuf, ke>(){

        public ke a(ByteBuf $$0) {
            return new ke($$0.readFloat(), $$0.readFloat(), $$0.readFloat());
        }

        public void a(ByteBuf $$0, ke $$1) {
            $$0.writeFloat($$1.b);
            $$0.writeFloat($$1.c);
            $$0.writeFloat($$1.d);
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (ke)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };
    protected final float b;
    protected final float c;
    protected final float d;

    public ke(float $$0, float $$1, float $$2) {
        this.b = Float.isInfinite($$0) || Float.isNaN($$0) ? 0.0f : $$0 % 360.0f;
        this.c = Float.isInfinite($$1) || Float.isNaN($$1) ? 0.0f : $$1 % 360.0f;
        this.d = Float.isInfinite($$2) || Float.isNaN($$2) ? 0.0f : $$2 % 360.0f;
    }

    public ke(uh $$0) {
        this($$0.i(0), $$0.i(1), $$0.i(2));
    }

    public uh a() {
        uh $$0 = new uh();
        $$0.add(ue.a(this.b));
        $$0.add(ue.a(this.c));
        $$0.add(ue.a(this.d));
        return $$0;
    }

    public boolean equals(Object $$0) {
        if (!($$0 instanceof ke)) {
            return false;
        }
        ke $$1 = (ke)$$0;
        return this.b == $$1.b && this.c == $$1.c && this.d == $$1.d;
    }

    public float b() {
        return this.b;
    }

    public float c() {
        return this.c;
    }

    public float d() {
        return this.d;
    }

    public float e() {
        return ayo.g(this.b);
    }

    public float f() {
        return ayo.g(this.c);
    }

    public float g() {
        return ayo.g(this.d);
    }
}

