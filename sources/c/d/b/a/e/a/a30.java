package c.d.b.a.e.a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class a30 implements q92<la0<p60>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<p70> f3398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Executor> f3399b;

    public a30(w92<p70> w92Var, w92<Executor> w92Var2) {
        this.f3398a = w92Var;
        this.f3399b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final /* bridge */ /* synthetic */ Object a() {
        return new la0(this.f3398a.a(), this.f3399b.a());
    }
}
