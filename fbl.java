/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import javax.annotation.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class fbl
implements AutoCloseable {
    private final a a;
    private int b;
    private int c;
    private int d;
    @Nullable
    private fbn e;
    @Nullable
    private RenderSystem.a f;
    private fbn.b g;
    private int h;
    private fbn.c i;

    public fbl(a $$0) {
        this.a = $$0;
        RenderSystem.assertOnRenderThread();
        this.b = GlStateManager._glGenBuffers();
        this.c = GlStateManager._glGenBuffers();
        this.d = GlStateManager._glGenVertexArrays();
    }

    public void a(fbh $$0) {
        try (fbh fbh2 = $$0;){
            if (this.e()) {
                return;
            }
            RenderSystem.assertOnRenderThread();
            fbh.a $$1 = $$0.c();
            this.e = this.a($$1, $$0.a());
            this.f = this.b($$1, $$0.b());
            this.h = $$1.c();
            this.g = $$1.e();
            this.i = $$1.d();
        }
    }

    public void a(fbf.a $$0) {
        try (fbf.a a2 = $$0;){
            if (this.e()) {
                return;
            }
            RenderSystem.assertOnRenderThread();
            GlStateManager._glBindBuffer(34963, this.c);
            RenderSystem.glBufferData(34963, $$0.a(), this.a.c);
            this.f = null;
        }
    }

    private fbn a(fbh.a $$0, @Nullable ByteBuffer $$1) {
        boolean $$2 = false;
        if (!$$0.a().equals(this.e)) {
            if (this.e != null) {
                this.e.h();
            }
            GlStateManager._glBindBuffer(34962, this.b);
            $$0.a().g();
            $$2 = true;
        }
        if ($$1 != null) {
            if (!$$2) {
                GlStateManager._glBindBuffer(34962, this.b);
            }
            RenderSystem.glBufferData(34962, $$1, this.a.c);
        }
        return $$0.a();
    }

    @Nullable
    private RenderSystem.a b(fbh.a $$0, @Nullable ByteBuffer $$1) {
        if ($$1 == null) {
            RenderSystem.a $$2 = RenderSystem.getSequentialBuffer($$0.d());
            if ($$2 != this.f || !$$2.a($$0.c())) {
                $$2.b($$0.c());
            }
            return $$2;
        }
        GlStateManager._glBindBuffer(34963, this.c);
        RenderSystem.glBufferData(34963, $$1, this.a.c);
        return null;
    }

    public void a() {
        fbe.b();
        GlStateManager._glBindVertexArray(this.d);
    }

    public static void b() {
        fbe.b();
        GlStateManager._glBindVertexArray(0);
    }

    public void c() {
        RenderSystem.drawElements(this.i.i, this.h, this.f().c);
    }

    private fbn.b f() {
        RenderSystem.a $$0 = this.f;
        return $$0 != null ? $$0.a() : this.g;
    }

    public void a(Matrix4f $$0, Matrix4f $$1, gfn $$2) {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> this.b(new Matrix4f((Matrix4fc)$$0), new Matrix4f((Matrix4fc)$$1), $$2));
        } else {
            this.b($$0, $$1, $$2);
        }
    }

    private void b(Matrix4f $$0, Matrix4f $$1, gfn $$2) {
        $$2.a(this.i, $$0, $$1, fgo.Q().aM());
        $$2.g();
        this.c();
        $$2.f();
    }

    @Override
    public void close() {
        if (this.b >= 0) {
            RenderSystem.glDeleteBuffers(this.b);
            this.b = -1;
        }
        if (this.c >= 0) {
            RenderSystem.glDeleteBuffers(this.c);
            this.c = -1;
        }
        if (this.d >= 0) {
            RenderSystem.glDeleteVertexArrays(this.d);
            this.d = -1;
        }
    }

    public fbn d() {
        return this.e;
    }

    public boolean e() {
        return this.d == -1;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(35044);
        public static final /* enum */ a b = new a(35048);
        final int c;
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(int $$0) {
            this.c = $$0;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b};
        }

        static {
            d = fbl$a.a();
        }
    }
}

