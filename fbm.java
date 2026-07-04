/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 *  org.lwjgl.system.MemoryStack
 */
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryStack;

public interface fbm {
    public fbm a(float var1, float var2, float var3);

    public fbm a(int var1, int var2, int var3, int var4);

    public fbm a(float var1, float var2);

    public fbm a(int var1, int var2);

    public fbm b(int var1, int var2);

    public fbm b(float var1, float var2, float var3);

    default public void a(float $$0, float $$1, float $$2, int $$3, float $$4, float $$5, int $$6, int $$7, float $$8, float $$9, float $$10) {
        this.a($$0, $$1, $$2);
        this.a($$3);
        this.a($$4, $$5);
        this.b($$6);
        this.c($$7);
        this.b($$8, $$9, $$10);
    }

    default public fbm a(float $$0, float $$1, float $$2, float $$3) {
        return this.a((int)($$0 * 255.0f), (int)($$1 * 255.0f), (int)($$2 * 255.0f), (int)($$3 * 255.0f));
    }

    default public fbm a(int $$0) {
        return this.a(axy.b.b($$0), axy.b.c($$0), axy.b.d($$0), axy.b.a($$0));
    }

    default public fbm d(int $$0) {
        return this.a(axy.b.b($$0, -1));
    }

    default public fbm c(int $$0) {
        return this.b($$0 & 0xFFFF, $$0 >> 16 & 0xFFFF);
    }

    default public fbm b(int $$0) {
        return this.a($$0 & 0xFFFF, $$0 >> 16 & 0xFFFF);
    }

    default public void a(fbi.a $$0, gfw $$1, float $$2, float $$3, float $$4, float $$5, int $$6, int $$7) {
        this.a($$0, $$1, new float[]{1.0f, 1.0f, 1.0f, 1.0f}, $$2, $$3, $$4, $$5, new int[]{$$6, $$6, $$6, $$6}, $$7, false);
    }

    default public void a(fbi.a $$0, gfw $$1, float[] $$2, float $$3, float $$4, float $$5, float $$6, int[] $$7, int $$8, boolean $$9) {
        int[] $$10 = $$1.b();
        kh $$11 = $$1.e().q();
        Matrix4f $$12 = $$0.a();
        Vector3f $$13 = $$0.a($$11.u(), $$11.v(), $$11.w(), new Vector3f());
        int $$14 = 8;
        int $$15 = $$10.length / 8;
        int $$16 = (int)($$6 * 255.0f);
        try (MemoryStack $$17 = MemoryStack.stackPush();){
            ByteBuffer $$18 = $$17.malloc(fbg.b.b());
            IntBuffer $$19 = $$18.asIntBuffer();
            for (int $$20 = 0; $$20 < $$15; ++$$20) {
                float $$32;
                float $$31;
                float $$30;
                $$19.clear();
                $$19.put($$10, $$20 * 8, 8);
                float $$21 = $$18.getFloat(0);
                float $$22 = $$18.getFloat(4);
                float $$23 = $$18.getFloat(8);
                if ($$9) {
                    float $$24 = $$18.get(12) & 0xFF;
                    float $$25 = $$18.get(13) & 0xFF;
                    float $$26 = $$18.get(14) & 0xFF;
                    float $$27 = $$24 * $$2[$$20] * $$3;
                    float $$28 = $$25 * $$2[$$20] * $$4;
                    float $$29 = $$26 * $$2[$$20] * $$5;
                } else {
                    $$30 = $$2[$$20] * $$3 * 255.0f;
                    $$31 = $$2[$$20] * $$4 * 255.0f;
                    $$32 = $$2[$$20] * $$5 * 255.0f;
                }
                int $$33 = axy.b.a($$16, (int)$$30, (int)$$31, (int)$$32);
                int $$34 = $$7[$$20];
                float $$35 = $$18.getFloat(16);
                float $$36 = $$18.getFloat(20);
                Vector3f $$37 = $$12.transformPosition($$21, $$22, $$23, new Vector3f());
                this.a($$37.x(), $$37.y(), $$37.z(), $$33, $$35, $$36, $$8, $$34, $$13.x(), $$13.y(), $$13.z());
            }
        }
    }

    default public fbm a(Vector3f $$0) {
        return this.a($$0.x(), $$0.y(), $$0.z());
    }

    default public fbm a(fbi.a $$0, Vector3f $$1) {
        return this.a($$0, $$1.x(), $$1.y(), $$1.z());
    }

    default public fbm a(fbi.a $$0, float $$1, float $$2, float $$3) {
        return this.a($$0.a(), $$1, $$2, $$3);
    }

    default public fbm a(Matrix4f $$0, float $$1, float $$2, float $$3) {
        Vector3f $$4 = $$0.transformPosition($$1, $$2, $$3, new Vector3f());
        return this.a($$4.x(), $$4.y(), $$4.z());
    }

    default public fbm b(fbi.a $$0, float $$1, float $$2, float $$3) {
        Vector3f $$4 = $$0.a($$1, $$2, $$3, new Vector3f());
        return this.b($$4.x(), $$4.y(), $$4.z());
    }
}

