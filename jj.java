/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.Set;

public final class jj
extends Enum<jj> {
    public static final /* enum */ jj a = new jj(ji.c);
    public static final /* enum */ jj b = new jj(ji.c, ji.f);
    public static final /* enum */ jj c = new jj(ji.f);
    public static final /* enum */ jj d = new jj(ji.d, ji.f);
    public static final /* enum */ jj e = new jj(ji.d);
    public static final /* enum */ jj f = new jj(ji.d, ji.e);
    public static final /* enum */ jj g = new jj(ji.e);
    public static final /* enum */ jj h = new jj(ji.c, ji.e);
    private final Set<ji> i;
    private final kh j;
    private static final /* synthetic */ jj[] k;

    public static jj[] values() {
        return (jj[])k.clone();
    }

    public static jj valueOf(String $$0) {
        return Enum.valueOf(jj.class, $$0);
    }

    private jj(ji ... $$0) {
        this.i = Sets.immutableEnumSet(Arrays.asList($$0));
        this.j = new kh(0, 0, 0);
        for (ji $$1 : $$0) {
            this.j.u(this.j.u() + $$1.j()).t(this.j.v() + $$1.k()).s(this.j.w() + $$1.l());
        }
    }

    public Set<ji> a() {
        return this.i;
    }

    public int b() {
        return this.j.u();
    }

    public int c() {
        return this.j.w();
    }

    private static /* synthetic */ jj[] d() {
        return new jj[]{a, b, c, d, e, f, g, h};
    }

    static {
        k = jj.d();
    }
}

