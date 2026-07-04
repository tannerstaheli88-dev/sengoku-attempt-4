/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public interface cjq
extends ckh {
    public void b(boolean var1);

    @Nullable
    public btn p();

    public void a();

    default public void b(btn $$0, float $$1) {
        bqq $$2 = cnr.a($$0, cut.vW);
        cuq $$3 = $$0.b($$2);
        cul cul2 = $$3.g();
        if (cul2 instanceof ctc) {
            ctc $$4 = (ctc)cul2;
            $$4.a($$0.dO(), $$0, $$2, $$3, $$1, (float)(14 - $$0.dO().al().a() * 4), this.p());
        }
        this.a();
    }
}

