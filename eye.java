/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public interface eye {
    public int a();

    public void a(int var1);

    default public int b(int $$0) {
        int $$1 = this.a() + $$0;
        this.a($$1);
        return $$1;
    }

    default public int b() {
        return this.b(1);
    }

    default public void c() {
        this.a(0);
    }

    public boolean d();

    public void e();

    public void f();

    @Nullable
    public wz g();

    public void a(@Nullable wz var1);

    public void a(@Nullable yp var1);
}

