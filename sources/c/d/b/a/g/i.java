package c.d.b.a.g;

import c.d.b.a.e.a.on1;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class i<TResult, TContinuationResult> implements r<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f9875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final on1<TResult, TContinuationResult> f9876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t<TContinuationResult> f9877c;

    public i(Executor executor, on1<TResult, TContinuationResult> on1Var, t<TContinuationResult> tVar) {
        this.f9875a = executor;
        this.f9876b = on1Var;
        this.f9877c = tVar;
    }

    @Override // c.d.b.a.g.r
    public final void a(f<TResult> fVar) {
        this.f9875a.execute(new j(this, fVar));
    }
}
