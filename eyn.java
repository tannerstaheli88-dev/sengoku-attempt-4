/*
 * Decompiled with CFR 0.152.
 */
public interface eyn
extends bqk {
    public cuq f();

    default public cuq c(int $$0) {
        return this.f().a($$0);
    }

    public void b(cuq var1);

    default public cuq h() {
        return this.c(this.al_());
    }

    @Override
    default public int b() {
        return 1;
    }

    @Override
    default public boolean c() {
        return this.f().e();
    }

    @Override
    default public void a() {
        this.h();
    }

    @Override
    default public cuq b(int $$0) {
        return this.a($$0, this.al_());
    }

    @Override
    default public cuq a(int $$0) {
        return $$0 == 0 ? this.f() : cuq.l;
    }

    @Override
    default public cuq a(int $$0, int $$1) {
        if ($$0 != 0) {
            return cuq.l;
        }
        return this.c($$1);
    }

    @Override
    default public void a(int $$0, cuq $$1) {
        if ($$0 == 0) {
            this.b($$1);
        }
    }

    public static interface a
    extends eyn {
        public dqh v();

        @Override
        default public boolean a(cmx $$0) {
            return bqk.a(this.v(), $$0);
        }
    }
}

