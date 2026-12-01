package c.d.b.a.f.b;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class q9 implements Callable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ba f9687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m9 f9688b;

    public q9(m9 m9Var, ba baVar) {
        this.f9688b = m9Var;
        this.f9687a = baVar;
    }

    @Override // java.util.concurrent.Callable
    public final String call() {
        if (!c.d.b.a.e.d.v8.a() || !this.f9688b.j.g.j(r.J0) || (this.f9688b.a(this.f9687a.f9317b).k() && d.b(this.f9687a.x).k())) {
            return this.f9688b.G(this.f9687a).s();
        }
        this.f9688b.l().n.a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
