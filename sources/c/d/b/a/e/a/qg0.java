package c.d.b.a.e.a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class qg0 implements q92<la0<c.d.b.a.a.q.a>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<hj0> f6867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Executor> f6868b;

    public qg0(jg0 jg0Var, w92<hj0> w92Var, w92<Executor> w92Var2) {
        this.f6867a = w92Var;
        this.f6868b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        return new la0(new hj0(((cf0) ((ij0) this.f6867a).f5203a).b()), this.f6868b.a());
    }
}
