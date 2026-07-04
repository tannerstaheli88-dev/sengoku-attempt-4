/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class dpw
extends dqh
implements bqw {
    private static final Logger b = LogUtils.getLogger();
    public static final int a = 6;
    private static final String c = "patterns";
    @Nullable
    private wz d;
    private cti e;
    private dpy f = dpy.a;

    public dpw(jd $$0, dtc $$1) {
        super(dqj.t, $$0, $$1);
        this.e = ((dep)$$1.b()).b();
    }

    public dpw(jd $$0, dtc $$1, cti $$2) {
        this($$0, $$1);
        this.e = $$2;
    }

    public void a(cuq $$0, cti $$1) {
        this.e = $$1;
        this.a($$0);
    }

    @Override
    public wz ah() {
        if (this.d != null) {
            return this.d;
        }
        return wz.c("block.minecraft.banner");
    }

    @Override
    @Nullable
    public wz aj() {
        return this.d;
    }

    @Override
    protected void b(ub $$0, jo.a $$1) {
        super.b($$0, $$1);
        if (!this.f.equals(dpy.a)) {
            $$0.a(c, (uy)dpy.b.encodeStart($$1.a(up.a), (Object)this.f).getOrThrow());
        }
        if (this.d != null) {
            $$0.a("CustomName", wz.a.a(this.d, $$1));
        }
    }

    @Override
    protected void a(ub $$02, jo.a $$1) {
        super.a($$02, $$1);
        if ($$02.b("CustomName", 8)) {
            this.d = dpw.a($$02.l("CustomName"), $$1);
        }
        if ($$02.e(c)) {
            dpy.b.parse($$1.a(up.a), (Object)$$02.c(c)).resultOrPartial($$0 -> b.error("Failed to parse banner patterns: '{}'", $$0)).ifPresent($$0 -> {
                this.f = $$0;
            });
        }
    }

    public acb a() {
        return acb.a(this);
    }

    @Override
    public ub a(jo.a $$0) {
        return this.d($$0);
    }

    public dpy b() {
        return this.f;
    }

    public cuq c() {
        cuq $$0 = new cuq(dfd.a(this.e));
        $$0.b(this.s());
        return $$0;
    }

    public cti f() {
        return this.e;
    }

    @Override
    protected void a(dqh.b $$0) {
        super.a($$0);
        this.f = $$0.a(kq.Y, dpy.a);
        this.d = $$0.a(kq.g);
    }

    @Override
    protected void a(km.a $$0) {
        super.a($$0);
        $$0.a(kq.Y, this.f);
        $$0.a(kq.g, this.d);
    }

    @Override
    public void a(ub $$0) {
        $$0.r(c);
        $$0.r("CustomName");
    }

    public /* synthetic */ zg az_() {
        return this.a();
    }
}

