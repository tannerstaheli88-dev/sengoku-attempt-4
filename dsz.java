/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;

public class dsz {
    public static final int a = 12;
    private final dcw b;
    private final jd c;
    private final boolean d;
    private final jd e;
    private final ji f;
    private final List<jd> g = Lists.newArrayList();
    private final List<jd> h = Lists.newArrayList();
    private final ji i;

    public dsz(dcw $$0, jd $$1, ji $$2, boolean $$3) {
        this.b = $$0;
        this.c = $$1;
        this.i = $$2;
        this.d = $$3;
        if ($$3) {
            this.f = $$2;
            this.e = $$1.a($$2);
        } else {
            this.f = $$2.g();
            this.e = $$1.a($$2, 2);
        }
    }

    public boolean a() {
        this.g.clear();
        this.h.clear();
        dtc $$0 = this.b.a_(this.e);
        if (!dsv.a($$0, this.b, this.e, this.f, false, this.i)) {
            if (this.d && $$0.o() == epj.b) {
                this.h.add(this.e);
                return true;
            }
            return false;
        }
        if (!this.a(this.e, this.f)) {
            return false;
        }
        for (int $$1 = 0; $$1 < this.g.size(); ++$$1) {
            jd $$2 = this.g.get($$1);
            if (!dsz.a(this.b.a_($$2)) || this.a($$2)) continue;
            return false;
        }
        return true;
    }

    private static boolean a(dtc $$0) {
        return $$0.a(dga.hV) || $$0.a(dga.pg);
    }

    private static boolean a(dtc $$0, dtc $$1) {
        if ($$0.a(dga.pg) && $$1.a(dga.hV)) {
            return false;
        }
        if ($$0.a(dga.hV) && $$1.a(dga.pg)) {
            return false;
        }
        return dsz.a($$0) || dsz.a($$1);
    }

    private boolean a(jd $$0, ji $$1) {
        dtc $$2 = this.b.a_($$0);
        if ($$2.i()) {
            return true;
        }
        if (!dsv.a($$2, this.b, $$0, this.f, false, $$1)) {
            return true;
        }
        if ($$0.equals(this.c)) {
            return true;
        }
        if (this.g.contains($$0)) {
            return true;
        }
        int $$3 = 1;
        if ($$3 + this.g.size() > 12) {
            return false;
        }
        while (dsz.a($$2)) {
            jd $$4 = $$0.a(this.f.g(), $$3);
            dtc $$5 = $$2;
            $$2 = this.b.a_($$4);
            if ($$2.i() || !dsz.a($$5, $$2) || !dsv.a($$2, this.b, $$4, this.f, false, this.f.g()) || $$4.equals(this.c)) break;
            if (++$$3 + this.g.size() <= 12) continue;
            return false;
        }
        int $$6 = 0;
        for (int $$7 = $$3 - 1; $$7 >= 0; --$$7) {
            this.g.add($$0.a(this.f.g(), $$7));
            ++$$6;
        }
        int $$8 = 1;
        while (true) {
            jd $$9;
            int $$10;
            if (($$10 = this.g.indexOf($$9 = $$0.a(this.f, $$8))) > -1) {
                this.a($$6, $$10);
                for (int $$11 = 0; $$11 <= $$10 + $$6; ++$$11) {
                    jd $$12 = this.g.get($$11);
                    if (!dsz.a(this.b.a_($$12)) || this.a($$12)) continue;
                    return false;
                }
                return true;
            }
            $$2 = this.b.a_($$9);
            if ($$2.i()) {
                return true;
            }
            if (!dsv.a($$2, this.b, $$9, this.f, true, this.f) || $$9.equals(this.c)) {
                return false;
            }
            if ($$2.o() == epj.b) {
                this.h.add($$9);
                return true;
            }
            if (this.g.size() >= 12) {
                return false;
            }
            this.g.add($$9);
            ++$$6;
            ++$$8;
        }
    }

    private void a(int $$0, int $$1) {
        ArrayList $$2 = Lists.newArrayList();
        ArrayList $$3 = Lists.newArrayList();
        ArrayList $$4 = Lists.newArrayList();
        $$2.addAll(this.g.subList(0, $$1));
        $$3.addAll(this.g.subList(this.g.size() - $$0, this.g.size()));
        $$4.addAll(this.g.subList($$1, this.g.size() - $$0));
        this.g.clear();
        this.g.addAll($$2);
        this.g.addAll($$3);
        this.g.addAll($$4);
    }

    private boolean a(jd $$0) {
        dtc $$1 = this.b.a_($$0);
        for (ji $$2 : ji.values()) {
            jd $$3;
            dtc $$4;
            if ($$2.o() == this.f.o() || !dsz.a($$4 = this.b.a_($$3 = $$0.a($$2)), $$1) || this.a($$3, $$2)) continue;
            return false;
        }
        return true;
    }

    public ji b() {
        return this.f;
    }

    public List<jd> c() {
        return this.g;
    }

    public List<jd> d() {
        return this.h;
    }
}

