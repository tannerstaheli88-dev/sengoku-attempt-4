/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class bza<E extends cmb>
extends bvh<E> {
    public bza(int $$0) {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.o, (Object)((Object)cct.b), ccs.m, (Object)((Object)cct.b)), $$0);
    }

    @Override
    protected boolean a(aqu $$0, E $$1, long $$2) {
        return ((bsr)$$1).dK() == null;
    }

    @Override
    protected boolean a(aqu $$0, E $$1) {
        return ((bsr)$$1).aF() || ((bsr)$$1).bf() || ((bsr)$$1).bt();
    }

    @Override
    protected void b(aqu $$0, E $$1, long $$2) {
        if (((bsr)$$1).aF()) {
            ((bsr)$$1).b(bua.o);
            ((bsr)$$1).a(avp.BL, 5.0f, 1.0f);
        } else {
            ((bsr)$$1).a(avp.BG, 5.0f, 1.0f);
            this.c($$0, $$1, $$2);
        }
    }

    @Override
    protected void c(aqu $$0, E $$1, long $$2) {
        if (((bsr)$$1).dK() == null) {
            ((btn)$$1).a(bsr.c.b);
        }
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.c(aqu2, (cmb)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (E)((cmb)btn2), l2);
    }
}

