package c.d.b.a.e.a;

import java.io.InputStream;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class hs0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f5070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final pr0 f5071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m92<xs0> f5072c;

    public hs0(dt1 dt1Var, pr0 pr0Var, m92<xs0> m92Var) {
        this.f5070a = dt1Var;
        this.f5071b = pr0Var;
        this.f5072c = m92Var;
    }

    public final <RetT> ct1<RetT> a(final xh xhVar, gs0<InputStream> gs0Var, final gs0<InputStream> gs0Var2, final is1<InputStream, RetT> is1Var) {
        String str = xhVar.f8374e;
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        return hu0.q(hu0.s(qs1.x(c.d.b.a.a.v.b.g1.d(str) ? new xs1(new xr0(1)) : hu0.q(gs0Var.a(xhVar), ExecutionException.class, yr0.f8618a, this.f5070a)), is1Var, this.f5070a), xr0.class, new is1(this, gs0Var2, xhVar, is1Var) { // from class: c.d.b.a.e.a.zr0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final hs0 f8826a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final gs0 f8827b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final xh f8828c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final is1 f8829d;

            {
                this.f8826a = this;
                this.f8827b = gs0Var2;
                this.f8828c = xhVar;
                this.f8829d = is1Var;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                hs0 hs0Var = this.f8826a;
                gs0 gs0Var3 = this.f8827b;
                xh xhVar2 = this.f8828c;
                is1 is1Var2 = this.f8829d;
                Objects.requireNonNull(hs0Var);
                return hu0.s(gs0Var3.a(xhVar2), is1Var2, hs0Var.f5070a);
            }
        }, this.f5070a);
    }
}
