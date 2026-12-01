package c.d.b.a.e.a;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class um2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f7741a;

    public um2(Handler handler) {
        this.f7741a = new yk2(handler);
    }

    public final void a(s0<?> s0Var, a6<?> a6Var, Runnable runnable) {
        synchronized (s0Var.f) {
            s0Var.j = true;
        }
        s0Var.d("post-response");
        Executor executor = this.f7741a;
        ((yk2) executor).f8575b.post(new zl2(s0Var, a6Var, runnable));
    }

    public final void b(s0<?> s0Var, u8 u8Var) {
        s0Var.d("post-error");
        a6 a6Var = new a6(u8Var);
        Executor executor = this.f7741a;
        ((yk2) executor).f8575b.post(new zl2(s0Var, a6Var, null));
    }
}
