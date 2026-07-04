/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;

public class cls {
    public static bvi<btn> a() {
        return byu.a((byu.b<E> $$0) -> $$0.group($$0.b(ccs.o), $$0.a(ccs.ah)).apply((Applicative)$$0, ($$1, $$2) -> ($$3, $$4, $$5) -> {
            btn $$6 = (btn)$$0.b($$1);
            if ($$6.am() == bsx.Z && $$6.ex()) {
                $$2.a(true, clo.d.a($$4.dO().z));
            }
            return true;
        }));
    }
}

