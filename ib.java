/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.context.ContextChain
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 */
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.ContextChain;
import com.mojang.brigadier.exceptions.CommandSyntaxException;

public class ib<T extends ev<T>>
implements hw<T> {
    private final String a;
    private final hn b;
    private final CommandContext<T> c;

    public ib(String $$0, hn $$1, CommandContext<T> $$2) {
        this.a = $$0;
        this.b = $$1;
        this.c = $$2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(T $$0, hs<T> $$1, hu $$2) {
        $$1.c().a(() -> "execute " + this.a);
        try {
            $$1.e();
            int $$3 = ContextChain.runExecutable(this.c, $$0, ev.b_(), (boolean)this.b.a());
            hv $$4 = $$1.b();
            if ($$4 != null) {
                $$4.a($$2.c(), this.a, $$3);
            }
        }
        catch (CommandSyntaxException $$5) {
            $$0.a($$5, this.b.a(), $$1.b());
        }
        finally {
            $$1.c().c();
        }
    }

    @Override
    public /* synthetic */ void execute(Object object, hs hs2, hu hu2) {
        this.a((ev)object, hs2, hu2);
    }
}

