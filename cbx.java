/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class cbx<T extends btp>
extends cam {
    private final T a;
    private final cuq b;
    private final Predicate<? super T> c;
    @Nullable
    private final avo d;

    public cbx(T $$0, cuq $$1, @Nullable avo $$2, Predicate<? super T> $$3) {
        this.a = $$0;
        this.b = $$1;
        this.d = $$2;
        this.c = $$3;
    }

    @Override
    public boolean b() {
        return this.c.test(this.a);
    }

    @Override
    public boolean c() {
        return ((btn)this.a).fr();
    }

    @Override
    public void d() {
        ((btp)this.a).a(bsy.a, this.b.s());
        ((btn)this.a).c(bqq.a);
    }

    @Override
    public void e() {
        ((btp)this.a).a(bsy.a, cuq.l);
        if (this.d != null) {
            ((bsr)this.a).a(this.d, 1.0f, ((bsr)this.a).dR().i() * 0.2f + 0.9f);
        }
    }
}

