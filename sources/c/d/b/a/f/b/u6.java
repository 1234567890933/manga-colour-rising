package c.d.b.a.f.b;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class u6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e6 f9759c;

    public u6(e6 e6Var, AtomicReference atomicReference) {
        this.f9759c = e6Var;
        this.f9758b = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f9758b) {
            try {
                AtomicReference atomicReference = this.f9758b;
                e6 e6Var = this.f9759c;
                c cVar = e6Var.f9757a.g;
                p3 p3VarJ = e6Var.j();
                p3VarJ.t();
                atomicReference.set(Integer.valueOf(cVar.q(p3VarJ.f9656c, r.N)));
                this.f9758b.notify();
            } catch (Throwable th) {
                this.f9758b.notify();
                throw th;
            }
        }
    }
}
