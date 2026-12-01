package c.d.b.a.e.a;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class fz0 implements pv0<mj0, ue, ex0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final pj0 f4671b;

    public fz0(Context context, pj0 pj0Var) {
        this.f4670a = context;
        this.f4671b = pj0Var;
    }

    @Override // c.d.b.a.e.a.pv0
    public final void a(hg1 hg1Var, wf1 wf1Var, kv0<ue, ex0> kv0Var) {
        try {
            kv0Var.f5730b.U(wf1Var.T);
            if (hg1Var.f4988a.f4324a.o.f4102a == 3) {
                kv0Var.f5730b.p3(wf1Var.O, wf1Var.u.toString(), hg1Var.f4988a.f4324a.f6045d, new c.d.b.a.c.b(this.f4670a), new ez0(kv0Var), (ed) kv0Var.f5731c);
            } else {
                kv0Var.f5730b.m2(wf1Var.O, wf1Var.u.toString(), hg1Var.f4988a.f4324a.f6045d, new c.d.b.a.c.b(this.f4670a), new ez0(kv0Var), (ed) kv0Var.f5731c);
            }
        } catch (RemoteException e2) {
            b.v.c.O0("Remote exception loading a rewarded RTB ad", e2);
        }
    }

    @Override // c.d.b.a.e.a.pv0
    public final mj0 b(hg1 hg1Var, wf1 wf1Var, kv0 kv0Var) {
        nx0 nx0Var = new nx0(wf1Var, (ue) kv0Var.f5730b, true);
        nj0 nj0VarC = this.f4671b.c(new m10(hg1Var, wf1Var, kv0Var.f5729a), new oj0(nx0Var));
        nx0Var.f6367d = nj0VarC.d();
        ((ex0) kv0Var.f5731c).E3(nj0VarC.n());
        return nj0VarC.h();
    }
}
