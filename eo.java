/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.util.Optional;

public class eo {
    public static final Codec<eo> a = akr.a.xmap(eo::new, eo::a);
    private final akr b;
    private boolean c;
    private Optional<ig<et>> d = Optional.empty();

    public eo(akr $$0) {
        this.b = $$0;
    }

    public Optional<ig<et>> a(alg $$0) {
        if (!this.c) {
            this.d = $$0.a(this.b);
            this.c = true;
        }
        return this.d;
    }

    public akr a() {
        return this.b;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object $$0) {
        if ($$0 == this) {
            return true;
        }
        if (!($$0 instanceof eo)) return false;
        eo $$1 = (eo)$$0;
        if (!this.a().equals($$1.a())) return false;
        return true;
    }
}

