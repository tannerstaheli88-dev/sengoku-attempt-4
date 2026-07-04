/*
 * Decompiled with CFR 0.152.
 */
public interface czc {
    public cuq a(int var1);

    public int a();

    default public boolean b() {
        for (int $$0 = 0; $$0 < this.a(); ++$$0) {
            if (this.a($$0).e()) continue;
            return false;
        }
        return true;
    }
}

