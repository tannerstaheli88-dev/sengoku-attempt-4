/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;

public interface dcx
extends dci,
ddd {
    @Override
    default public long ak() {
        return this.A_().d();
    }

    public long G_();

    public eyp<dfy> P();

    private <T> eyt<T> a(jd $$0, T $$1, int $$2, eyx $$3) {
        return new eyt<T>($$1, $$0, this.A_().c() + (long)$$2, $$3, this.G_());
    }

    private <T> eyt<T> a(jd $$0, T $$1, int $$2) {
        return new eyt<T>($$1, $$0, this.A_().c() + (long)$$2, this.G_());
    }

    default public void a(jd $$0, dfy $$1, int $$2, eyx $$3) {
        this.P().a(this.a($$0, (Object)$$1, $$2, $$3));
    }

    default public void a(jd $$0, dfy $$1, int $$2) {
        this.P().a(this.a($$0, (Object)$$1, $$2));
    }

    public eyp<epd> O();

    default public void a(jd $$0, epd $$1, int $$2, eyx $$3) {
        this.O().a(this.a($$0, (Object)$$1, $$2, $$3));
    }

    default public void a(jd $$0, epd $$1, int $$2) {
        this.O().a(this.a($$0, (Object)$$1, $$2));
    }

    public erb A_();

    public bqp d_(jd var1);

    @Nullable
    public MinecraftServer o();

    default public bqo al() {
        return this.A_().q();
    }

    public dvc N();

    @Override
    default public boolean b(int $$0, int $$1) {
        return this.N().b($$0, $$1);
    }

    public ayw E_();

    default public void b(jd $$0, dfy $$1) {
    }

    default public void a(ji $$0, dtc $$1, jd $$2, jd $$3, int $$4, int $$5) {
        eqi.a(this, $$0, $$1, $$2, $$3, $$4, $$5 - 1);
    }

    default public void a(@Nullable cmx $$0, jd $$1, avo $$2, avq $$3) {
        this.a($$0, $$1, $$2, $$3, 1.0f, 1.0f);
    }

    public void a(@Nullable cmx var1, jd var2, avo var3, avq var4, float var5, float var6);

    public void a(lk var1, double var2, double var4, double var6, double var8, double var10, double var12);

    public void a(@Nullable cmx var1, int var2, jd var3, int var4);

    default public void c(int $$0, jd $$1, int $$2) {
        this.a(null, $$0, $$1, $$2);
    }

    public void a(jm<dxz> var1, exc var2, dxz.a var3);

    default public void a(@Nullable bsr $$0, jm<dxz> $$1, exc $$2) {
        this.a($$1, $$2, new dxz.a($$0, null));
    }

    default public void a(@Nullable bsr $$0, jm<dxz> $$1, jd $$2) {
        this.a($$1, $$2, new dxz.a($$0, null));
    }

    default public void a(jm<dxz> $$0, jd $$1, dxz.a $$2) {
        this.a($$0, exc.b($$1), $$2);
    }

    default public void a(akq<dxz> $$0, jd $$1, dxz.a $$2) {
        this.a(this.H_().d(lu.G).g($$0), $$1, $$2);
    }
}

