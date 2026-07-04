/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.StringArgumentType
 */
import com.mojang.brigadier.arguments.StringArgumentType;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public record asp(String a, wz b, atq c, Optional<atl> d) {
    public wz a(boolean $$0, wz $$1) {
        return xc.a(this.c.a(wz.b(this.a))).a($$2 -> $$2.a($$0 ? n.k : n.m).a(StringArgumentType.escapeIfRequired((String)this.a)).a(new xf(xf.a.a, wz.i().b(this.b).f("\n").b($$1))));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{asp.class, "id;title;source;knownPackInfo", "a", "b", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{asp.class, "id;title;source;knownPackInfo", "a", "b", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{asp.class, "id;title;source;knownPackInfo", "a", "b", "c", "d"}, this, $$0);
    }
}

