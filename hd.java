/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType
 */
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class hd {
    private static final Dynamic2CommandExceptionType a = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("arguments.item.overstacked", $$0, $$1));
    private final jm<cul> b;
    private final kn c;

    public hd(jm<cul> $$0, kn $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    public cul a() {
        return this.b.a();
    }

    public cuq a(int $$0, boolean $$1) throws CommandSyntaxException {
        cuq $$2 = new cuq(this.b, $$0);
        $$2.b(this.c);
        if ($$1 && $$0 > $$2.j()) {
            throw a.create((Object)this.b(), (Object)$$2.j());
        }
        return $$2;
    }

    public String a(jo.a $$0) {
        StringBuilder $$1 = new StringBuilder(this.b());
        String $$2 = this.b($$0);
        if (!$$2.isEmpty()) {
            $$1.append('[');
            $$1.append($$2);
            $$1.append(']');
        }
        return $$1.toString();
    }

    private String b(jo.a $$0) {
        akp<uy> $$1 = $$0.a(up.a);
        return this.c.b().stream().flatMap($$12 -> {
            kp $$2 = (kp)$$12.getKey();
            akr $$3 = lt.aq.b($$2);
            if ($$3 == null) {
                return Stream.empty();
            }
            Optional $$4 = (Optional)$$12.getValue();
            if ($$4.isPresent()) {
                ks $$5 = ks.a($$2, $$4.get());
                return $$5.a($$1).result().stream().map($$1 -> $$3.toString() + "=" + String.valueOf($$1));
            }
            return Stream.of("!" + $$3.toString());
        }).collect(Collectors.joining(String.valueOf(',')));
    }

    private String b() {
        return this.b.e().map(akq::a).orElseGet(() -> "unknown[" + String.valueOf(this.b) + "]").toString();
    }
}

