package c.d.b.a.e.a;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class s01 implements c.d.b.a.a.v.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dn f7188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hg1 f7189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wf1 f7190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z01 f7191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t01 f7192e;

    public s01(t01 t01Var, dn dnVar, hg1 hg1Var, wf1 wf1Var, z01 z01Var) {
        this.f7192e = t01Var;
        this.f7188a = dnVar;
        this.f7189b = hg1Var;
        this.f7190c = wf1Var;
        this.f7191d = z01Var;
    }

    @Override // c.d.b.a.a.v.h
    public final void a() {
    }

    @Override // c.d.b.a.a.v.h
    public final void b() {
    }

    @Override // c.d.b.a.a.v.h
    public final void c(View view) {
        dn dnVar = this.f7188a;
        d11 d11Var = this.f7192e.f7392d;
        hg1 hg1Var = this.f7189b;
        wf1 wf1Var = this.f7190c;
        z01 z01Var = this.f7191d;
        ib0 ib0VarC = d11Var.f4019a.c(new m10(hg1Var, wf1Var, null), new b11(a11.f3391a));
        c11 c11Var = new c11(ib0VarC);
        synchronized (z01Var) {
            z01Var.f8667a = c11Var;
        }
        dnVar.a(ib0VarC.h());
    }
}
