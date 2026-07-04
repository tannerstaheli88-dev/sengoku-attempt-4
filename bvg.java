/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;

public class bvg {
    public static bvi<btn> a(ccs<?> $$0, int $$1) {
        return byu.a((byu.b<E> $$22) -> $$22.group($$22.a(ccs.o), $$22.c(ccs.ax), $$22.b($$0)).apply((Applicative)$$22, $$22.a(() -> "[BecomePassive if " + String.valueOf($$0) + " present]", ($$1, $$2, $$32) -> ($$3, $$4, $$5) -> {
            $$2.a(true, $$1);
            $$1.b();
            return true;
        })));
    }
}

