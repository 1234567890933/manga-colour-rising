package c.d.b.a.f.b;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class o6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e6 f9643c;

    public o6(e6 e6Var, AtomicReference atomicReference) {
        this.f9643c = e6Var;
        this.f9642b = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f9642b) {
            try {
                AtomicReference atomicReference = this.f9642b;
                e6 e6Var = this.f9643c;
                c cVar = e6Var.f9757a.g;
                p3 p3VarJ = e6Var.j();
                p3VarJ.t();
                String str = p3VarJ.f9656c;
                Objects.requireNonNull(cVar);
                l3<String> l3Var = r.L;
                atomicReference.set(l3Var.a(str == null ? null : cVar.f9322c.d(str, l3Var.f9552a)));
                this.f9642b.notify();
            } catch (Throwable th) {
                this.f9642b.notify();
                throw th;
            }
        }
    }
}
