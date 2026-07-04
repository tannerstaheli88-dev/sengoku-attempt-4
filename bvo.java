/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class bvo
extends bvh<cgy> {
    private static final int c = 60;
    private static final int d = 100;
    private int e;

    public bvo() {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.m, (Object)((Object)cct.b)), 100);
    }

    @Override
    protected boolean a(aqu $$0, cgy $$1) {
        return $$1.at() == bua.a;
    }

    @Override
    protected boolean a(aqu $$0, cgy $$1, long $$2) {
        return this.e < 60;
    }

    @Override
    protected void b(aqu $$0, cgy $$1, long $$2) {
        if ($$1.bj()) {
            return;
        }
        $$1.b(bua.i);
        this.e = 0;
    }

    @Override
    protected void c(aqu $$0, cgy $$1, long $$2) {
        $$1.b(bua.a);
    }

    @Override
    protected void d(aqu $$0, cgy $$1, long $$2) {
        ++this.e;
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.c(aqu2, (cgy)btn2, l2);
    }

    @Override
    protected /* synthetic */ void c(aqu aqu2, btn btn2, long l2) {
        this.d(aqu2, (cgy)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (cgy)btn2, l2);
    }
}

