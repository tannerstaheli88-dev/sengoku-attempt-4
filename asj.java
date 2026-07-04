/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;

public class asj
implements asq {
    private final asq c;
    private final List<asq> d;

    public asj(asq $$0, List<asq> $$1) {
        this.c = $$0;
        ArrayList<asq> $$2 = new ArrayList<asq>($$1.size() + 1);
        $$2.addAll(Lists.reverse($$1));
        $$2.add($$0);
        this.d = List.copyOf($$2);
    }

    @Override
    @Nullable
    public atw<InputStream> a(String ... $$0) {
        return this.c.a($$0);
    }

    @Override
    @Nullable
    public atw<InputStream> a(ass $$0, akr $$1) {
        for (asq $$2 : this.d) {
            atw<InputStream> $$3 = $$2.a($$0, $$1);
            if ($$3 == null) continue;
            return $$3;
        }
        return null;
    }

    @Override
    public void a(ass $$0, String $$1, String $$2, asq.a $$3) {
        HashMap<akr, atw<InputStream>> $$4 = new HashMap<akr, atw<InputStream>>();
        for (asq $$5 : this.d) {
            $$5.a($$0, $$1, $$2, $$4::putIfAbsent);
        }
        $$4.forEach($$3);
    }

    @Override
    public Set<String> a(ass $$0) {
        HashSet<String> $$1 = new HashSet<String>();
        for (asq $$2 : this.d) {
            $$1.addAll($$2.a($$0));
        }
        return $$1;
    }

    @Override
    @Nullable
    public <T> T a(atd<T> $$0) throws IOException {
        return this.c.a($$0);
    }

    @Override
    public asp a() {
        return this.c.a();
    }

    @Override
    public void close() {
        this.d.forEach(asq::close);
    }
}

