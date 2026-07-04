/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;
import net.minecraft.server.MinecraftServer;

public class bvd {
    public static bvi<cmk> a() {
        return byu.a((byu.b<E> $$0) -> $$0.group($$0.b(ccs.d), $$0.a(ccs.c)).apply((Applicative)$$0, ($$1, $$2) -> ($$3, $$4, $$5) -> {
            jl $$6 = (jl)$$0.b($$1);
            if (!$$6.b().a($$4.dm(), 2.0) && !$$4.gu()) {
                return false;
            }
            $$1.b();
            $$2.a($$6);
            $$3.a((bsr)$$4, (byte)14);
            if ($$4.gv().b() != cmn.b) {
                return true;
            }
            MinecraftServer $$7 = $$3.o();
            Optional.ofNullable($$7.a($$6.a())).flatMap($$1 -> $$1.y().c($$6.b())).flatMap($$0 -> lt.x.t().filter($$1 -> $$1.b().test((jm<cev>)$$0)).findFirst()).ifPresent($$2 -> {
                $$4.a($$4.gv().a((cmn)$$2));
                $$4.a($$3);
            });
            return true;
        }));
    }
}

