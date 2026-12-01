package c.d.b.a.a.z.a;

import c.d.b.a.e.a.bk1;
import c.d.b.a.e.a.ct1;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.dt1;
import c.d.b.a.e.a.q92;
import c.d.b.a.e.a.sj1;
import c.d.b.a.e.a.vj1;
import c.d.b.a.e.a.w2;
import c.d.b.a.e.a.w92;
import c.d.b.a.e.a.wq0;
import c.d.b.a.e.a.y30;
import c.d.b.a.e.a.z30;
import c.d.b.a.e.a.zm;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class y implements q92<ct1<c>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<bk1> f3246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<a0> f3247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<y30> f3248c;

    public y(w92<bk1> w92Var, w92<a0> w92Var2, w92<y30> w92Var3) {
        this.f3246a = w92Var;
        this.f3247b = w92Var2;
        this.f3248c = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        bk1 bk1VarA = this.f3246a.a();
        b bVar = (b) this.f3247b;
        Objects.requireNonNull(bVar);
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        a0 a0Var = new a0(dt1Var, ((wq0) bVar.f3206b).a());
        sj1<I> sj1VarA = bk1VarA.a(vj1.GENERATE_SIGNALS, ((z30) this.f3248c).a().b());
        return sj1VarA.b(a0Var, sj1VarA.f.f7504a).e(((Integer) ct2.j.f.a(w2.e3)).intValue(), TimeUnit.SECONDS).f();
    }
}
