/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.Locale;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;

public interface erk
extends erm {
    public String e();

    public void a(boolean var1);

    public int j();

    public void c(int var1);

    public void b(int var1);

    public int h();

    @Override
    default public void a(p $$0, dcy $$1) {
        erm.super.a($$0, $$1);
        $$0.a("Level name", this::e);
        $$0.a("Level game mode", () -> String.format(Locale.ROOT, "Game mode: %s (ID %d). Hardcore: %b. Commands: %b", this.k().b(), this.k().a(), this.l(), this.m()));
        $$0.a("Level weather", () -> String.format(Locale.ROOT, "Rain time: %d (now: %b), thunder time: %d (now: %b)", this.j(), this.i(), this.h(), this.g()));
    }

    public int f();

    public void a(int var1);

    public int t();

    public void d(int var1);

    public int u();

    public void e(int var1);

    @Nullable
    public UUID v();

    public void a(UUID var1);

    public dct k();

    public void a(dut.c var1);

    public dut.c p();

    public boolean n();

    public void c(boolean var1);

    public boolean m();

    public void a(dct var1);

    public ewp<MinecraftServer> s();

    public void a(long var1);

    public void b(long var1);
}

