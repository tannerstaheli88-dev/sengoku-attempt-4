/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Lists
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.slf4j.Logger;

public record ekg(List<ejv> a) {
    private final List<ejv> a;
    private static final Logger b = LogUtils.getLogger();
    private static final akr c = akr.b("jigsaw");
    private static final Map<akr, akr> d = ImmutableMap.builder().put((Object)akr.b("nvi"), (Object)c).put((Object)akr.b("pcp"), (Object)c).put((Object)akr.b("bastionremnant"), (Object)c).put((Object)akr.b("runtime"), (Object)c).build();

    public ekg(List<ejv> $$0) {
        this.a = List.copyOf($$0);
    }

    public boolean a() {
        return this.a.isEmpty();
    }

    public boolean a(jd $$0) {
        for (ejv $$1 : this.a) {
            if (!$$1.f().b($$0)) continue;
            return true;
        }
        return false;
    }

    public uy a(ekh $$0) {
        uh $$1 = new uh();
        for (ejv $$2 : this.a) {
            $$1.add($$2.a($$0));
        }
        return $$1;
    }

    public static ekg a(uh $$0, ekh $$1) {
        ArrayList $$2 = Lists.newArrayList();
        for (int $$3 = 0; $$3 < $$0.size(); ++$$3) {
            ub $$4 = $$0.a($$3);
            String $$5 = $$4.l("id").toLowerCase(Locale.ROOT);
            akr $$6 = akr.a($$5);
            akr $$7 = d.getOrDefault($$6, $$6);
            eki $$8 = lt.Q.a($$7);
            if ($$8 == null) {
                b.error("Unknown structure piece id: {}", (Object)$$7);
                continue;
            }
            try {
                ejv $$9 = $$8.load($$1, $$4);
                $$2.add($$9);
                continue;
            }
            catch (Exception $$10) {
                b.error("Exception loading structure piece with id {}", (Object)$$7, (Object)$$10);
            }
        }
        return new ekg($$2);
    }

    public ejj b() {
        return ejv.a(this.a.stream());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ekg.class, "pieces", "a"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ekg.class, "pieces", "a"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ekg.class, "pieces", "a"}, this, $$0);
    }

    public List<ejv> c() {
        return this.a;
    }
}

