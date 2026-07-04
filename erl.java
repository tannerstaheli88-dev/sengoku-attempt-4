/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Lifecycle
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Lifecycle;
import java.util.Locale;
import java.util.Set;
import javax.annotation.Nullable;

public interface erl {
    public static final int d = 19133;
    public static final int e = 19132;

    public ddr D();

    public void a(ddr var1);

    public boolean F();

    public Set<String> G();

    public Set<String> H();

    public void a(String var1, boolean var2);

    default public void a(p $$0) {
        $$0.a("Known server brands", () -> String.join((CharSequence)", ", this.G()));
        $$0.a("Removed feature flags", () -> String.join((CharSequence)", ", this.H()));
        $$0.a("Level was modded", () -> Boolean.toString(this.F()));
        $$0.a("Level storage version", () -> {
            int $$0 = this.x();
            return String.format(Locale.ROOT, "0x%05X - %s", $$0, this.f($$0));
        });
    }

    default public String f(int $$0) {
        switch ($$0) {
            case 19133: {
                return "Anvil";
            }
            case 19132: {
                return "McRegion";
            }
        }
        return "Unknown?";
    }

    @Nullable
    public ub E();

    public void a(@Nullable ub var1);

    public erk I();

    public dda J();

    public ub a(ka var1, @Nullable ub var2);

    public boolean l();

    public int x();

    public String e();

    public dct k();

    public void a(dct var1);

    public boolean m();

    public bqo q();

    public void a(bqo var1);

    public boolean r();

    public void d(boolean var1);

    public dcs o();

    @Nullable
    public ub w();

    public dxb.a C();

    public void a(dxb.a var1);

    public dzw y();

    public boolean z();

    public boolean A();

    public Lifecycle B();

    default public cpl K() {
        return this.D().b();
    }
}

