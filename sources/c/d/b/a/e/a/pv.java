package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class pv extends g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final tm f6764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final uk0 f6765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final jv0<zg1, fx0> f6766e;
    public final k11 f;
    public final uo0 g;
    public final yk h;
    public final al0 i;
    public final kp0 j;

    @GuardedBy("this")
    public boolean k = false;

    public pv(Context context, tm tmVar, uk0 uk0Var, jv0<zg1, fx0> jv0Var, k11 k11Var, uo0 uo0Var, yk ykVar, al0 al0Var, kp0 kp0Var) {
        this.f6763b = context;
        this.f6764c = tmVar;
        this.f6765d = uk0Var;
        this.f6766e = jv0Var;
        this.f = k11Var;
        this.g = uo0Var;
        this.h = ykVar;
        this.i = al0Var;
        this.j = kp0Var;
    }

    public final synchronized boolean D3() {
        return c.d.b.a.a.v.u.B.h.b();
    }

    public final void E3(y1 y1Var) {
        yk ykVar = this.h;
        Context context = this.f6763b;
        Objects.requireNonNull(ykVar);
        dk dkVarA = fk.b(context).a();
        dkVarA.f4123b.a(-1, dkVarA.f4122a.a());
        if (((Boolean) ct2.j.f.a(w2.e0)).booleanValue() && ykVar.f(context) && yk.m(context)) {
            synchronized (ykVar.l) {
            }
        }
    }

    public final synchronized void F0(boolean z) {
        c.d.b.a.a.v.b.e eVar = c.d.b.a.a.v.u.B.h;
        synchronized (eVar) {
            eVar.f3055a = z;
        }
    }

    public final synchronized float j() {
        return c.d.b.a.a.v.u.B.h.a();
    }
}
