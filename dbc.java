/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;

public final class dbc
extends Record
implements das {
    private final akr d;
    private static final Logger e = LogUtils.getLogger();
    public static final MapCodec<dbc> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)akr.a.fieldOf("function").forGetter(dbc::b)).apply((Applicative)$$0, dbc::new));

    public dbc(akr $$0) {
        this.d = $$0;
    }

    @Override
    public void a(aqu $$0, int $$1, dab $$2, bsr $$3, exc $$4) {
        MinecraftServer $$5 = $$0.o();
        alg $$6 = $$5.aF();
        Optional<ig<et>> $$7 = $$6.a(this.d);
        if ($$7.isPresent()) {
            et $$8 = $$5.aI().a(2).a().a($$3).a($$0).a($$4).a($$3.bN());
            $$6.a($$7.get(), $$8);
        } else {
            e.error("Enchantment run_function effect failed for non-existent function {}", (Object)this.d);
        }
    }

    public MapCodec<dbc> a() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dbc.class, "function", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dbc.class, "function", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dbc.class, "function", "d"}, this, $$0);
    }

    public akr b() {
        return this.d;
    }
}

