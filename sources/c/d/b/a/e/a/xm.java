package c.d.b.a.e.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class xm implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f8394b = new c.d.b.a.a.v.b.u0(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            this.f8394b.post(runnable);
            return;
        }
        try {
            runnable.run();
        } catch (Throwable th) {
            c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
            Context context = c.d.b.a.a.v.u.B.g.f3527e;
            if (context != null) {
                try {
                    if (n4.f6188b.d().booleanValue()) {
                        c.d.b.a.b.k.c.a(context, th);
                    }
                } catch (IllegalStateException unused) {
                }
            }
            throw th;
        }
    }
}
