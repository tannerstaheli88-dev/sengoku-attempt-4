/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;

public interface erb {
    public jd a();

    public float b();

    public long c();

    public long d();

    public boolean g();

    public boolean i();

    public void b(boolean var1);

    public boolean l();

    public dcs o();

    public bqo q();

    public boolean r();

    default public void a(p $$0, dcy $$1) {
        $$0.a("Level spawn location", () -> p.a($$1, this.a()));
        $$0.a("Level time", () -> String.format(Locale.ROOT, "%d game time, %d day time", this.c(), this.d()));
    }
}

