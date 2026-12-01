package c.d.b.a.g;

import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class l<TResult> implements r<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f9881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9882b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("mLock")
    public b f9883c;

    public l(Executor executor, b bVar) {
        this.f9881a = executor;
        this.f9883c = bVar;
    }

    @Override // c.d.b.a.g.r
    public final void a(f<TResult> fVar) {
        if (((t) fVar).f9900d) {
            synchronized (this.f9882b) {
                if (this.f9883c == null) {
                    return;
                }
                this.f9881a.execute(new k(this));
            }
        }
    }
}
