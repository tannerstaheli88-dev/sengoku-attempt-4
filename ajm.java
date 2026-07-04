/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
import io.netty.buffer.ByteBuf;

public class ajm
implements zg<ajl> {
    public static final yx<ByteBuf, ajm> a = zg.a(ajm::a, ajm::new);
    private final long b;

    public ajm(long $$0) {
        this.b = $$0;
    }

    private ajm(ByteBuf $$0) {
        this.b = $$0.readLong();
    }

    @Override
    private void a(ByteBuf $$0) {
        $$0.writeLong(this.b);
    }

    @Override
    public zi<ajm> a() {
        return ajk.b;
    }

    @Override
    public void a(ajl $$0) {
        $$0.a(this);
    }

    public long b() {
        return this.b;
    }
}

