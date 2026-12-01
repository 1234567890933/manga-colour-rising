package c.d.b.a.e.a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class v20 implements q92<la0<tr2>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<p70> f7837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Executor> f7838b;

    public v20(w92<p70> w92Var, w92<Executor> w92Var2) {
        this.f7837a = w92Var;
        this.f7838b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final /* bridge */ /* synthetic */ Object a() {
        return new la0(this.f7837a.a(), this.f7838b.a());
    }
}
