package c.d.b.a.f.b;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class x7 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ba f9829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s7 f9830d;

    public x7(s7 s7Var, AtomicReference atomicReference, ba baVar) {
        this.f9830d = s7Var;
        this.f9828b = atomicReference;
        this.f9829c = baVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.f9828b) {
            try {
                try {
                    if (c.d.b.a.e.d.v8.a() && this.f9830d.f9757a.g.j(r.H0) && !this.f9830d.g().y().k()) {
                        this.f9830d.l().k.a("Analytics storage consent denied; will not get app instance id");
                        this.f9830d.i().g.set(null);
                        this.f9830d.g().l.b(null);
                        this.f9828b.set(null);
                        this.f9828b.notify();
                        return;
                    }
                    s7 s7Var = this.f9830d;
                    k3 k3Var = s7Var.f9721d;
                    if (k3Var == null) {
                        s7Var.l().f.a("Failed to get app instance id");
                        this.f9828b.notify();
                        return;
                    }
                    this.f9828b.set(k3Var.k2(this.f9829c));
                    String str = (String) this.f9828b.get();
                    if (str != null) {
                        this.f9830d.i().g.set(str);
                        this.f9830d.g().l.b(str);
                    }
                    this.f9830d.F();
                    atomicReference = this.f9828b;
                    atomicReference.notify();
                } catch (RemoteException e2) {
                    this.f9830d.l().f.b("Failed to get app instance id", e2);
                    atomicReference = this.f9828b;
                }
            } catch (Throwable th) {
                this.f9828b.notify();
                throw th;
            }
        }
    }
}
