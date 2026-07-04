/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 */
import com.mojang.brigadier.Message;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Locale;
import java.util.UUID;
import java.util.function.Function;

public class api
implements apg {
    private static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("commands.data.entity.invalid"));
    public static final Function<String, aph.c> a = $$0 -> new aph.c((String)$$0){
        final /* synthetic */ String a;
        {
            this.a = string;
        }

        @Override
        public apg a(CommandContext<et> $$0) throws CommandSyntaxException {
            return new api(fg.a($$0, this.a));
        }

        @Override
        public ArgumentBuilder<et, ?> a(ArgumentBuilder<et, ?> $$0, Function<ArgumentBuilder<et, ?>, ArgumentBuilder<et, ?>> $$1) {
            return $$0.then(eu.a("entity").then($$1.apply((ArgumentBuilder<et, ?>)eu.a(this.a, fg.a()))));
        }
    };
    private final bsr c;

    public api(bsr $$0) {
        this.c = $$0;
    }

    @Override
    public void a(ub $$0) throws CommandSyntaxException {
        if (this.c instanceof cmx) {
            throw b.create();
        }
        UUID $$1 = this.c.cz();
        this.c.g($$0);
        this.c.a_($$1);
    }

    @Override
    public ub a() {
        return dk.b(this.c);
    }

    @Override
    public wz b() {
        return wz.a("commands.data.entity.modified", this.c.S_());
    }

    @Override
    public wz a(uy $$0) {
        return wz.a("commands.data.entity.query", this.c.S_(), uq.c($$0));
    }

    @Override
    public wz a(fl.g $$0, double $$1, int $$2) {
        return wz.a("commands.data.entity.get", new Object[]{$$0.a(), this.c.S_(), String.format(Locale.ROOT, "%.2f", $$1), $$2});
    }
}

