/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.List;
import javax.annotation.Nullable;

public interface ddp {
    public void a(bsx<?> var1, ayw var2);

    public static void a(cuq $$0, List<wz> $$1, String $$2) {
        wz $$3 = ddp.a($$0, $$2);
        if ($$3 != null) {
            $$1.add($$3);
        } else {
            $$1.add(wy.a);
            $$1.add(wz.c("block.minecraft.spawner.desc1").a(n.h));
            $$1.add(wy.a().b(wz.c("block.minecraft.spawner.desc2").a(n.j)));
        }
    }

    @Nullable
    public static wz a(cuq $$02, String $$1) {
        ub $$2 = $$02.a(kq.O, cxh.a).d();
        akr $$3 = ddp.a($$2, $$1);
        if ($$3 != null) {
            return lt.f.b($$3).map($$0 -> wz.c($$0.g()).a(n.h)).orElse(null);
        }
        return null;
    }

    @Nullable
    private static akr a(ub $$0, String $$1) {
        if ($$0.b($$1, 10)) {
            String $$2 = $$0.p($$1).p("entity").l("id");
            return akr.c($$2);
        }
        return null;
    }
}

