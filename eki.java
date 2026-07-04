/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;

public interface eki {
    public static final eki a = eki.a(elv.a::new, "MSCorridor");
    public static final eki b = eki.a(elv.b::new, "MSCrossing");
    public static final eki c = eki.a(elv.d::new, "MSRoom");
    public static final eki d = eki.a(elv.e::new, "MSStairs");
    public static final eki e = eki.a(elx.a::new, "NeBCr");
    public static final eki f = eki.a(elx.b::new, "NeBEF");
    public static final eki g = eki.a(elx.c::new, "NeBS");
    public static final eki h = eki.a(elx.d::new, "NeCCS");
    public static final eki i = eki.a(elx.e::new, "NeCTB");
    public static final eki j = eki.a(elx.f::new, "NeCE");
    public static final eki k = eki.a(elx.g::new, "NeSCSC");
    public static final eki l = eki.a(elx.h::new, "NeSCLT");
    public static final eki m = eki.a(elx.i::new, "NeSC");
    public static final eki n = eki.a(elx.j::new, "NeSCRT");
    public static final eki o = eki.a(elx.k::new, "NeCSR");
    public static final eki p = eki.a(elx.l::new, "NeMT");
    public static final eki q = eki.a(elx.o::new, "NeRC");
    public static final eki r = eki.a(elx.p::new, "NeSR");
    public static final eki s = eki.a(elx.q::new, "NeStart");
    public static final eki t = eki.a(emj.a::new, "SHCC");
    public static final eki u = eki.a(emj.b::new, "SHFC");
    public static final eki v = eki.a(emj.c::new, "SH5C");
    public static final eki w = eki.a(emj.d::new, "SHLT");
    public static final eki x = eki.a(emj.e::new, "SHLi");
    public static final eki y = eki.a(emj.g::new, "SHPR");
    public static final eki z = eki.a(emj.h::new, "SHPH");
    public static final eki A = eki.a(emj.i::new, "SHRT");
    public static final eki B = eki.a(emj.j::new, "SHRC");
    public static final eki C = eki.a(emj.l::new, "SHSD");
    public static final eki D = eki.a(emj.m::new, "SHStart");
    public static final eki E = eki.a(emj.n::new, "SHS");
    public static final eki F = eki.a(emj.o::new, "SHSSD");
    public static final eki G = eki.a(elt::new, "TeJP");
    public static final eki H = eki.a(emd.a::a, "ORP");
    public static final eki I = eki.a(elq.a::new, "Iglu");
    public static final eki J = eki.a(emf::new, "RUPO");
    public static final eki K = eki.a(eml::new, "TeSH");
    public static final eki L = eki.a(elm::new, "TeDP");
    public static final eki M = eki.a(emb.h::new, "OMB");
    public static final eki N = eki.a(emb.j::new, "OMCR");
    public static final eki O = eki.a(emb.k::new, "OMDXR");
    public static final eki P = eki.a(emb.l::new, "OMDXYR");
    public static final eki Q = eki.a(emb.m::new, "OMDYR");
    public static final eki R = eki.a(emb.n::new, "OMDYZR");
    public static final eki S = eki.a(emb.o::new, "OMDZR");
    public static final eki T = eki.a(emb.p::new, "OMEntry");
    public static final eki U = eki.a(emb.q::new, "OMPenthouse");
    public static final eki V = eki.a(emb.s::new, "OMSimple");
    public static final eki W = eki.a(emb.t::new, "OMSimpleT");
    public static final eki X = eki.a(emb.u::new, "OMWR");
    public static final eki Y = eki.a(elo.a::new, "ECP");
    public static final eki Z = eki.a(emn.i::new, "WMP");
    public static final eki aa = eki.a(elk.a::new, "BTP");
    public static final eki ab = eki.a(emh.a::new, "Shipwreck");
    public static final eki ac = eki.a(elz.a::new, "NeFos");
    public static final eki ad = eki.a(ejn::new, "jigsaw");

    public ejv load(ekh var1, ub var2);

    private static eki a(eki $$0, String $$1) {
        return jz.a(lt.Q, $$1.toLowerCase(Locale.ROOT), $$0);
    }

    private static eki a(a $$0, String $$1) {
        return eki.a((eki)$$0, $$1);
    }

    private static eki a(b $$0, String $$1) {
        return eki.a((eki)$$0, $$1);
    }

    public static interface a
    extends eki {
        public ejv load(ub var1);

        @Override
        default public ejv load(ekh $$0, ub $$1) {
            return this.load($$1);
        }
    }

    public static interface b
    extends eki {
        public ejv load(enu var1, ub var2);

        @Override
        default public ejv load(ekh $$0, ub $$1) {
            return this.load($$0.c(), $$1);
        }
    }
}

