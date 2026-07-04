/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;

public final class zn
extends Record
implements zg<zm> {
    private final aaj c;
    private static final int d = 0x100000;
    public static final yx<wk, zn> a = aaj.a((akr $$0) -> aak.a($$0, 0x100000), ad.a(Lists.newArrayList((Object[])new aaj.c[]{new aaj.c<vw, aah>(aah.b, aah.a), new aaj.c<vw, aaf>(aaf.b, aaf.a), new aaj.c<vw, aag>(aag.b, aag.a), new aaj.c<vw, aai>(aai.b, aai.a), new aaj.c<vw, aal>(aal.b, aal.a), new aaj.c<wk, aam>(aam.b, aam.a), new aaj.c<vw, aan>(aan.b, aan.a), new aaj.c<vw, aao>(aao.b, aao.a), new aaj.c<vw, aap>(aap.b, aap.a), new aaj.c<vw, aaq>(aaq.b, aaq.a), new aaj.c<vw, aar>(aar.b, aar.a), new aaj.c<vw, aas>(aas.b, aas.a), new aaj.c<vw, aat>(aat.b, aat.a), new aaj.c<vw, aau>(aau.b, aau.a), new aaj.c<vw, aav>(aav.b, aav.a), new aaj.c<vw, aaw>(aaw.b, aaw.a), new aaj.c<vw, aax>(aax.b, aax.a), new aaj.c<vw, aay>(aay.b, aay.a), new aaj.c<vw, aaz>(aaz.b, aaz.a)}), (? super T $$0) -> {})).a(zn::new, zn::b);
    public static final yx<vw, zn> b = aaj.a((akr $$0) -> aak.a($$0, 0x100000), List.of(new aaj.c<vw, aah>(aah.b, aah.a))).a(zn::new, zn::b);

    public zn(aaj $$0) {
        this.c = $$0;
    }

    @Override
    public zi<zn> a() {
        return zy.a;
    }

    @Override
    public void a(zm $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{zn.class, "payload", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{zn.class, "payload", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{zn.class, "payload", "c"}, this, $$0);
    }

    public aaj b() {
        return this.c;
    }
}

