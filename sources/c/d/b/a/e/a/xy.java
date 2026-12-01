package c.d.b.a.e.a;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class xy implements q92<e70> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<ScheduledExecutorService> f8450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<c.d.b.a.b.k.b> f8451b;

    public xy(w92<ScheduledExecutorService> w92Var, w92<c.d.b.a.b.k.b> w92Var2) {
        this.f8450a = w92Var;
        this.f8451b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final e70 a() {
        return new e70(this.f8450a.a(), this.f8451b.a());
    }
}
