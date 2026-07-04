/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;

public abstract class dbx
implements es {
    private static final SimpleDateFormat b = new SimpleDateFormat("HH:mm:ss");
    private static final wz c = wz.b("@");
    private long d = -1L;
    private boolean e = true;
    private int f;
    private boolean g = true;
    @Nullable
    private wz h;
    private String i = "";
    @Nullable
    private wz j;

    public int k() {
        return this.f;
    }

    public void a(int $$0) {
        this.f = $$0;
    }

    public wz l() {
        return this.h == null ? wy.a : this.h;
    }

    public ub a(ub $$0, jo.a $$1) {
        $$0.a("Command", this.i);
        $$0.a("SuccessCount", this.f);
        if (this.j != null) {
            $$0.a("CustomName", wz.a.a(this.j, $$1));
        }
        $$0.a("TrackOutput", this.g);
        if (this.h != null && this.g) {
            $$0.a("LastOutput", wz.a.a(this.h, $$1));
        }
        $$0.a("UpdateLastExecution", this.e);
        if (this.e && this.d > 0L) {
            $$0.a("LastExecution", this.d);
        }
        return $$0;
    }

    public void b(ub $$0, jo.a $$1) {
        this.i = $$0.l("Command");
        this.f = $$0.h("SuccessCount");
        if ($$0.b("CustomName", 8)) {
            this.b(dqh.a($$0.l("CustomName"), $$1));
        } else {
            this.b(null);
        }
        if ($$0.b("TrackOutput", 1)) {
            this.g = $$0.q("TrackOutput");
        }
        if ($$0.b("LastOutput", 8) && this.g) {
            try {
                this.h = wz.a.a($$0.l("LastOutput"), $$1);
            }
            catch (Throwable $$2) {
                this.h = wz.b($$2.getMessage());
            }
        } else {
            this.h = null;
        }
        if ($$0.e("UpdateLastExecution")) {
            this.e = $$0.q("UpdateLastExecution");
        }
        this.d = this.e && $$0.e("LastExecution") ? $$0.i("LastExecution") : -1L;
    }

    public void a(String $$0) {
        this.i = $$0;
        this.f = 0;
    }

    public String m() {
        return this.i;
    }

    public boolean a(dcw $$02) {
        if ($$02.B || $$02.Z() == this.d) {
            return false;
        }
        if ("Searge".equalsIgnoreCase(this.i)) {
            this.h = wz.b("#itzlipofutzli");
            this.f = 1;
            return true;
        }
        this.f = 0;
        MinecraftServer $$12 = this.e().o();
        if ($$12.q() && !azl.b(this.i)) {
            try {
                this.h = null;
                et $$2 = this.i().a((boolean $$0, int $$1) -> {
                    if ($$0) {
                        ++this.f;
                    }
                });
                $$12.aH().a($$2, this.i);
            }
            catch (Throwable $$3) {
                o $$4 = o.a($$3, "Executing command block");
                p $$5 = $$4.a("Command to be executed");
                $$5.a("Command", this::m);
                $$5.a("Name", () -> this.n().getString());
                throw new z($$4);
            }
        }
        this.d = this.e ? $$02.Z() : -1L;
        return true;
    }

    public wz n() {
        return this.j != null ? this.j : c;
    }

    @Nullable
    public wz o() {
        return this.j;
    }

    public void b(@Nullable wz $$0) {
        this.j = $$0;
    }

    @Override
    public void a(wz $$0) {
        if (this.g) {
            this.h = wz.b("[" + b.format(new Date()) + "] ").b($$0);
            this.f();
        }
    }

    public abstract aqu e();

    public abstract void f();

    public void c(@Nullable wz $$0) {
        this.h = $$0;
    }

    public void a(boolean $$0) {
        this.g = $$0;
    }

    public boolean p() {
        return this.g;
    }

    public bqr a(cmx $$0) {
        if (!$$0.gv()) {
            return bqr.e;
        }
        if ($$0.cN().B) {
            $$0.a(this);
        }
        return bqr.a($$0.dO().B);
    }

    public abstract exc g();

    public abstract et i();

    @Override
    public boolean k_() {
        return this.e().ab().b(dcs.p) && this.g;
    }

    @Override
    public boolean w_() {
        return this.g;
    }

    @Override
    public boolean M_() {
        return this.e().ab().b(dcs.j);
    }

    public abstract boolean j();
}

