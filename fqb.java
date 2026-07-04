/*
 * Decompiled with CFR 0.152.
 */
public class fqb
extends fim {
    private static final akr a = akr.b("widget/page_forward_highlighted");
    private static final akr b = akr.b("widget/page_forward");
    private static final akr c = akr.b("widget/page_backward_highlighted");
    private static final akr d = akr.b("widget/page_backward");
    private final boolean u;
    private final boolean v;

    public fqb(int $$0, int $$1, boolean $$2, fim.c $$3, boolean $$4) {
        super($$0, $$1, 23, 13, wy.a, $$3, q);
        this.u = $$2;
        this.v = $$4;
    }

    @Override
    public void b(fhz $$0, int $$1, int $$2, float $$3) {
        akr $$5;
        if (this.u) {
            akr $$4 = this.B() ? a : b;
        } else {
            $$5 = this.B() ? c : d;
        }
        $$0.a($$5, this.D(), this.E(), 23, 13);
    }

    @Override
    public void a(gvf $$0) {
        if (this.v) {
            $$0.a(gtv.a(avp.cy, 1.0f));
        }
    }
}

