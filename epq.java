/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class epq {
    public final int a;
    public final int b;
    public final int c;
    private final int m;
    public int d = -1;
    public float e;
    public float f;
    public float g;
    @Nullable
    public epq h;
    public boolean i;
    public float j;
    public float k;
    public epv l = epv.a;

    public epq(int $$0, int $$1, int $$2) {
        this.a = $$0;
        this.b = $$1;
        this.c = $$2;
        this.m = epq.b($$0, $$1, $$2);
    }

    public epq a(int $$0, int $$1, int $$2) {
        epq $$3 = new epq($$0, $$1, $$2);
        $$3.d = this.d;
        $$3.e = this.e;
        $$3.f = this.f;
        $$3.g = this.g;
        $$3.h = this.h;
        $$3.i = this.i;
        $$3.j = this.j;
        $$3.k = this.k;
        $$3.l = this.l;
        return $$3;
    }

    public static int b(int $$0, int $$1, int $$2) {
        return $$1 & 0xFF | ($$0 & Short.MAX_VALUE) << 8 | ($$2 & Short.MAX_VALUE) << 24 | ($$0 < 0 ? Integer.MIN_VALUE : 0) | ($$2 < 0 ? 32768 : 0);
    }

    public float a(epq $$0) {
        float $$1 = $$0.a - this.a;
        float $$2 = $$0.b - this.b;
        float $$3 = $$0.c - this.c;
        return ayo.c($$1 * $$1 + $$2 * $$2 + $$3 * $$3);
    }

    public float b(epq $$0) {
        float $$1 = $$0.a - this.a;
        float $$2 = $$0.c - this.c;
        return ayo.c($$1 * $$1 + $$2 * $$2);
    }

    public float a(jd $$0) {
        float $$1 = $$0.u() - this.a;
        float $$2 = $$0.v() - this.b;
        float $$3 = $$0.w() - this.c;
        return ayo.c($$1 * $$1 + $$2 * $$2 + $$3 * $$3);
    }

    public float c(epq $$0) {
        float $$1 = $$0.a - this.a;
        float $$2 = $$0.b - this.b;
        float $$3 = $$0.c - this.c;
        return $$1 * $$1 + $$2 * $$2 + $$3 * $$3;
    }

    public float b(jd $$0) {
        float $$1 = $$0.u() - this.a;
        float $$2 = $$0.v() - this.b;
        float $$3 = $$0.w() - this.c;
        return $$1 * $$1 + $$2 * $$2 + $$3 * $$3;
    }

    public float d(epq $$0) {
        float $$1 = Math.abs($$0.a - this.a);
        float $$2 = Math.abs($$0.b - this.b);
        float $$3 = Math.abs($$0.c - this.c);
        return $$1 + $$2 + $$3;
    }

    public float c(jd $$0) {
        float $$1 = Math.abs($$0.u() - this.a);
        float $$2 = Math.abs($$0.v() - this.b);
        float $$3 = Math.abs($$0.w() - this.c);
        return $$1 + $$2 + $$3;
    }

    public jd a() {
        return new jd(this.a, this.b, this.c);
    }

    public exc b() {
        return new exc(this.a, this.b, this.c);
    }

    public boolean equals(Object $$0) {
        if ($$0 instanceof epq) {
            epq $$1 = (epq)$$0;
            return this.m == $$1.m && this.a == $$1.a && this.b == $$1.b && this.c == $$1.c;
        }
        return false;
    }

    public int hashCode() {
        return this.m;
    }

    public boolean c() {
        return this.d >= 0;
    }

    public String toString() {
        return "Node{x=" + this.a + ", y=" + this.b + ", z=" + this.c + "}";
    }

    public void a(vw $$0) {
        $$0.p(this.a);
        $$0.p(this.b);
        $$0.p(this.c);
        $$0.a(this.j);
        $$0.a(this.k);
        $$0.a(this.i);
        $$0.a(this.l);
        $$0.a(this.g);
    }

    public static epq b(vw $$0) {
        epq $$1 = new epq($$0.readInt(), $$0.readInt(), $$0.readInt());
        epq.a($$0, $$1);
        return $$1;
    }

    protected static void a(vw $$0, epq $$1) {
        $$1.j = $$0.readFloat();
        $$1.k = $$0.readFloat();
        $$1.i = $$0.readBoolean();
        $$1.l = $$0.b(epv.class);
        $$1.g = $$0.readFloat();
    }
}

