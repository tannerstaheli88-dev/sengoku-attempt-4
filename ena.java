/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class ena
extends enq {
    private static final Logger c = LogUtils.getLogger();
    public static final MapCodec<ena> a = MapCodec.unit(() -> b);
    public static final ena b = new ena();

    private ena() {
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @Nullable
    public ent.c a(dcz $$0, jd $$1, jd $$2, ent.c $$3, ent.c $$4, enp $$5) {
        void $$11;
        dtc $$6 = $$4.b();
        if (!$$6.a(dga.pb)) {
            return $$4;
        }
        if ($$4.c() == null) {
            c.warn("Jigsaw block at {} is missing nbt, will not replace", (Object)$$1);
            return $$4;
        }
        String $$7 = $$4.c().l("final_state");
        try {
            gn.a $$8 = gn.a($$0.a(lu.f), $$7, true);
            dtc $$9 = $$8.a();
        }
        catch (CommandSyntaxException $$10) {
            c.error("Failed to parse jigsaw replacement state '{}' at {}: {}", new Object[]{$$7, $$1, $$10.getMessage()});
            return null;
        }
        if ($$11.a(dga.kN)) {
            return null;
        }
        return new ent.c($$4.a(), (dtc)$$11, null);
    }

    @Override
    protected ens<?> a() {
        return ens.h;
    }
}

