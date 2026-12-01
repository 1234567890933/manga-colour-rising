package c.d.b.a.e.a;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class da1 implements o81<ea1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f4067a;

    public da1(rl rlVar, dt1 dt1Var, String str) {
        this.f4067a = dt1Var;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<ea1> zza() {
        final ct1 ct1VarA = hu0.a(null);
        if (((Boolean) ct2.j.f.a(w2.r3)).booleanValue()) {
            ct1VarA = hu0.a(null);
        }
        final ct1 ct1VarA2 = hu0.a(null);
        return hu0.u(ct1VarA, ct1VarA2).a(new Callable(ct1VarA, ct1VarA2) { // from class: c.d.b.a.e.a.ca1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ct1 f3854a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ct1 f3855b;

            {
                this.f3854a = ct1VarA;
                this.f3855b = ct1VarA2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new ea1((String) this.f3854a.get(), (String) this.f3855b.get());
            }
        }, zm.f8791a);
    }
}
