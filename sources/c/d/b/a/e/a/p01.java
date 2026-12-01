package c.d.b.a.e.a;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class p01 implements hv0<yy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vz f6578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o3 f6579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dt1 f6580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bk1 f6581e;

    public p01(Context context, vz vzVar, bk1 bk1Var, dt1 dt1Var, o3 o3Var) {
        this.f6577a = context;
        this.f6578b = vzVar;
        this.f6581e = bk1Var;
        this.f6580d = dt1Var;
        this.f6579c = o3Var;
    }

    @Override // c.d.b.a.e.a.hv0
    public final boolean a(hg1 hg1Var, wf1 wf1Var) {
        bg1 bg1Var;
        return (this.f6579c == null || (bg1Var = wf1Var.r) == null || bg1Var.f3706a == null) ? false : true;
    }

    @Override // c.d.b.a.e.a.hv0
    public final ct1<yy> b(hg1 hg1Var, wf1 wf1Var) {
        zy zyVarC = this.f6578b.c(new m10(hg1Var, wf1Var, null), new n01(new View(this.f6577a), l01.f5757a, wf1Var.t.get(0)));
        nu nuVar = (nu) zyVarC;
        o01 o01Var = new o01(nuVar.L.a(), nuVar.X.a(), nuVar.b0.a(), nuVar.V0.a(), nuVar.o.a());
        bg1 bg1Var = wf1Var.r;
        final k3 k3Var = new k3(o01Var, bg1Var.f3707b, bg1Var.f3706a);
        bk1 bk1Var = this.f6581e;
        sj1 sj1VarC1 = wh1.c1(new hj1(this, k3Var) { // from class: c.d.b.a.e.a.m01

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final p01 f5953a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final k3 f5954b;

            {
                this.f5953a = this;
                this.f5954b = k3Var;
            }

            @Override // c.d.b.a.e.a.hj1
            public final void zza() {
                p01 p01Var = this.f5953a;
                p01Var.f6579c.W1(this.f5954b);
            }
        }, this.f6580d, vj1.CUSTOM_RENDER_SYN, bk1Var);
        return sj1VarC1.f.a(vj1.CUSTOM_RENDER_ACK, sj1VarC1.f()).c(hu0.a(zyVarC.h())).f();
    }
}
