/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList$Builder
 */
import com.google.common.collect.ImmutableList;

public class fux
extends fww {
    private static final String a = "chest_bottom";
    private static final String b = "chest_lid";
    private static final String f = "chest_lock";

    public fux(fyk $$0) {
        super($$0);
    }

    @Override
    protected ImmutableList.Builder<fyk> a(fyk $$0) {
        ImmutableList.Builder<fyk> $$1 = super.a($$0);
        $$1.add((Object)$$0.b(a));
        $$1.add((Object)$$0.b(b));
        $$1.add((Object)$$0.b(f));
        return $$1;
    }

    public static fyq a() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        fww.a($$1);
        $$1.a(a, fyp.c().a(0, 76).a(0.0f, 0.0f, 0.0f, 12.0f, 8.0f, 12.0f), fym.a(-2.0f, -10.1f, -6.0f, 0.0f, -1.5707964f, 0.0f));
        $$1.a(b, fyp.c().a(0, 59).a(0.0f, 0.0f, 0.0f, 12.0f, 4.0f, 12.0f), fym.a(-2.0f, -14.1f, -6.0f, 0.0f, -1.5707964f, 0.0f));
        $$1.a(f, fyp.c().a(0, 59).a(0.0f, 0.0f, 0.0f, 2.0f, 4.0f, 1.0f), fym.a(-1.0f, -11.1f, -1.0f, 0.0f, -1.5707964f, 0.0f));
        return fyq.a($$0, 128, 128);
    }
}

