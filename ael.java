/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class ael
implements zg<abu> {
    public static final yx<vw, ael> a = zg.a(ael::a, ael::new);
    @Nullable
    private final akr b;

    public ael(@Nullable akr $$0) {
        this.b = $$0;
    }

    private ael(vw $$0) {
        this.b = $$0.c(vw::q);
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b, vw::a);
    }

    @Override
    public zi<ael> a() {
        return agg.ao;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Nullable
    public akr b() {
        return this.b;
    }
}

