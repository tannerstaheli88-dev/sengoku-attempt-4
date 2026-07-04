/*
 * Decompiled with CFR 0.152.
 */
import java.util.Optional;

public class bvs
implements bwv {
    private final bsr a;
    private final boolean b;

    public bvs(bsr $$0, boolean $$1) {
        this.a = $$0;
        this.b = $$1;
    }

    @Override
    public exc a() {
        return this.b ? this.a.dm().b(0.0, this.a.cL(), 0.0) : this.a.dm();
    }

    @Override
    public jd b() {
        return this.a.do();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean a(btn $$0) {
        void $$2;
        bsr bsr2 = this.a;
        if (!(bsr2 instanceof btn)) {
            return true;
        }
        btn $$1 = (btn)bsr2;
        if (!$$2.bE()) {
            return false;
        }
        Optional<ccu> $$3 = $$0.dT().c(ccs.h);
        return $$3.isPresent() && $$3.get().a((btn)$$2);
    }

    public bsr c() {
        return this.a;
    }

    public String toString() {
        return "EntityTracker for " + String.valueOf(this.a);
    }
}

