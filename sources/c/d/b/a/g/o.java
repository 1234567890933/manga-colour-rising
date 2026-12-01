package c.d.b.a.g;

import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class o<TResult> implements r<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f9889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9890b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("mLock")
    public d<? super TResult> f9891c;

    public o(Executor executor, d<? super TResult> dVar) {
        this.f9889a = executor;
        this.f9891c = dVar;
    }

    @Override // c.d.b.a.g.r
    public final void a(f<TResult> fVar) {
        if (fVar.c()) {
            synchronized (this.f9890b) {
                if (this.f9891c == null) {
                    return;
                }
                this.f9889a.execute(new p(this, fVar));
            }
        }
    }
}
