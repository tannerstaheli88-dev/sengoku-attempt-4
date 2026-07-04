/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class epx {
    private final dcg a;
    @Nullable
    private final epw b;
    private final jd c;
    private final jd.a d = new jd.a();

    public epx(dcg $$0, btp $$1) {
        this.a = $$0;
        dcw dcw2 = $$1.dO();
        if (dcw2 instanceof aqu) {
            aqu $$2 = (aqu)dcw2;
            this.b = $$2.H();
        } else {
            this.b = null;
        }
        this.c = $$1.do();
    }

    public epv a(int $$0, int $$1, int $$2) {
        jd.a $$3 = this.d.d($$0, $$1, $$2);
        if (this.b == null) {
            return eqa.b(this.a, (jd)$$3);
        }
        return this.b.a(this.a, $$3);
    }

    public dtc a(jd $$0) {
        return this.a.a_($$0);
    }

    public dcg a() {
        return this.a;
    }

    public jd b() {
        return this.c;
    }
}

