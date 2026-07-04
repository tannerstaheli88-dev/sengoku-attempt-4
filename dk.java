/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  io.netty.buffer.ByteBuf
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import javax.annotation.Nullable;

public final class dk
extends Record {
    private final ub c;
    public static final Codec<dk> a = uz.j.xmap(dk::new, dk::a);
    public static final yx<ByteBuf, dk> b = yv.o.a(dk::new, dk::a);

    public dk(ub $$0) {
        this.c = $$0;
    }

    public boolean a(cuq $$0) {
        cxh $$1 = $$0.a(kq.b, cxh.a);
        return $$1.b(this.c);
    }

    public boolean a(bsr $$0) {
        return this.a(dk.b($$0));
    }

    public boolean a(@Nullable uy $$0) {
        return $$0 != null && uq.a((uy)this.c, $$0, true);
    }

    public static ub b(bsr $$0) {
        cuq $$2;
        ub $$1 = $$0.f(new ub());
        if ($$0 instanceof cmx && !($$2 = ((cmx)$$0).fY().f()).e()) {
            $$1.a("SelectedItem", $$2.a($$0.dQ()));
        }
        return $$1;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dk.class, "tag", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dk.class, "tag", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dk.class, "tag", "c"}, this, $$0);
    }

    public ub a() {
        return this.c;
    }
}

