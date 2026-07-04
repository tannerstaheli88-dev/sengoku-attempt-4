/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import javax.annotation.Nullable;

public interface dob {
    public cxw b();

    public static List<dob> c() {
        return lt.g.t().map(dob::a).filter(Objects::nonNull).collect(Collectors.toList());
    }

    @Nullable
    public static dob a(dcv $$0) {
        cso $$1;
        cpi cpi2 = $$0.r();
        if (cpi2 instanceof cso && (cpi2 = ($$1 = (cso)cpi2).d()) instanceof dob) {
            dob $$2 = (dob)((Object)cpi2);
            return $$2;
        }
        cul cul2 = $$0.r();
        if (cul2 instanceof dob) {
            dob $$3 = (dob)((Object)cul2);
            return $$3;
        }
        return null;
    }
}

