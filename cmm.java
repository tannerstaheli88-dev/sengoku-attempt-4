/*
 * Decompiled with CFR 0.152.
 */
public interface cmm
extends buo<cmp> {
    public cml gv();

    @Override
    public void a(cml var1);

    default public cmp a() {
        return this.gv().a();
    }

    @Override
    default public void a(cmp $$0) {
        this.a(this.gv().a($$0));
    }

    @Override
    default public /* synthetic */ Object d() {
        return this.a();
    }
}

