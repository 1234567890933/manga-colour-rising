package c.d.b.a.e.a;

import android.os.Binder;

/* JADX INFO: loaded from: classes.dex */
public final class i9 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l9 f5142b;

    public i9(l9 l9Var) {
        this.f5142b = l9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l9 l9Var = this.f5142b;
        if (l9Var.f5788a == null) {
            return;
        }
        l9Var.f5788a.c();
        Binder.flushPendingCommands();
    }
}
