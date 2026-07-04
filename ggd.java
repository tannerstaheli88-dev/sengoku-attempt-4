/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  org.joml.Matrix3f
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 */
import javax.annotation.Nullable;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class ggd {
    public static final int a = 8;
    private static final float d = 1.0f / (float)Math.cos(0.3926991f) - 1.0f;
    private static final float e = 1.0f / (float)Math.cos(0.7853981852531433) - 1.0f;
    public static final int b = 4;
    private static final int f = 3;
    public static final int c = 4;

    public gfw a(Vector3f $$0, Vector3f $$1, gfy $$2, gql $$3, ji $$4, gsv $$5, @Nullable gfz $$6, boolean $$7) {
        gga $$8 = $$2.d();
        if ($$5.c()) {
            $$8 = ggd.a($$2.d(), $$4, $$5.b());
        }
        float[] $$9 = new float[$$8.a.length];
        System.arraycopy($$8.a, 0, $$9, 0, $$9.length);
        float $$10 = $$3.k();
        float $$11 = ($$8.a[0] + $$8.a[0] + $$8.a[2] + $$8.a[2]) / 4.0f;
        float $$12 = ($$8.a[1] + $$8.a[1] + $$8.a[3] + $$8.a[3]) / 4.0f;
        $$8.a[0] = ayo.i($$10, $$8.a[0], $$11);
        $$8.a[2] = ayo.i($$10, $$8.a[2], $$11);
        $$8.a[1] = ayo.i($$10, $$8.a[1], $$12);
        $$8.a[3] = ayo.i($$10, $$8.a[3], $$12);
        int[] $$13 = this.a($$8, $$3, $$4, this.a($$0, $$1), $$5.b(), $$6, $$7);
        ji $$14 = ggd.a($$13);
        System.arraycopy($$9, 0, $$8.a, 0, $$9.length);
        if ($$6 == null) {
            this.a($$13, $$14);
        }
        return new gfw($$13, $$2.b(), $$14, $$3, $$7);
    }

    public static gga a(gga $$0, ji $$1, j $$2) {
        float $$21;
        float $$20;
        float $$17;
        float $$16;
        Matrix4f $$3 = jc.a($$2, $$1).c();
        float $$4 = $$0.a($$0.c(0));
        float $$5 = $$0.b($$0.c(0));
        Vector4f $$6 = $$3.transform(new Vector4f($$4 / 16.0f, $$5 / 16.0f, 0.0f, 1.0f));
        float $$7 = 16.0f * $$6.x();
        float $$8 = 16.0f * $$6.y();
        float $$9 = $$0.a($$0.c(2));
        float $$10 = $$0.b($$0.c(2));
        Vector4f $$11 = $$3.transform(new Vector4f($$9 / 16.0f, $$10 / 16.0f, 0.0f, 1.0f));
        float $$12 = 16.0f * $$11.x();
        float $$13 = 16.0f * $$11.y();
        if (Math.signum($$9 - $$4) == Math.signum($$12 - $$7)) {
            float $$14 = $$7;
            float $$15 = $$12;
        } else {
            $$16 = $$12;
            $$17 = $$7;
        }
        if (Math.signum($$10 - $$5) == Math.signum($$13 - $$8)) {
            float $$18 = $$8;
            float $$19 = $$13;
        } else {
            $$20 = $$13;
            $$21 = $$8;
        }
        float $$22 = (float)Math.toRadians($$0.b);
        Matrix3f $$23 = new Matrix3f((Matrix4fc)$$3);
        Vector3f $$24 = $$23.transform(new Vector3f(ayo.b($$22), ayo.a($$22), 0.0f));
        int $$25 = Math.floorMod(-((int)Math.round(Math.toDegrees(Math.atan2($$24.y(), $$24.x())) / 90.0)) * 90, 360);
        return new gga(new float[]{$$16, $$20, $$17, $$21}, $$25);
    }

    private int[] a(gga $$0, gql $$1, ji $$2, float[] $$3, j $$4, @Nullable gfz $$5, boolean $$6) {
        int[] $$7 = new int[32];
        for (int $$8 = 0; $$8 < 4; ++$$8) {
            this.a($$7, $$8, $$2, $$0, $$3, $$1, $$4, $$5, $$6);
        }
        return $$7;
    }

    private float[] a(Vector3f $$0, Vector3f $$1) {
        float[] $$2 = new float[ji.values().length];
        $$2[geq.a.f] = $$0.x() / 16.0f;
        $$2[geq.a.e] = $$0.y() / 16.0f;
        $$2[geq.a.d] = $$0.z() / 16.0f;
        $$2[geq.a.c] = $$1.x() / 16.0f;
        $$2[geq.a.b] = $$1.y() / 16.0f;
        $$2[geq.a.a] = $$1.z() / 16.0f;
        return $$2;
    }

    private void a(int[] $$0, int $$1, ji $$2, gga $$3, float[] $$4, gql $$5, j $$6, @Nullable gfz $$7, boolean $$8) {
        geq.b $$9 = geq.a($$2).a($$1);
        Vector3f $$10 = new Vector3f($$4[$$9.a], $$4[$$9.b], $$4[$$9.c]);
        this.a($$10, $$7);
        this.a($$10, $$6);
        this.a($$0, $$1, $$10, $$5, $$3);
    }

    private void a(int[] $$0, int $$1, Vector3f $$2, gql $$3, gga $$4) {
        int $$5 = $$1 * 8;
        $$0[$$5] = Float.floatToRawIntBits($$2.x());
        $$0[$$5 + 1] = Float.floatToRawIntBits($$2.y());
        $$0[$$5 + 2] = Float.floatToRawIntBits($$2.z());
        $$0[$$5 + 3] = -1;
        $$0[$$5 + 4] = Float.floatToRawIntBits($$3.a($$4.a($$1) / 16.0f));
        $$0[$$5 + 4 + 1] = Float.floatToRawIntBits($$3.c($$4.b($$1) / 16.0f));
    }

    /*
     * WARNING - void declaration
     */
    private void a(Vector3f $$0, @Nullable gfz $$1) {
        void $$9;
        void $$8;
        if ($$1 == null) {
            return;
        }
        switch ($$1.b()) {
            case a: {
                Vector3f $$2 = new Vector3f(1.0f, 0.0f, 0.0f);
                Vector3f $$3 = new Vector3f(0.0f, 1.0f, 1.0f);
                break;
            }
            case b: {
                Vector3f $$4 = new Vector3f(0.0f, 1.0f, 0.0f);
                Vector3f $$5 = new Vector3f(1.0f, 0.0f, 1.0f);
                break;
            }
            case c: {
                Vector3f $$6 = new Vector3f(0.0f, 0.0f, 1.0f);
                Vector3f $$7 = new Vector3f(1.0f, 1.0f, 0.0f);
                break;
            }
            default: {
                throw new IllegalArgumentException("There are only 3 axes");
            }
        }
        Quaternionf $$10 = new Quaternionf().rotationAxis($$1.c() * ((float)Math.PI / 180), (Vector3fc)$$8);
        if ($$1.d()) {
            if (Math.abs($$1.c()) == 22.5f) {
                $$9.mul(d);
            } else {
                $$9.mul(e);
            }
            $$9.add(1.0f, 1.0f, 1.0f);
        } else {
            $$9.set(1.0f, 1.0f, 1.0f);
        }
        this.a($$0, new Vector3f((Vector3fc)$$1.a()), new Matrix4f().rotation((Quaternionfc)$$10), (Vector3f)$$9);
    }

    public void a(Vector3f $$0, j $$1) {
        if ($$1 == j.a()) {
            return;
        }
        this.a($$0, new Vector3f(0.5f, 0.5f, 0.5f), $$1.c(), new Vector3f(1.0f, 1.0f, 1.0f));
    }

    private void a(Vector3f $$0, Vector3f $$1, Matrix4f $$2, Vector3f $$3) {
        Vector4f $$4 = $$2.transform(new Vector4f($$0.x() - $$1.x(), $$0.y() - $$1.y(), $$0.z() - $$1.z(), 1.0f));
        $$4.mul((Vector4fc)new Vector4f((Vector3fc)$$3, 1.0f));
        $$0.set($$4.x() + $$1.x(), $$4.y() + $$1.y(), $$4.z() + $$1.z());
    }

    public static ji a(int[] $$0) {
        Vector3f $$1 = new Vector3f(Float.intBitsToFloat($$0[0]), Float.intBitsToFloat($$0[1]), Float.intBitsToFloat($$0[2]));
        Vector3f $$2 = new Vector3f(Float.intBitsToFloat($$0[8]), Float.intBitsToFloat($$0[9]), Float.intBitsToFloat($$0[10]));
        Vector3f $$3 = new Vector3f(Float.intBitsToFloat($$0[16]), Float.intBitsToFloat($$0[17]), Float.intBitsToFloat($$0[18]));
        Vector3f $$4 = new Vector3f((Vector3fc)$$1).sub((Vector3fc)$$2);
        Vector3f $$5 = new Vector3f((Vector3fc)$$3).sub((Vector3fc)$$2);
        Vector3f $$6 = new Vector3f((Vector3fc)$$5).cross((Vector3fc)$$4).normalize();
        if (!$$6.isFinite()) {
            return ji.b;
        }
        ji $$7 = null;
        float $$8 = 0.0f;
        for (ji $$9 : ji.values()) {
            kh $$10 = $$9.q();
            Vector3f $$11 = new Vector3f((float)$$10.u(), (float)$$10.v(), (float)$$10.w());
            float $$12 = $$6.dot((Vector3fc)$$11);
            if (!($$12 >= 0.0f) || !($$12 > $$8)) continue;
            $$8 = $$12;
            $$7 = $$9;
        }
        if ($$7 == null) {
            return ji.b;
        }
        return $$7;
    }

    private void a(int[] $$0, ji $$1) {
        int[] $$2 = new int[$$0.length];
        System.arraycopy($$0, 0, $$2, 0, $$0.length);
        float[] $$3 = new float[ji.values().length];
        $$3[geq.a.f] = 999.0f;
        $$3[geq.a.e] = 999.0f;
        $$3[geq.a.d] = 999.0f;
        $$3[geq.a.c] = -999.0f;
        $$3[geq.a.b] = -999.0f;
        $$3[geq.a.a] = -999.0f;
        for (int $$4 = 0; $$4 < 4; ++$$4) {
            int $$5 = 8 * $$4;
            float $$6 = Float.intBitsToFloat($$2[$$5]);
            float $$7 = Float.intBitsToFloat($$2[$$5 + 1]);
            float $$8 = Float.intBitsToFloat($$2[$$5 + 2]);
            if ($$6 < $$3[geq.a.f]) {
                $$3[geq.a.f] = $$6;
            }
            if ($$7 < $$3[geq.a.e]) {
                $$3[geq.a.e] = $$7;
            }
            if ($$8 < $$3[geq.a.d]) {
                $$3[geq.a.d] = $$8;
            }
            if ($$6 > $$3[geq.a.c]) {
                $$3[geq.a.c] = $$6;
            }
            if ($$7 > $$3[geq.a.b]) {
                $$3[geq.a.b] = $$7;
            }
            if (!($$8 > $$3[geq.a.a])) continue;
            $$3[geq.a.a] = $$8;
        }
        geq $$9 = geq.a($$1);
        for (int $$10 = 0; $$10 < 4; ++$$10) {
            int $$11 = 8 * $$10;
            geq.b $$12 = $$9.a($$10);
            float $$13 = $$3[$$12.a];
            float $$14 = $$3[$$12.b];
            float $$15 = $$3[$$12.c];
            $$0[$$11] = Float.floatToRawIntBits($$13);
            $$0[$$11 + 1] = Float.floatToRawIntBits($$14);
            $$0[$$11 + 2] = Float.floatToRawIntBits($$15);
            for (int $$16 = 0; $$16 < 4; ++$$16) {
                int $$17 = 8 * $$16;
                float $$18 = Float.intBitsToFloat($$2[$$17]);
                float $$19 = Float.intBitsToFloat($$2[$$17 + 1]);
                float $$20 = Float.intBitsToFloat($$2[$$17 + 2]);
                if (!ayo.a($$13, $$18) || !ayo.a($$14, $$19) || !ayo.a($$15, $$20)) continue;
                $$0[$$11 + 4] = $$2[$$17 + 4];
                $$0[$$11 + 4 + 1] = $$2[$$17 + 4 + 1];
            }
        }
    }
}

