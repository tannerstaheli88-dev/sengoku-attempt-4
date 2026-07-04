/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.google.common.base.Splitter
 *  com.google.common.base.Strings
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Lists
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Splitter;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public final class uq {
    private static final Comparator<uh> b = Comparator.comparingInt($$0 -> $$0.e(1)).thenComparingInt($$0 -> $$0.e(0)).thenComparingInt($$0 -> $$0.e(2));
    private static final Comparator<uh> c = Comparator.comparingDouble($$0 -> $$0.h(1)).thenComparingDouble($$0 -> $$0.h(0)).thenComparingDouble($$0 -> $$0.h(2));
    public static final String a = "data";
    private static final char d = '{';
    private static final char e = '}';
    private static final String f = ",";
    private static final char g = ':';
    private static final Splitter h = Splitter.on((String)",");
    private static final Splitter i = Splitter.on((char)':').limit(2);
    private static final Logger j = LogUtils.getLogger();
    private static final int k = 2;
    private static final int l = -1;

    private uq() {
    }

    @VisibleForTesting
    public static boolean a(@Nullable uy $$0, @Nullable uy $$1, boolean $$2) {
        if ($$0 == $$1) {
            return true;
        }
        if ($$0 == null) {
            return true;
        }
        if ($$1 == null) {
            return false;
        }
        if (!$$0.getClass().equals($$1.getClass())) {
            return false;
        }
        if ($$0 instanceof ub) {
            ub $$3 = (ub)$$0;
            ub $$4 = (ub)$$1;
            if ($$4.f() < $$3.f()) {
                return false;
            }
            for (String $$5 : $$3.e()) {
                uy $$6 = $$3.c($$5);
                if (uq.a($$6, $$4.c($$5), $$2)) continue;
                return false;
            }
            return true;
        }
        if ($$0 instanceof uh) {
            uh $$7 = (uh)$$0;
            if ($$2) {
                uh $$8 = (uh)$$1;
                if ($$7.isEmpty()) {
                    return $$8.isEmpty();
                }
                if ($$8.size() < $$7.size()) {
                    return false;
                }
                for (uy $$9 : $$7) {
                    boolean $$10 = false;
                    for (uy $$11 : $$8) {
                        if (!uq.a($$9, $$11, $$2)) continue;
                        $$10 = true;
                        break;
                    }
                    if ($$10) continue;
                    return false;
                }
                return true;
            }
        }
        return $$0.equals($$1);
    }

    public static uf a(UUID $$0) {
        return new uf(kg.a($$0));
    }

    public static UUID a(uy $$0) {
        if ($$0.c() != uf.a) {
            throw new IllegalArgumentException("Expected UUID-Tag to be of type " + uf.a.a() + ", but found " + $$0.c().a() + ".");
        }
        int[] $$1 = ((uf)$$0).g();
        if ($$1.length != 4) {
            throw new IllegalArgumentException("Expected UUID-Array to be of length 4, but found " + $$1.length + ".");
        }
        return kg.a($$1);
    }

    public static Optional<jd> a(ub $$0, String $$1) {
        int[] $$2 = $$0.n($$1);
        if ($$2.length == 3) {
            return Optional.of(new jd($$2[0], $$2[1], $$2[2]));
        }
        return Optional.empty();
    }

    public static uy a(jd $$0) {
        return new uf(new int[]{$$0.u(), $$0.v(), $$0.w()});
    }

    public static dtc a(jn<dfy> $$0, ub $$1) {
        if (!$$1.b("Name", 8)) {
            return dga.a.o();
        }
        akr $$2 = akr.a($$1.l("Name"));
        Optional<jm.c<dfy>> $$3 = $$0.a(akq.a(lu.f, $$2));
        if ($$3.isEmpty()) {
            return dga.a.o();
        }
        dfy $$4 = (dfy)((jm)$$3.get()).a();
        dtc $$5 = $$4.o();
        if ($$1.b("Properties", 10)) {
            ub $$6 = $$1.p("Properties");
            dtd<dfy, dtc> $$7 = $$4.l();
            for (String $$8 : $$6.e()) {
                duf<?> $$9 = $$7.a($$8);
                if ($$9 == null) continue;
                $$5 = uq.a($$5, $$9, $$8, $$6, $$1);
            }
        }
        return $$5;
    }

    private static <S extends dte<?, S>, T extends Comparable<T>> S a(S $$0, duf<T> $$1, String $$2, ub $$3, ub $$4) {
        Optional<T> $$5 = $$1.b($$3.l($$2));
        if ($$5.isPresent()) {
            return (S)((dte)$$0.a($$1, (Comparable)((Comparable)$$5.get())));
        }
        j.warn("Unable to read property: {} with value: {} for blockstate: {}", new Object[]{$$2, $$3.l($$2), $$4});
        return $$0;
    }

    public static ub a(dtc $$0) {
        ub $$1 = new ub();
        $$1.a("Name", lt.e.b($$0.b()).toString());
        Map<duf<?>, Comparable<?>> $$2 = $$0.C();
        if (!$$2.isEmpty()) {
            ub $$3 = new ub();
            for (Map.Entry<duf<?>, Comparable<?>> $$4 : $$2.entrySet()) {
                duf<?> $$5 = $$4.getKey();
                $$3.a($$5.f(), uq.a($$5, $$4.getValue()));
            }
            $$1.a("Properties", $$3);
        }
        return $$1;
    }

    public static ub a(epe $$0) {
        ub $$1 = new ub();
        $$1.a("Name", lt.c.b($$0.a()).toString());
        Map<duf<?>, Comparable<?>> $$2 = $$0.C();
        if (!$$2.isEmpty()) {
            ub $$3 = new ub();
            for (Map.Entry<duf<?>, Comparable<?>> $$4 : $$2.entrySet()) {
                duf<?> $$5 = $$4.getKey();
                $$3.a($$5.f(), uq.a($$5, $$4.getValue()));
            }
            $$1.a("Properties", $$3);
        }
        return $$1;
    }

    private static <T extends Comparable<T>> String a(duf<T> $$0, Comparable<?> $$1) {
        return $$0.a($$1);
    }

    public static String b(uy $$0) {
        return uq.a($$0, false);
    }

    public static String a(uy $$0, boolean $$1) {
        return uq.a(new StringBuilder(), $$0, 0, $$1).toString();
    }

    public static StringBuilder a(StringBuilder $$0, uy $$1, int $$2, boolean $$3) {
        switch ($$1.b()) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 8: {
                $$0.append($$1);
                break;
            }
            case 0: {
                break;
            }
            case 7: {
                ty $$4 = (ty)$$1;
                byte[] $$5 = $$4.e();
                int $$6 = $$5.length;
                uq.a($$2, $$0).append("byte[").append($$6).append("] {\n");
                if ($$3) {
                    uq.a($$2 + 1, $$0);
                    for (int $$7 = 0; $$7 < $$5.length; ++$$7) {
                        if ($$7 != 0) {
                            $$0.append(',');
                        }
                        if ($$7 % 16 == 0 && $$7 / 16 > 0) {
                            $$0.append('\n');
                            if ($$7 < $$5.length) {
                                uq.a($$2 + 1, $$0);
                            }
                        } else if ($$7 != 0) {
                            $$0.append(' ');
                        }
                        $$0.append(String.format(Locale.ROOT, "0x%02X", $$5[$$7] & 0xFF));
                    }
                } else {
                    uq.a($$2 + 1, $$0).append(" // Skipped, supply withBinaryBlobs true");
                }
                $$0.append('\n');
                uq.a($$2, $$0).append('}');
                break;
            }
            case 9: {
                uh $$8 = (uh)$$1;
                int $$9 = $$8.size();
                byte $$10 = $$8.f();
                String $$11 = $$10 == 0 ? "undefined" : vb.a($$10).b();
                uq.a($$2, $$0).append("list<").append($$11).append(">[").append($$9).append("] [");
                if ($$9 != 0) {
                    $$0.append('\n');
                }
                for (int $$12 = 0; $$12 < $$9; ++$$12) {
                    if ($$12 != 0) {
                        $$0.append(",\n");
                    }
                    uq.a($$2 + 1, $$0);
                    uq.a($$0, $$8.k($$12), $$2 + 1, $$3);
                }
                if ($$9 != 0) {
                    $$0.append('\n');
                }
                uq.a($$2, $$0).append(']');
                break;
            }
            case 11: {
                uf $$13 = (uf)$$1;
                int[] $$14 = $$13.g();
                int $$15 = 0;
                for (int $$16 : $$14) {
                    $$15 = Math.max($$15, String.format(Locale.ROOT, "%X", $$16).length());
                }
                int $$17 = $$14.length;
                uq.a($$2, $$0).append("int[").append($$17).append("] {\n");
                if ($$3) {
                    uq.a($$2 + 1, $$0);
                    for (int $$18 = 0; $$18 < $$14.length; ++$$18) {
                        if ($$18 != 0) {
                            $$0.append(',');
                        }
                        if ($$18 % 16 == 0 && $$18 / 16 > 0) {
                            $$0.append('\n');
                            if ($$18 < $$14.length) {
                                uq.a($$2 + 1, $$0);
                            }
                        } else if ($$18 != 0) {
                            $$0.append(' ');
                        }
                        $$0.append(String.format(Locale.ROOT, "0x%0" + $$15 + "X", $$14[$$18]));
                    }
                } else {
                    uq.a($$2 + 1, $$0).append(" // Skipped, supply withBinaryBlobs true");
                }
                $$0.append('\n');
                uq.a($$2, $$0).append('}');
                break;
            }
            case 10: {
                ub $$19 = (ub)$$1;
                ArrayList $$20 = Lists.newArrayList($$19.e());
                Collections.sort($$20);
                uq.a($$2, $$0).append('{');
                if ($$0.length() - $$0.lastIndexOf("\n") > 2 * ($$2 + 1)) {
                    $$0.append('\n');
                    uq.a($$2 + 1, $$0);
                }
                int $$21 = $$20.stream().mapToInt(String::length).max().orElse(0);
                String $$22 = Strings.repeat((String)" ", (int)$$21);
                for (int $$23 = 0; $$23 < $$20.size(); ++$$23) {
                    if ($$23 != 0) {
                        $$0.append(",\n");
                    }
                    String $$24 = (String)$$20.get($$23);
                    uq.a($$2 + 1, $$0).append('\"').append($$24).append('\"').append($$22, 0, $$22.length() - $$24.length()).append(": ");
                    uq.a($$0, $$19.c($$24), $$2 + 1, $$3);
                }
                if (!$$20.isEmpty()) {
                    $$0.append('\n');
                }
                uq.a($$2, $$0).append('}');
                break;
            }
            case 12: {
                ui $$25 = (ui)$$1;
                long[] $$26 = $$25.g();
                long $$27 = 0L;
                for (long $$28 : $$26) {
                    $$27 = Math.max($$27, (long)String.format(Locale.ROOT, "%X", $$28).length());
                }
                long $$29 = $$26.length;
                uq.a($$2, $$0).append("long[").append($$29).append("] {\n");
                if ($$3) {
                    uq.a($$2 + 1, $$0);
                    for (int $$30 = 0; $$30 < $$26.length; ++$$30) {
                        if ($$30 != 0) {
                            $$0.append(',');
                        }
                        if ($$30 % 16 == 0 && $$30 / 16 > 0) {
                            $$0.append('\n');
                            if ($$30 < $$26.length) {
                                uq.a($$2 + 1, $$0);
                            }
                        } else if ($$30 != 0) {
                            $$0.append(' ');
                        }
                        $$0.append(String.format(Locale.ROOT, "0x%0" + $$27 + "X", $$26[$$30]));
                    }
                } else {
                    uq.a($$2 + 1, $$0).append(" // Skipped, supply withBinaryBlobs true");
                }
                $$0.append('\n');
                uq.a($$2, $$0).append('}');
                break;
            }
            default: {
                $$0.append("<UNKNOWN :(>");
            }
        }
        return $$0;
    }

    private static StringBuilder a(int $$0, StringBuilder $$1) {
        int $$2 = $$1.lastIndexOf("\n") + 1;
        int $$3 = $$1.length() - $$2;
        for (int $$4 = 0; $$4 < 2 * $$0 - $$3; ++$$4) {
            $$1.append(' ');
        }
        return $$1;
    }

    public static wz c(uy $$0) {
        return new vd("").a($$0);
    }

    public static String a(ub $$0) {
        return new uu().a((uy)uq.b($$0));
    }

    public static ub a(String $$0) throws CommandSyntaxException {
        return uq.c(uz.a($$0));
    }

    @VisibleForTesting
    static ub b(ub $$02) {
        uh $$3;
        boolean $$12 = $$02.b("palettes", 9);
        if ($$12) {
            uh $$22 = $$02.c("palettes", 9).b(0);
        } else {
            $$3 = $$02.c("palette", 10);
        }
        uh $$4 = $$3.stream().map(ub.class::cast).map(uq::d).map(uw::a).collect(Collectors.toCollection(uh::new));
        $$02.a("palette", $$4);
        if ($$12) {
            uh $$5 = new uh();
            uh $$6 = $$02.c("palettes", 9);
            $$6.stream().map(uh.class::cast).forEach($$2 -> {
                ub $$3 = new ub();
                for (int $$4 = 0; $$4 < $$2.size(); ++$$4) {
                    $$3.a($$4.j($$4), uq.d($$2.a($$4)));
                }
                $$5.add($$3);
            });
            $$02.a("palettes", $$5);
        }
        if ($$02.b("entities", 9)) {
            uh $$7 = $$02.c("entities", 10);
            uh $$8 = $$7.stream().map(ub.class::cast).sorted(Comparator.comparing($$0 -> $$0.c("pos", 6), c)).collect(Collectors.toCollection(uh::new));
            $$02.a("entities", $$8);
        }
        uh $$9 = $$02.c("blocks", 10).stream().map(ub.class::cast).sorted(Comparator.comparing($$0 -> $$0.c("pos", 3), b)).peek($$1 -> $$1.a("state", $$4.j($$1.h("state")))).collect(Collectors.toCollection(uh::new));
        $$02.a(a, $$9);
        $$02.r("blocks");
        return $$02;
    }

    @VisibleForTesting
    static ub c(ub $$0) {
        uh $$12 = $$0.c("palette", 8);
        Map $$2 = (Map)$$12.stream().map(uw.class::cast).map(uw::s_).collect(ImmutableMap.toImmutableMap(Function.identity(), uq::b));
        if ($$0.b("palettes", 9)) {
            $$0.a("palettes", $$0.c("palettes", 10).stream().map(ub.class::cast).map($$1 -> $$2.keySet().stream().map($$1::l).map(uq::b).collect(Collectors.toCollection(uh::new))).collect(Collectors.toCollection(uh::new)));
            $$0.r("palette");
        } else {
            $$0.a("palette", $$2.values().stream().collect(Collectors.toCollection(uh::new)));
        }
        if ($$0.b(a, 9)) {
            Object2IntOpenHashMap $$3 = new Object2IntOpenHashMap();
            $$3.defaultReturnValue(-1);
            for (int $$4 = 0; $$4 < $$12.size(); ++$$4) {
                $$3.put((Object)$$12.j($$4), $$4);
            }
            uh $$5 = $$0.c(a, 10);
            for (int $$6 = 0; $$6 < $$5.size(); ++$$6) {
                ub $$7 = $$5.a($$6);
                String $$8 = $$7.l("state");
                int $$9 = $$3.getInt((Object)$$8);
                if ($$9 == -1) {
                    throw new IllegalStateException("Entry " + $$8 + " missing from palette");
                }
                $$7.a("state", $$9);
            }
            $$0.a("blocks", $$5);
            $$0.r(a);
        }
        return $$0;
    }

    @VisibleForTesting
    static String d(ub $$0) {
        StringBuilder $$12 = new StringBuilder($$0.l("Name"));
        if ($$0.b("Properties", 10)) {
            ub $$2 = $$0.p("Properties");
            String $$3 = $$2.e().stream().sorted().map($$1 -> $$1 + ":" + $$2.c((String)$$1).s_()).collect(Collectors.joining(f));
            $$12.append('{').append($$3).append('}');
        }
        return $$12.toString();
    }

    @VisibleForTesting
    static ub b(String $$0) {
        String $$6;
        ub $$1 = new ub();
        int $$22 = $$0.indexOf(123);
        if ($$22 >= 0) {
            String $$3 = $$0.substring(0, $$22);
            ub $$4 = new ub();
            if ($$22 + 2 <= $$0.length()) {
                String $$5 = $$0.substring($$22 + 1, $$0.indexOf(125, $$22));
                h.split((CharSequence)$$5).forEach($$2 -> {
                    List $$3 = i.splitToList((CharSequence)$$2);
                    if ($$3.size() == 2) {
                        $$4.a((String)$$3.get(0), (String)$$3.get(1));
                    } else {
                        j.error("Something went wrong parsing: '{}' -- incorrect gamedata!", (Object)$$0);
                    }
                });
                $$1.a("Properties", $$4);
            }
        } else {
            $$6 = $$0;
        }
        $$1.a("Name", $$6);
        return $$1;
    }

    public static ub e(ub $$0) {
        int $$1 = ab.b().d().c();
        return uq.a($$0, $$1);
    }

    public static ub a(ub $$0, int $$1) {
        $$0.a("DataVersion", $$1);
        return $$0;
    }

    public static int b(ub $$0, int $$1) {
        return $$0.b("DataVersion", 99) ? $$0.h("DataVersion") : $$1;
    }
}

