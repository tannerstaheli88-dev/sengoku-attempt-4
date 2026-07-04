/*
 * Decompiled with CFR 0.152.
 */
public abstract class cid
extends cic {
    public cid(cia $$0) {
        super($$0);
    }

    @Override
    public boolean a() {
        return true;
    }

    @Override
    public float a(brk $$0, float $$1) {
        if ($$0.c() instanceof cnd || $$0.c() instanceof coh) {
            $$0.c().d(1.0f);
            return 0.0f;
        }
        return super.a($$0, $$1);
    }
}

