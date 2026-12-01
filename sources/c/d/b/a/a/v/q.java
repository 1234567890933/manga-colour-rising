package c.d.b.a.a.v;

import c.d.b.a.e.a.fa2;
import c.d.b.a.e.a.ga2;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Callable<ga2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f3171a;

    public q(t tVar) {
        this.f3171a = tVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ ga2 call() {
        t tVar = this.f3171a;
        return new ga2(fa2.r(tVar.f3178b.f7519b, tVar.f3181e, false, 1));
    }
}
