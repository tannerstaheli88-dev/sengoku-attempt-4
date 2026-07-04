/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;
import java.util.UUID;

public class bxx {
    public static bvi<btn> a() {
        return byu.a((byu.b<E> $$0) -> $$0.group($$0.b(ccs.ab)).apply((Applicative)$$0, $$1 -> ($$2, $$3, $$4) -> {
            Optional.ofNullable($$2.a((UUID)$$0.b($$1))).map($$0 -> {
                btn $$1;
                return $$0 instanceof btn ? ($$1 = (btn)$$0) : null;
            }).filter(btn::ex).filter($$1 -> $$1.am() != bsx.by || $$2.ab().b(dcs.N)).ifPresent($$1 -> $$1.b());
            return true;
        }));
    }
}

