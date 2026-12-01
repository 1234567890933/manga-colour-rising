package c.d.b.a.e.a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class d30 implements q92<la0<b70>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<p70> f4026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Executor> f4027b;

    public d30(w92<p70> w92Var, w92<Executor> w92Var2) {
        this.f4026a = w92Var;
        this.f4027b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final /* bridge */ /* synthetic */ Object a() {
        return new la0(this.f4026a.a(), this.f4027b.a());
    }
}
