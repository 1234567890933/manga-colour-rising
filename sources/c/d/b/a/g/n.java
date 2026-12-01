package c.d.b.a.g;

import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class n<TResult> implements r<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f9886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9887b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("mLock")
    public c f9888c;

    public n(Executor executor, c cVar) {
        this.f9886a = executor;
        this.f9888c = cVar;
    }

    @Override // c.d.b.a.g.r
    public final void a(f<TResult> fVar) {
        if (fVar.c() || ((t) fVar).f9900d) {
            return;
        }
        synchronized (this.f9887b) {
            if (this.f9888c == null) {
                return;
            }
            this.f9886a.execute(new m(this, fVar));
        }
    }
}
