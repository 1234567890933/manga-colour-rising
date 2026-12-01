package c.d.b.a.e.a;

import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class fx0 extends ui implements a60 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public vi f4660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public h01 f4661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("this")
    public xz0 f4662d;

    @Override // c.d.b.a.e.a.vi
    public final synchronized void D(c.d.b.a.c.a aVar) {
        vi viVar = this.f4660b;
        if (viVar != null) {
            ((yz0) viVar).f8665e.zza();
        }
    }

    @Override // c.d.b.a.e.a.vi
    public final synchronized void H(c.d.b.a.c.a aVar) {
        vi viVar = this.f4660b;
        if (viVar != null) {
            ((yz0) viVar).f8664d.K0(s50.f7216a);
        }
    }

    @Override // c.d.b.a.e.a.vi
    public final synchronized void K2(c.d.b.a.c.a aVar, int i) {
        h01 h01Var = this.f4661c;
        if (h01Var != null) {
            h01Var.a(i);
        }
    }

    @Override // c.d.b.a.e.a.vi
    public final synchronized void M(c.d.b.a.c.a aVar) {
        h01 h01Var = this.f4661c;
        if (h01Var != null) {
            synchronized (h01Var) {
                h01Var.f4894c.a(null);
            }
        }
    }

    @Override // c.d.b.a.e.a.vi
    public final synchronized void M1(c.d.b.a.c.a aVar) {
        vi viVar = this.f4660b;
        if (viVar != null) {
            viVar.M1(aVar);
        }
    }

    @Override // c.d.b.a.e.a.a60
    public final synchronized void P1(h01 h01Var) {
        this.f4661c = h01Var;
    }

    @Override // c.d.b.a.e.a.vi
    public final synchronized void V(c.d.b.a.c.a aVar) {
        final xz0 xz0Var = this.f4662d;
        if (xz0Var != null) {
            Executor executor = xz0Var.f8462d.f8872b;
            final hg1 hg1Var = xz0Var.f8459a;
            final wf1 wf1Var = xz0Var.f8460b;
            final kv0 kv0Var = xz0Var.f8461c;
            executor.execute(new Runnable(xz0Var, hg1Var, wf1Var, kv0Var) { // from class: c.d.b.a.e.a.uz0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final xz0 f7822b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final hg1 f7823c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final wf1 f7824d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final kv0 f7825e;

                {
                    this.f7822b = xz0Var;
                    this.f7823c = hg1Var;
                    this.f7824d = wf1Var;
                    this.f7825e = kv0Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    xz0 xz0Var2 = this.f7822b;
                    hg1 hg1Var2 = this.f7823c;
                    wf1 wf1Var2 = this.f7824d;
                    kv0 kv0Var2 = this.f7825e;
                    zz0 zz0Var = xz0Var2.f8462d;
                    zz0.c(hg1Var2, wf1Var2, kv0Var2);
                }
            });
        }
    }

    @Override // c.d.b.a.e.a.vi
    public final synchronized void Z(c.d.b.a.c.a aVar) {
        vi viVar = this.f4660b;
        if (viVar != null) {
            ((yz0) viVar).f8662b.h0();
        }
    }

    @Override // c.d.b.a.e.a.vi
    public final synchronized void e1(c.d.b.a.c.a aVar) {
        vi viVar = this.f4660b;
        if (viVar != null) {
            ((yz0) viVar).f8664d.K0(x50.f8306a);
        }
    }

    @Override // c.d.b.a.e.a.vi
    public final synchronized void f0(c.d.b.a.c.a aVar, int i) {
        xz0 xz0Var = this.f4662d;
        if (xz0Var != null) {
            String strValueOf = String.valueOf(xz0Var.f8461c.f5729a);
            b.v.c.t1(strValueOf.length() != 0 ? "Fail to initialize adapter ".concat(strValueOf) : new String("Fail to initialize adapter "));
        }
    }

    @Override // c.d.b.a.e.a.vi
    public final synchronized void j1(c.d.b.a.c.a aVar, wi wiVar) {
        vi viVar = this.f4660b;
        if (viVar != null) {
            ((yz0) viVar).f8665e.K0(new va0(wiVar));
        }
    }

    @Override // c.d.b.a.e.a.vi
    public final synchronized void o3(c.d.b.a.c.a aVar) {
        vi viVar = this.f4660b;
        if (viVar != null) {
            ((yz0) viVar).f8663c.K0(o40.f6409a);
        }
    }
}
