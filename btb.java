/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public interface btb {
    public void a(bsy var1, cuq var2);

    public cuq a(bsy var1);

    public void a(bsy var1, float var2);

    default public void a(bta $$0, eru $$1) {
        this.a($$0.a(), $$1, $$0.b());
    }

    default public void a(akq<erw> $$0, eru $$1, Map<bsy, Float> $$2) {
        this.a($$0, $$1, 0L, $$2);
    }

    default public void a(akq<erw> $$0, eru $$1, long $$2, Map<bsy, Float> $$3) {
        if ($$0.equals(ern.a)) {
            return;
        }
        erw $$4 = $$1.a().o().be().b($$0);
        if ($$4 == erw.a) {
            return;
        }
        ObjectArrayList<cuq> $$5 = $$4.a($$1, $$2);
        ArrayList<bsy> $$6 = new ArrayList<bsy>();
        for (cuq $$7 : $$5) {
            bsy $$8 = this.a($$7, $$6);
            if ($$8 == null) continue;
            cuq $$9 = $$8.a($$7);
            this.a($$8, $$9);
            Float $$10 = $$3.get($$8);
            if ($$10 != null) {
                this.a($$8, $$10.floatValue());
            }
            $$6.add($$8);
        }
    }

    @Nullable
    default public bsy a(cuq $$0, List<bsy> $$1) {
        if ($$0.e()) {
            return null;
        }
        cts $$2 = cts.c_($$0);
        if ($$2 != null) {
            bsy $$3 = $$2.m();
            if (!$$1.contains($$3)) {
                return $$3;
            }
        } else if (!$$1.contains(bsy.a)) {
            return bsy.a;
        }
        return null;
    }
}

