/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class fza {
    private static final Logger a = LogUtils.getLogger();
    private final fgo b;
    private final gvs c;
    private final al d = new al();
    private final Map<ag, ai> e = new Object2ObjectOpenHashMap();
    @Nullable
    private a f;
    @Nullable
    private ag g;

    public fza(fgo $$0, gvs $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    public void a(afz $$0) {
        if ($$0.g()) {
            this.d.a();
            this.e.clear();
        }
        this.d.a($$0.e());
        this.d.a($$0.b());
        for (Map.Entry<akr, ai> $$1 : $$0.f().entrySet()) {
            ah $$2 = this.d.a($$1.getKey());
            if ($$2 != null) {
                Optional<as> $$4;
                ai $$3 = $$1.getValue();
                $$3.a($$2.a().f());
                this.e.put($$2.b(), $$3);
                if (this.f != null) {
                    this.f.a($$2, $$3);
                }
                if ($$0.g() || !$$3.a()) continue;
                if (this.b.r != null) {
                    this.c.a(this.b.r, $$2.b());
                }
                if (!($$4 = $$2.a().c()).isPresent() || !$$4.get().h()) continue;
                this.b.aw().a(new fks($$2.b()));
                continue;
            }
            a.warn("Server informed client about progress for unknown advancement {}", (Object)$$1.getKey());
        }
    }

    public al a() {
        return this.d;
    }

    public void a(@Nullable ag $$0, boolean $$1) {
        fzg $$2 = this.b.L();
        if ($$2 != null && $$0 != null && $$1) {
            $$2.b(ahs.a($$0));
        }
        if (this.g != $$0) {
            this.g = $$0;
            if (this.f != null) {
                this.f.a($$0);
            }
        }
    }

    public void a(@Nullable a $$0) {
        this.f = $$0;
        this.d.a($$0);
        if ($$0 != null) {
            this.e.forEach(($$1, $$2) -> {
                ah $$3 = this.d.a((ag)$$1);
                if ($$3 != null) {
                    $$0.a($$3, (ai)$$2);
                }
            });
            $$0.a(this.g);
        }
    }

    @Nullable
    public ag a(akr $$0) {
        ah $$1 = this.d.a($$0);
        return $$1 != null ? $$1.b() : null;
    }

    public static interface a
    extends al.a {
        public void a(ah var1, ai var2);

        public void a(@Nullable ag var1);
    }
}

