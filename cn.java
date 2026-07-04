/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.util.List;
import java.util.function.Function;

public abstract class cn
implements dw<dai> {
    private final List<bq> a;

    protected cn(List<bq> $$0) {
        this.a = $$0;
    }

    public static <T extends cn> Codec<T> a(Function<List<bq>, T> $$0) {
        return bq.a.listOf().xmap($$0, cn::b);
    }

    protected List<bq> b() {
        return this.a;
    }

    @Override
    public boolean a(cuq $$0, dai $$1) {
        for (bq $$2 : this.a) {
            if ($$2.a($$1)) continue;
            return false;
        }
        return true;
    }

    public static a a(List<bq> $$0) {
        return new a($$0);
    }

    public static b b(List<bq> $$0) {
        return new b($$0);
    }

    public static class a
    extends cn {
        public static final Codec<a> a = cn$a.a(a::new);

        protected a(List<bq> $$0) {
            super($$0);
        }

        @Override
        public kp<dai> a() {
            return kq.k;
        }
    }

    public static class b
    extends cn {
        public static final Codec<b> a = b.a(b::new);

        protected b(List<bq> $$0) {
            super($$0);
        }

        @Override
        public kp<dai> a() {
            return kq.y;
        }
    }
}

