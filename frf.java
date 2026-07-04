/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Unit
 *  com.mojang.serialization.Codec
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.util.Unit;
import com.mojang.serialization.Codec;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

public class frf
extends frh {
    private static final wz a = wz.c("options.online.title");
    @Nullable
    private fgr<Unit> u;

    public frf(fod $$0, fgs $$1) {
        super($$0, $$1, a);
    }

    @Override
    protected void aT_() {
        fik $$0;
        super.aT_();
        if (this.u != null && ($$0 = this.r.b(this.u)) != null) {
            $$0.j = false;
        }
    }

    private fgr<?>[] a(fgs $$0, fgo $$1) {
        ArrayList<fgr> $$2 = new ArrayList<fgr>();
        $$2.add($$0.T());
        $$2.add($$0.U());
        fgr $$3 = x.a($$1.r, (T $$02) -> {
            bqo $$12 = $$02.al();
            return new fgr<Unit>("options.difficulty.online", fgr.a(), ($$1, $$2) -> $$12.b(), new fgr.e<Unit>(List.of(Unit.INSTANCE), Codec.EMPTY.codec()), Unit.INSTANCE, $$0 -> {});
        });
        if ($$3 != null) {
            this.u = $$3;
            $$2.add($$3);
        }
        return $$2.toArray(new fgr[0]);
    }

    @Override
    protected void m() {
        this.r.a(this.a(this.c, this.l));
    }
}

