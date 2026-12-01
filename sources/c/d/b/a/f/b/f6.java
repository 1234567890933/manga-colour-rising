package c.d.b.a.f.b;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class f6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e6 f9407c;

    public f6(e6 e6Var, AtomicReference atomicReference) {
        this.f9407c = e6Var;
        this.f9406b = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f9406b) {
            try {
                AtomicReference atomicReference = this.f9406b;
                e6 e6Var = this.f9407c;
                c cVar = e6Var.f9757a.g;
                p3 p3VarJ = e6Var.j();
                p3VarJ.t();
                String str = p3VarJ.f9656c;
                Objects.requireNonNull(cVar);
                atomicReference.set(Boolean.valueOf(cVar.t(str, r.K)));
                this.f9406b.notify();
            } catch (Throwable th) {
                this.f9406b.notify();
                throw th;
            }
        }
    }
}
