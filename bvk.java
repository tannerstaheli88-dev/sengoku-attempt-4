/*
 * Decompiled with CFR 0.152.
 */
public class bvk
implements bwv {
    private final jd a;
    private final exc b;

    public bvk(jd $$0) {
        this.a = $$0.j();
        this.b = exc.b($$0);
    }

    public bvk(exc $$0) {
        this.a = jd.a($$0);
        this.b = $$0;
    }

    @Override
    public exc a() {
        return this.b;
    }

    @Override
    public jd b() {
        return this.a;
    }

    @Override
    public boolean a(btn $$0) {
        return true;
    }

    public String toString() {
        return "BlockPosTracker{blockPos=" + String.valueOf(this.a) + ", centerPosition=" + String.valueOf(this.b) + "}";
    }
}

