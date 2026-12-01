package c.d.b.a.e.a;

import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class g00 extends yy {
    public final u6 i;
    public final Runnable j;
    public final Executor k;

    public g00(w00 w00Var, u6 u6Var, Runnable runnable, Executor executor) {
        super(w00Var);
        this.i = u6Var;
        this.j = runnable;
        this.k = executor;
    }

    @Override // c.d.b.a.e.a.x00
    public final void a() {
        final AtomicReference atomicReference = new AtomicReference(this.j);
        final Runnable runnable = new Runnable(atomicReference) { // from class: c.d.b.a.e.a.e00

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final AtomicReference f4232b;

            {
                this.f4232b = atomicReference;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable2 = (Runnable) this.f4232b.getAndSet(null);
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        };
        this.k.execute(new Runnable(this, runnable) { // from class: c.d.b.a.e.a.f00

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final g00 f4444b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Runnable f4445c;

            {
                this.f4444b = this;
                this.f4445c = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                g00 g00Var = this.f4444b;
                Runnable runnable2 = this.f4445c;
                Objects.requireNonNull(g00Var);
                try {
                    if (g00Var.i.q0(new c.d.b.a.c.b(runnable2))) {
                        return;
                    }
                    runnable2.run();
                } catch (RemoteException unused) {
                    runnable2.run();
                }
            }
        });
    }

    @Override // c.d.b.a.e.a.yy
    public final View c() {
        return null;
    }

    @Override // c.d.b.a.e.a.yy
    public final void d(ViewGroup viewGroup, hs2 hs2Var) {
    }

    @Override // c.d.b.a.e.a.yy
    public final a1 e() {
        return null;
    }

    @Override // c.d.b.a.e.a.yy
    public final xf1 f() {
        return null;
    }

    @Override // c.d.b.a.e.a.yy
    public final xf1 g() {
        return null;
    }

    @Override // c.d.b.a.e.a.yy
    public final int h() {
        return 0;
    }

    @Override // c.d.b.a.e.a.yy
    public final void i() {
    }
}
