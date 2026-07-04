/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public interface dbk {
    public static MapCodec<? extends dbj> a(jz<MapCodec<? extends dbj>> $$0) {
        jz.a($$0, "by_cost", dbl.b);
        jz.a($$0, "by_cost_with_difficulty", dbm.c);
        return jz.a($$0, "single", dbn.b);
    }
}

