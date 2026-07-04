/*
 * Decompiled with CFR 0.152.
 */
public interface ggz<T extends dqh> {
    public void a(T var1, float var2, fbi var3, gez var4, int var5, int var6);

    default public boolean a(T $$0) {
        return false;
    }

    default public int aW_() {
        return 64;
    }

    default public boolean a(T $$0, exc $$1) {
        return exc.b(((dqh)$$0).aD_()).a((jw)$$1, (double)this.aW_());
    }
}

