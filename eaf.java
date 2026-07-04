/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.util.List;
import java.util.function.BiPredicate;

public interface eaf
extends BiPredicate<dds, jd> {
    public static final Codec<eaf> b = lt.M.r().dispatch(eaf::a, eag::codec);
    public static final eaf c = eaf.a(dga.a);
    public static final eaf d = eaf.a(dga.a, dga.G);

    public eag<?> a();

    public static eaf a(List<eaf> $$0) {
        return new ead($$0);
    }

    public static eaf a(eaf ... $$0) {
        return eaf.a(List.of($$0));
    }

    public static eaf a(eaf $$0, eaf $$1) {
        return eaf.a(List.of($$0, $$1));
    }

    public static eaf b(List<eaf> $$0) {
        return new eae($$0);
    }

    public static eaf b(eaf ... $$0) {
        return eaf.b(List.of($$0));
    }

    public static eaf b(eaf $$0, eaf $$1) {
        return eaf.b(List.of($$0, $$1));
    }

    public static eaf a(kh $$0, List<dfy> $$1) {
        return new eal($$0, jq.a(dfy::s, $$1));
    }

    public static eaf c(List<dfy> $$0) {
        return eaf.a(kh.g, $$0);
    }

    public static eaf a(kh $$0, dfy ... $$1) {
        return eaf.a($$0, List.of($$1));
    }

    public static eaf a(dfy ... $$0) {
        return eaf.a(kh.g, $$0);
    }

    public static eaf a(kh $$0, awu<dfy> $$1) {
        return new eak($$0, $$1);
    }

    public static eaf a(awu<dfy> $$0) {
        return eaf.a(kh.g, $$0);
    }

    public static eaf b(kh $$0, List<epd> $$1) {
        return new eam($$0, jq.a(epd::k, $$1));
    }

    public static eaf a(kh $$0, epd ... $$1) {
        return eaf.b($$0, List.of($$1));
    }

    public static eaf a(epd ... $$0) {
        return eaf.a(kh.g, $$0);
    }

    public static eaf a(eaf $$0) {
        return new ean($$0);
    }

    public static eaf a(kh $$0) {
        return new eao($$0);
    }

    public static eaf b() {
        return eaf.a(kh.g);
    }

    public static eaf a(dtc $$0, kh $$1) {
        return new eat($$1, $$0);
    }

    public static eaf a(kh $$0, ji $$1) {
        return new eai($$0, $$1);
    }

    public static eaf a(ji $$0) {
        return eaf.a(kh.g, $$0);
    }

    public static eaf b(kh $$0) {
        return new eap($$0);
    }

    public static eaf c() {
        return eaf.b(kh.g);
    }

    public static eaf d() {
        return eaf.c(kh.g);
    }

    public static eaf c(kh $$0) {
        return eaf.a($$0, epf.a);
    }

    public static eaf d(kh $$0) {
        return new eaj($$0);
    }

    public static eaf e() {
        return ear.a;
    }

    public static eaf e(kh $$0) {
        return new eas($$0);
    }

    public static eaf f() {
        return eaf.e(kh.g);
    }
}

