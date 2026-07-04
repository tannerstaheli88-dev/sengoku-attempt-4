/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DataFixUtils
 */
import com.mojang.datafixers.DataFixUtils;
import java.util.List;
import java.util.function.Predicate;

public class cai
extends cam {
    private static final int a = 200;
    private final cfd b;
    private int c;
    private int d;

    public cai(cfd $$0) {
        this.b = $$0;
        this.d = this.a($$0);
    }

    protected int a(cfd $$0) {
        return cai.b(200 + $$0.dR().a(200) % 20);
    }

    @Override
    public boolean b() {
        if (this.b.gq()) {
            return false;
        }
        if (this.b.gn()) {
            return true;
        }
        if (this.d > 0) {
            --this.d;
            return false;
        }
        this.d = this.a(this.b);
        Predicate<cfd> $$02 = $$0 -> $$0.gp() || !$$0.gn();
        List<cfd> $$1 = this.b.dO().a(this.b.getClass(), this.b.cK().c(8.0, 8.0, 8.0), $$02);
        cfd $$2 = (cfd)DataFixUtils.orElse($$1.stream().filter(cfd::gp).findAny(), (Object)this.b);
        $$2.a($$1.stream().filter($$0 -> !$$0.gn()));
        return this.b.gn();
    }

    @Override
    public boolean c() {
        return this.b.gn() && this.b.gr();
    }

    @Override
    public void d() {
        this.c = 0;
    }

    @Override
    public void e() {
        this.b.go();
    }

    @Override
    public void a() {
        if (--this.c > 0) {
            return;
        }
        this.c = this.a(10);
        this.b.gs();
    }
}

