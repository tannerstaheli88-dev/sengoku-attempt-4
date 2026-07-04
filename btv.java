/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.UUID;
import javax.annotation.Nullable;

public interface btv {
    @Nullable
    public UUID aa_();

    public dcn e();

    @Nullable
    default public btn T_() {
        UUID $$0 = this.aa_();
        if ($$0 == null) {
            return null;
        }
        return this.e().b($$0);
    }
}

