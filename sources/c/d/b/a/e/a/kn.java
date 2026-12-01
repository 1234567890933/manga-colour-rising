package c.d.b.a.e.a;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class kn<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dn<T> f5678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f5679b;

    public kn() {
        dn<T> dnVar = new dn<>();
        this.f5678a = dnVar;
        this.f5679b = new AtomicInteger(0);
        in inVar = new in(this);
        dnVar.d(new vs1(dnVar, inVar), zm.f);
    }

    @Deprecated
    public final void a(hn<T> hnVar, fn fnVar) {
        dn<T> dnVar = this.f5678a;
        jn jnVar = new jn(hnVar, fnVar);
        dt1 dt1Var = zm.f;
        dnVar.f4147b.d(new vs1(dnVar, jnVar), dt1Var);
    }

    @Deprecated
    public final void b() {
        this.f5678a.b(new Exception());
    }

    @Deprecated
    public final int c() {
        return this.f5679b.get();
    }
}
