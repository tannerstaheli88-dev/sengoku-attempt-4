/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  javax.annotation.Nullable
 */
import io.netty.buffer.ByteBuf;
import java.util.function.Function;
import javax.annotation.Nullable;

public interface wh<T extends wf> {
    public vu a();

    public zh b();

    public yx<ByteBuf, zg<? super T>> c();

    @Nullable
    public zf d();

    public static interface wh$a<T extends wf, B extends ByteBuf> {
        public wh<T> a(Function<ByteBuf, B> var1);

        public vu a();

        public zh b();

        @azt
        public void a(a var1);

        @FunctionalInterface
        public static interface a {
            public void accept(zi<?> var1, int var2);
        }
    }
}

