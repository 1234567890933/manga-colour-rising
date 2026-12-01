package c.d.b.a.e.a;

import android.content.Context;
import android.os.Binder;
import android.os.RemoteException;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class fn2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f4603a = new bn2(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4604b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lock")
    public in2 f4605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("lock")
    public Context f4606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("lock")
    public ln2 f4607e;

    public static /* synthetic */ void c(fn2 fn2Var) {
        synchronized (fn2Var.f4604b) {
            in2 in2Var = fn2Var.f4605c;
            if (in2Var == null) {
                return;
            }
            if (in2Var.i() || fn2Var.f4605c.j()) {
                fn2Var.f4605c.c();
            }
            fn2Var.f4605c = null;
            fn2Var.f4607e = null;
            Binder.flushPendingCommands();
        }
    }

    public final void a(Context context) {
        if (context == null) {
            return;
        }
        synchronized (this.f4604b) {
            try {
                if (this.f4606d != null) {
                    return;
                }
                this.f4606d = context.getApplicationContext();
                o2<Boolean> o2Var = w2.b2;
                ct2 ct2Var = ct2.j;
                if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                    d();
                } else {
                    if (((Boolean) ct2Var.f.a(w2.a2)).booleanValue()) {
                        c.d.b.a.a.v.u.B.f.b(new cn2(this));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final gn2 b(jn2 jn2Var) {
        synchronized (this.f4604b) {
            if (this.f4607e == null) {
                return new gn2();
            }
            try {
                if (this.f4605c.p()) {
                    return this.f4607e.T1(jn2Var);
                }
                return this.f4607e.P1(jn2Var);
            } catch (RemoteException e2) {
                b.v.c.p1("Unable to call into cache service.", e2);
                return new gn2();
            }
        }
    }

    public final void d() {
        in2 in2Var;
        synchronized (this.f4604b) {
            try {
                if (this.f4606d == null || this.f4605c != null) {
                    return;
                }
                dn2 dn2Var = new dn2(this);
                en2 en2Var = new en2(this);
                synchronized (this) {
                    in2Var = new in2(this.f4606d, c.d.b.a.a.v.u.B.q.a(), dn2Var, en2Var);
                }
                this.f4605c = in2Var;
                in2Var.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
