/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;

public class clv<E extends cln> {
    public static bvi<btn> a(int $$0) {
        return byu.a($$1 -> $$1.group($$1.b(ccs.ad), $$1.a(ccs.L)).apply((Applicative)$$1, ($$2, $$3) -> ($$4, $$5, $$6) -> {
            if (!$$5.eU().e()) {
                return false;
            }
            Optional $$7 = $$1.a($$3);
            if ($$7.isPresent() && ((cjh)$$7.get()).a((bsr)$$5, (double)$$0)) {
                return false;
            }
            $$2.b();
            return true;
        }));
    }
}

