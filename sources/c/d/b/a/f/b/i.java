package c.d.b.a.f.b;

import android.os.Handler;
import c.d.b.a.e.d.dc;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile Handler f9469d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v5 f9470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f9471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile long f9472c;

    public i(v5 v5Var) {
        Objects.requireNonNull(v5Var, "null reference");
        this.f9470a = v5Var;
        this.f9471b = new k(this, v5Var);
    }

    public abstract void a();

    public final void b(long j) {
        c();
        if (j >= 0) {
            this.f9472c = this.f9470a.k().a();
            if (d().postDelayed(this.f9471b, j)) {
                return;
            }
            this.f9470a.l().f.b("Failed to schedule delayed post. time", Long.valueOf(j));
        }
    }

    public final void c() {
        this.f9472c = 0L;
        d().removeCallbacks(this.f9471b);
    }

    public final Handler d() {
        Handler handler;
        if (f9469d != null) {
            return f9469d;
        }
        synchronized (i.class) {
            if (f9469d == null) {
                f9469d = new dc(this.f9470a.m().getMainLooper());
            }
            handler = f9469d;
        }
        return handler;
    }
}
