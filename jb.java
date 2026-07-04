/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Iterator;

public record jb(jd b, jd c) implements Iterable<jd>
{
    private final jd b;
    private final jd c;
    public static final yx<ByteBuf, jb> a = new yx<ByteBuf, jb>(){

        public jb a(ByteBuf $$0) {
            return new jb(vw.b($$0), vw.b($$0));
        }

        public void a(ByteBuf $$0, jb $$1) {
            vw.a($$0, $$1.f());
            vw.a($$0, $$1.g());
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((ByteBuf)object, (jb)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((ByteBuf)object);
        }
    };

    public jb(jd $$0, jd $$1) {
        this.b = jd.a($$0, $$1);
        this.c = jd.b($$0, $$1);
    }

    public static jb a(jd $$0) {
        return new jb($$0, $$0);
    }

    public static jb a(jd $$0, jd $$1) {
        return new jb($$0, $$1);
    }

    public jb b(jd $$0) {
        return new jb(jd.a(this.b, $$0), jd.b(this.c, $$0));
    }

    public boolean a() {
        return this.b.equals(this.c);
    }

    public boolean c(jd $$0) {
        return $$0.u() >= this.b.u() && $$0.v() >= this.b.v() && $$0.w() >= this.b.w() && $$0.u() <= this.c.u() && $$0.v() <= this.c.v() && $$0.w() <= this.c.w();
    }

    public ewx b() {
        return ewx.a(this.b, this.c);
    }

    @Override
    public Iterator<jd> iterator() {
        return jd.c(this.b, this.c).iterator();
    }

    public int c() {
        return this.c.u() - this.b.u() + 1;
    }

    public int d() {
        return this.c.v() - this.b.v() + 1;
    }

    public int e() {
        return this.c.w() - this.b.w() + 1;
    }

    public jb a(ji $$0, int $$1) {
        if ($$1 == 0) {
            return this;
        }
        if ($$0.f() == ji.b.a) {
            return jb.a(this.b, jd.b(this.b, this.c.a($$0, $$1)));
        }
        return jb.a(jd.a(this.b.a($$0, $$1), this.c), this.c);
    }

    public jb b(ji $$0, int $$1) {
        if ($$1 == 0) {
            return this;
        }
        return new jb(this.b.a($$0, $$1), this.c.a($$0, $$1));
    }

    public jb a(kh $$0) {
        return new jb(this.b.a($$0), this.c.a($$0));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{jb.class, "min;max", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{jb.class, "min;max", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{jb.class, "min;max", "b", "c"}, this, $$0);
    }

    public jd f() {
        return this.b;
    }

    public jd g() {
        return this.c;
    }
}

