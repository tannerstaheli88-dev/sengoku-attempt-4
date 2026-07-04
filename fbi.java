/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Queues
 *  org.joml.Matrix3f
 *  org.joml.Matrix3fc
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 */
import com.google.common.collect.Queues;
import java.util.Deque;
import org.joml.Matrix3f;
import org.joml.Matrix3fc;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;

public class fbi {
    private final Deque<a> a = ad.a(Queues.newArrayDeque(), $$0 -> {
        Matrix4f $$1 = new Matrix4f();
        Matrix3f $$2 = new Matrix3f();
        $$0.add(new a($$1, $$2));
    });

    public void a(double $$0, double $$1, double $$2) {
        this.a((float)$$0, (float)$$1, (float)$$2);
    }

    public void a(float $$0, float $$1, float $$2) {
        a $$3 = this.a.getLast();
        $$3.a.translate($$0, $$1, $$2);
    }

    public void b(float $$0, float $$1, float $$2) {
        a $$3 = this.a.getLast();
        $$3.a.scale($$0, $$1, $$2);
        if (Math.abs($$0) == Math.abs($$1) && Math.abs($$1) == Math.abs($$2)) {
            if ($$0 < 0.0f || $$1 < 0.0f || $$2 < 0.0f) {
                $$3.b.scale(Math.signum($$0), Math.signum($$1), Math.signum($$2));
            }
            return;
        }
        $$3.b.scale(1.0f / $$0, 1.0f / $$1, 1.0f / $$2);
        $$3.c = false;
    }

    public void a(Quaternionf $$0) {
        a $$1 = this.a.getLast();
        $$1.a.rotate((Quaternionfc)$$0);
        $$1.b.rotate((Quaternionfc)$$0);
    }

    public void a(Quaternionf $$0, float $$1, float $$2, float $$3) {
        a $$4 = this.a.getLast();
        $$4.a.rotateAround((Quaternionfc)$$0, $$1, $$2, $$3);
        $$4.b.rotate((Quaternionfc)$$0);
    }

    public void a() {
        this.a.addLast(new a(this.a.getLast()));
    }

    public void b() {
        this.a.removeLast();
    }

    public a c() {
        return this.a.getLast();
    }

    public boolean d() {
        return this.a.size() == 1;
    }

    public void e() {
        a $$0 = this.a.getLast();
        $$0.a.identity();
        $$0.b.identity();
        $$0.c = true;
    }

    public void a(Matrix4f $$0) {
        a $$1 = this.a.getLast();
        $$1.a.mul((Matrix4fc)$$0);
        if (!f.a($$0)) {
            if (f.b($$0)) {
                $$1.b.mul((Matrix3fc)new Matrix3f((Matrix4fc)$$0));
            } else {
                $$1.d();
            }
        }
    }

    public static final class a {
        final Matrix4f a;
        final Matrix3f b;
        boolean c = true;

        a(Matrix4f $$0, Matrix3f $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        a(a $$0) {
            this.a = new Matrix4f((Matrix4fc)$$0.a);
            this.b = new Matrix3f((Matrix3fc)$$0.b);
            this.c = $$0.c;
        }

        void d() {
            this.b.set((Matrix4fc)this.a).invert().transpose();
            this.c = false;
        }

        public Matrix4f a() {
            return this.a;
        }

        public Matrix3f b() {
            return this.b;
        }

        public Vector3f a(Vector3f $$0, Vector3f $$1) {
            return this.a($$0.x, $$0.y, $$0.z, $$1);
        }

        public Vector3f a(float $$0, float $$1, float $$2, Vector3f $$3) {
            Vector3f $$4 = this.b.transform($$0, $$1, $$2, $$3);
            return this.c ? $$4 : $$4.normalize();
        }

        public a c() {
            return new a(this);
        }
    }
}

