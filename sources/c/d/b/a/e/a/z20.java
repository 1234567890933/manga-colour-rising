package c.d.b.a.e.a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class z20 implements q92<la0<k50>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<p70> f8675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Executor> f8676b;

    public z20(w92<p70> w92Var, w92<Executor> w92Var2) {
        this.f8675a = w92Var;
        this.f8676b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final /* bridge */ /* synthetic */ Object a() {
        return new la0(this.f8675a.a(), this.f8676b.a());
    }
}
