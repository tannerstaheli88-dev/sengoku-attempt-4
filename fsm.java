/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class fsm {
    private final gaa a;
    private final gai b;
    private final Predicate<gad.a> c;
    @Nullable
    private xu d = null;
    private int e;
    private int f;
    @Nullable
    private xp g;

    public fsm(gao $$0, Predicate<gad.a> $$1) {
        this.a = $$0.b();
        this.b = new gai($$0.a().b().leadingContextMessageCount());
        this.c = $$1;
        this.e = this.a.b();
    }

    public void a(int $$0, a $$1) {
        gac $$3;
        int $$2 = 0;
        while ($$2 < $$0 && ($$3 = this.a.b(this.e)) != null) {
            gad.a $$5;
            int $$4 = this.e--;
            if (!($$3 instanceof gad.a) || ($$5 = (gad.a)$$3).g().equals(this.g)) continue;
            if (this.a($$1, $$5)) {
                if (this.f > 0) {
                    $$1.a(wz.a("gui.chatSelection.fold", this.f));
                    this.f = 0;
                }
                $$1.a($$4, $$5);
                ++$$2;
            } else {
                ++this.f;
            }
            this.g = $$5.g();
        }
    }

    private boolean a(a $$0, gad.a $$1) {
        xp $$2 = $$1.g();
        boolean $$3 = this.b.b($$2);
        if (this.c.test($$1)) {
            this.b.a($$2);
            if (this.d != null && !this.d.a($$2.k())) {
                $$0.a(wz.a("gui.chatSelection.join", new Object[]{$$1.f().getName()}).a(n.o));
            }
            this.d = $$2.k();
            return true;
        }
        return $$3;
    }

    public static interface a {
        public void a(int var1, gad.a var2);

        public void a(wz var1);
    }
}

