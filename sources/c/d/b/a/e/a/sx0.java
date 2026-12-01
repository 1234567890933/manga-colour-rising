package c.d.b.a.e.a;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class sx0 implements pv0<hb0, ue, ex0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dc0 f7375b;

    public sx0(Context context, dc0 dc0Var) {
        this.f7374a = context;
        this.f7375b = dc0Var;
    }

    @Override // c.d.b.a.e.a.pv0
    public final void a(hg1 hg1Var, wf1 wf1Var, kv0<ue, ex0> kv0Var) throws qg1 {
        try {
            kv0Var.f5730b.U(wf1Var.T);
            kv0Var.f5730b.D0(wf1Var.O, wf1Var.u.toString(), hg1Var.f4988a.f4324a.f6045d, new c.d.b.a.c.b(this.f7374a), new rx0(kv0Var), (ed) kv0Var.f5731c);
        } catch (RemoteException e2) {
            throw new qg1(e2);
        }
    }

    @Override // c.d.b.a.e.a.pv0
    public final hb0 b(hg1 hg1Var, wf1 wf1Var, kv0 kv0Var) {
        nx0 nx0Var = new nx0(wf1Var, (ue) kv0Var.f5730b, false);
        ib0 ib0VarC = this.f7375b.c(new m10(hg1Var, wf1Var, kv0Var.f5729a), new lb0(nx0Var, null));
        nx0Var.f6367d = ib0VarC.d();
        ((ex0) kv0Var.f5731c).E3(ib0VarC.g());
        return ib0VarC.h();
    }
}
