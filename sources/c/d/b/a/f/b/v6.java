package c.d.b.a.f.b;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class v6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e6 f9779c;

    public v6(e6 e6Var, AtomicReference atomicReference) {
        this.f9779c = e6Var;
        this.f9778b = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f9778b) {
            try {
                AtomicReference atomicReference = this.f9778b;
                e6 e6Var = this.f9779c;
                c cVar = e6Var.f9757a.g;
                p3 p3VarJ = e6Var.j();
                p3VarJ.t();
                atomicReference.set(Long.valueOf(cVar.i(p3VarJ.f9656c, r.M)));
                this.f9778b.notify();
            } catch (Throwable th) {
                this.f9778b.notify();
                throw th;
            }
        }
    }
}
