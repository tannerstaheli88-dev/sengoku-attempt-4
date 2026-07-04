/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.Map;

public record zo(Map<String, String> b) implements zg<zm>
{
    private static final int c = 128;
    private static final int d = 4096;
    private static final int e = 32;
    private static final yx<ByteBuf, Map<String, String>> f = yv.a(HashMap::new, yv.b(128), yv.b(4096), 32);
    public static final yx<ByteBuf, zo> a = yx.a(f, zo::b, zo::new);

    @Override
    public zi<zo> a() {
        return zy.b;
    }

    @Override
    public void a(zm $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{zo.class, "details", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{zo.class, "details", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{zo.class, "details", "b"}, this, $$0);
    }
}

