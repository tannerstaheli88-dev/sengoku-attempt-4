/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Sets;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;

public class err {
    private final eru a;
    private final ayw b;
    private final jn.a c;
    private final Set<c<?>> d = Sets.newLinkedHashSet();

    err(eru $$0, ayw $$1, jn.a $$2) {
        this.a = $$0;
        this.b = $$1;
        this.c = $$2;
    }

    public boolean a(euk<?> $$0) {
        return this.a.a($$0);
    }

    public <T> T b(euk<T> $$0) {
        return this.a.b($$0);
    }

    public void a(akr $$0, Consumer<cuq> $$1) {
        this.a.a($$0, $$1);
    }

    @Nullable
    public <T> T c(euk<T> $$0) {
        return this.a.d($$0);
    }

    public boolean a(c<?> $$0) {
        return this.d.contains($$0);
    }

    public boolean b(c<?> $$0) {
        return this.d.add($$0);
    }

    public void c(c<?> $$0) {
        this.d.remove($$0);
    }

    public jn.a a() {
        return this.c;
    }

    public ayw b() {
        return this.b;
    }

    public float c() {
        return this.a.b();
    }

    public aqu d() {
        return this.a.a();
    }

    public static c<erw> a(erw $$0) {
        return new c<erw>(ert.c, $$0);
    }

    public static c<evc> a(evc $$0) {
        return new c<evc>(ert.a, $$0);
    }

    public static c<etf> a(etf $$0) {
        return new c<etf>(ert.b, $$0);
    }

    public record c<T>(ert<T> a, T b) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "type;value", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "type;value", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "type;value", "a", "b"}, this, $$0);
        }
    }

    public static final class b
    extends Enum<b>
    implements azk {
        public static final /* enum */ b a = new b("this", eun.a);
        public static final /* enum */ b b = new b("attacker", eun.d);
        public static final /* enum */ b c = new b("direct_attacker", eun.e);
        public static final /* enum */ b d = new b("attacking_player", eun.b);
        public static final azk.a<b> e;
        private final String f;
        private final euk<? extends bsr> g;
        private static final /* synthetic */ b[] h;

        public static b[] values() {
            return (b[])h.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(String $$0, euk<? extends bsr> $$1) {
            this.f = $$0;
            this.g = $$1;
        }

        public euk<? extends bsr> a() {
            return this.g;
        }

        public static b a(String $$0) {
            b $$1 = e.a($$0);
            if ($$1 != null) {
                return $$1;
            }
            throw new IllegalArgumentException("Invalid entity target " + $$0);
        }

        @Override
        public String c() {
            return this.f;
        }

        private static /* synthetic */ b[] b() {
            return new b[]{a, b, c, d};
        }

        static {
            h = err$b.b();
            e = azk.a(b::values);
        }
    }

    public static class a {
        private final eru a;
        @Nullable
        private ayw b;

        public a(eru $$0) {
            this.a = $$0;
        }

        public a a(long $$0) {
            if ($$0 != 0L) {
                this.b = ayw.a($$0);
            }
            return this;
        }

        public a a(ayw $$0) {
            this.b = $$0;
            return this;
        }

        public aqu a() {
            return this.a.a();
        }

        public err a(Optional<akr> $$0) {
            aqu $$1 = this.a();
            MinecraftServer $$2 = $$1.o();
            ayw $$3 = Optional.ofNullable(this.b).or(() -> $$0.map($$1::a)).orElseGet($$1::E_);
            return new err(this.a, $$3, $$2.be().b());
        }
    }
}

