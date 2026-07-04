/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.Lifecycle
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class wx {
    public static final Codec<wx> a = RecordCodecBuilder.create($$02 -> $$02.group((App)wx$a.h.forGetter($$0 -> $$0.b), (App)Codec.STRING.fieldOf("value").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, wx::new));
    private final a b;
    private final String c;

    public wx(a $$0, String $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    public a a() {
        return this.b;
    }

    public String b() {
        return this.c;
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if ($$0 == null || this.getClass() != $$0.getClass()) {
            return false;
        }
        wx $$1 = (wx)$$0;
        return this.b == $$1.b && this.c.equals($$1.c);
    }

    public String toString() {
        return "ClickEvent{action=" + String.valueOf(this.b) + ", value='" + this.c + "'}";
    }

    public int hashCode() {
        int $$0 = this.b.hashCode();
        $$0 = 31 * $$0 + this.c.hashCode();
        return $$0;
    }

    public static final class a
    extends Enum<a>
    implements azk {
        public static final /* enum */ a a = new a("open_url", true);
        public static final /* enum */ a b = new a("open_file", false);
        public static final /* enum */ a c = new a("run_command", true);
        public static final /* enum */ a d = new a("suggest_command", true);
        public static final /* enum */ a e = new a("change_page", true);
        public static final /* enum */ a f = new a("copy_to_clipboard", true);
        public static final MapCodec<a> g;
        public static final MapCodec<a> h;
        private final boolean i;
        private final String j;
        private static final /* synthetic */ a[] k;

        public static a[] values() {
            return (a[])k.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0, boolean $$1) {
            this.j = $$0;
            this.i = $$1;
        }

        public boolean a() {
            return this.i;
        }

        @Override
        public String c() {
            return this.j;
        }

        public static DataResult<a> a(a $$0) {
            if (!$$0.a()) {
                return DataResult.error(() -> "Action not allowed: " + String.valueOf($$0));
            }
            return DataResult.success((Object)$$0, (Lifecycle)Lifecycle.stable());
        }

        private static /* synthetic */ a[] b() {
            return new a[]{a, b, c, d, e, f};
        }

        static {
            k = wx$a.b();
            g = azk.a(a::values).fieldOf("action");
            h = g.validate(a::a);
        }
    }
}

