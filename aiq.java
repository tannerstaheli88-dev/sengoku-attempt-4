/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  io.netty.buffer.ByteBuf
 */
import com.mojang.authlib.GameProfile;
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aiq
extends Record
implements zg<aio> {
    private final GameProfile b;
    @Deprecated(forRemoval=true)
    private final boolean c;
    public static final yx<ByteBuf, aiq> a = yx.a(yv.u, aiq::b, yv.b, aiq::e, aiq::new);

    public aiq(GameProfile $$0, @Deprecated(forRemoval=true) boolean $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    public zi<aiq> a() {
        return aiu.b;
    }

    @Override
    public void a(aio $$0) {
        $$0.a(this);
    }

    @Override
    public boolean d() {
        return true;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aiq.class, "gameProfile;strictErrorHandling", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aiq.class, "gameProfile;strictErrorHandling", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aiq.class, "gameProfile;strictErrorHandling", "b", "c"}, this, $$0);
    }

    public GameProfile b() {
        return this.b;
    }

    @Deprecated(forRemoval=true)
    public boolean e() {
        return this.c;
    }
}

