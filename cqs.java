/*
 * Decompiled with CFR 0.152.
 */
public class cqs
extends crq {
    private final cmx a;
    private int b;

    public cqs(cmx $$0, bqk $$1, int $$2, int $$3, int $$4) {
        super($$1, $$2, $$3, $$4);
        this.a = $$0;
    }

    @Override
    public boolean a(cuq $$0) {
        return false;
    }

    @Override
    public cuq a(int $$0) {
        if (this.h()) {
            this.b += Math.min($$0, this.g().H());
        }
        return super.a($$0);
    }

    @Override
    public void a(cmx $$0, cuq $$1) {
        this.b_($$1);
        super.a($$0, $$1);
    }

    @Override
    protected void a(cuq $$0, int $$1) {
        this.b += $$1;
        this.b_($$0);
    }

    @Override
    protected void b_(cuq $$0) {
        $$0.a(this.a.dO(), this.a, this.b);
        Object object = this.a;
        if (object instanceof aqv) {
            aqv $$1 = (aqv)object;
            object = this.c;
            if (object instanceof dpv) {
                dpv $$2 = (dpv)object;
                $$2.a($$1);
            }
        }
        this.b = 0;
    }
}

