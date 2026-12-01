package c.d.b.a.a;

import android.os.RemoteException;
import androidx.annotation.RecentlyNonNull;
import c.d.b.a.e.a.a1;
import c.d.b.a.e.a.c2;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2979a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    public a1 f2980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lock")
    public a f2981c;

    public static abstract class a {
        public void a() {
        }

        public void b() {
        }

        public void c() {
        }
    }

    public boolean a() {
        boolean z;
        synchronized (this.f2979a) {
            z = this.f2980b != null;
        }
        return z;
    }

    public void b(@RecentlyNonNull a aVar) {
        b.v.c.h(aVar, "VideoLifecycleCallbacks may not be null.");
        synchronized (this.f2979a) {
            this.f2981c = aVar;
            a1 a1Var = this.f2980b;
            if (a1Var != null) {
                try {
                    a1Var.b2(new c2(aVar));
                } catch (RemoteException e2) {
                    b.v.c.p1("Unable to call setVideoLifecycleCallbacks on video controller.", e2);
                }
            }
        }
    }

    public final void c(a1 a1Var) {
        synchronized (this.f2979a) {
            this.f2980b = a1Var;
            a aVar = this.f2981c;
            if (aVar != null) {
                b(aVar);
            }
        }
    }
}
