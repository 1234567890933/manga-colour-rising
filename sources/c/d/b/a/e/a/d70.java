package c.d.b.a.e.a;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class d70 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference<e70> f4044b;

    public /* synthetic */ d70(e70 e70Var) {
        this.f4044b = new WeakReference<>(e70Var);
    }

    @Override // java.lang.Runnable
    public final void run() {
        e70 e70Var = this.f4044b.get();
        if (e70Var != null) {
            e70Var.K0(c70.f3845a);
        }
    }
}
