/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 */
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class fzl {
    private final atp a = ats.c();
    private final Map<atl, String> b;

    public fzl() {
        this.a.a();
        ImmutableMap.Builder $$0 = ImmutableMap.builder();
        this.a.c().forEach($$1 -> {
            asp $$22 = $$1.a();
            $$22.d().ifPresent($$2 -> $$0.put($$2, (Object)$$22.a()));
        });
        this.b = $$0.build();
    }

    public List<atl> a(List<atl> $$0) {
        ArrayList<atl> $$1 = new ArrayList<atl>($$0.size());
        ArrayList<String> $$2 = new ArrayList<String>($$0.size());
        for (atl $$3 : $$0) {
            String $$4 = this.b.get($$3);
            if ($$4 == null) continue;
            $$2.add($$4);
            $$1.add($$3);
        }
        this.a.b($$2);
        return $$1;
    }

    public atu a() {
        List<asq> $$0 = this.a.g();
        return new atx(ass.b, $$0);
    }
}

