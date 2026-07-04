/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
import com.google.common.collect.ImmutableList;
import java.util.List;

public interface fmi {
    default public void a(fmh $$0, wz $$1) {
        this.a($$0, fmk.a($$1.getString()));
    }

    default public void a(fmh $$0, String $$1) {
        this.a($$0, fmk.a($$1));
    }

    default public void a(fmh $$0, wz ... $$1) {
        this.a($$0, fmk.a((List<wz>)ImmutableList.copyOf((Object[])$$1)));
    }

    public void a(fmh var1, fmk<?> var2);

    public fmi a();
}

