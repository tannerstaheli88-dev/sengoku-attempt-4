/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public interface gpq
extends gpt {
    @Override
    @Deprecated
    default public float call(cuq $$0, @Nullable fzf $$1, @Nullable btn $$2, int $$3) {
        return ayo.a(this.unclampedCall($$0, $$1, $$2, $$3), 0.0f, 1.0f);
    }

    public float unclampedCall(cuq var1, @Nullable fzf var2, @Nullable btn var3, int var4);
}

