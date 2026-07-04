/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.openal.AL10
 */
import org.lwjgl.openal.AL10;

public class ezg {
    private float a = 1.0f;
    private ezh b = ezh.a;

    public void a(ezh $$0) {
        this.b = $$0;
        exc $$1 = $$0.b();
        exc $$2 = $$0.c();
        exc $$3 = $$0.d();
        AL10.alListener3f((int)4100, (float)((float)$$1.c), (float)((float)$$1.d), (float)((float)$$1.e));
        AL10.alListenerfv((int)4111, (float[])new float[]{(float)$$2.c, (float)$$2.d, (float)$$2.e, (float)$$3.a(), (float)$$3.b(), (float)$$3.c()});
    }

    public void a(float $$0) {
        AL10.alListenerf((int)4106, (float)$$0);
        this.a = $$0;
    }

    public float a() {
        return this.a;
    }

    public void b() {
        this.a(ezh.a);
    }

    public ezh c() {
        return this.b;
    }
}

