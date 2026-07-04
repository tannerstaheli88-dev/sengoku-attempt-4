/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.Products$P1
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.serialization.codecs.RecordCodecBuilder$Instance
 *  com.mojang.serialization.codecs.RecordCodecBuilder$Mu
 */
import com.mojang.datafixers.Products;
import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public abstract class eaq
implements eaf {
    protected final kh f;

    protected static <P extends eaq> Products.P1<RecordCodecBuilder.Mu<P>, kh> a(RecordCodecBuilder.Instance<P> $$02) {
        return $$02.group((App)kh.v(16).optionalFieldOf("offset", (Object)kh.g).forGetter($$0 -> $$0.f));
    }

    protected eaq(kh $$0) {
        this.f = $$0;
    }

    public final boolean a(dds $$0, jd $$1) {
        return this.a($$0.a_($$1.a(this.f)));
    }

    protected abstract boolean a(dtc var1);

    @Override
    public /* synthetic */ boolean test(Object object, Object object2) {
        return this.a((dds)object, (jd)object2);
    }
}

