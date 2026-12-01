package c.d.b.a.e.a;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class hy0 implements pv0<fe0, ue, ex0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zc0 f5097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public md f5098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final tm f5099d;

    public hy0(Context context, zc0 zc0Var, tm tmVar) {
        this.f5096a = context;
        this.f5097b = zc0Var;
        this.f5099d = tmVar;
    }

    @Override // c.d.b.a.e.a.pv0
    public final void a(hg1 hg1Var, wf1 wf1Var, kv0<ue, ex0> kv0Var) throws qg1 {
        try {
            kv0Var.f5730b.U(wf1Var.T);
            if (this.f5099d.f7521d < ((Integer) ct2.j.f.a(w2.X0)).intValue()) {
                kv0Var.f5730b.z1(wf1Var.O, wf1Var.u.toString(), hg1Var.f4988a.f4324a.f6045d, new c.d.b.a.c.b(this.f5096a), new gy0(this, kv0Var), (ed) kv0Var.f5731c);
            } else {
                kv0Var.f5730b.E1(wf1Var.O, wf1Var.u.toString(), hg1Var.f4988a.f4324a.f6045d, new c.d.b.a.c.b(this.f5096a), new gy0(this, kv0Var), (ed) kv0Var.f5731c, hg1Var.f4988a.f4324a.i);
            }
        } catch (RemoteException e2) {
            throw new qg1(e2);
        }
    }

    @Override // c.d.b.a.e.a.pv0
    public final fe0 b(hg1 hg1Var, wf1 wf1Var, kv0 kv0Var) throws yy0 {
        if (!hg1Var.f4988a.f4324a.g.contains(Integer.toString(6))) {
            throw new yy0(2, "Unified must be used for RTB.");
        }
        ke0 ke0VarL = ke0.l(this.f5098c);
        if (!hg1Var.f4988a.f4324a.g.contains(Integer.toString(ke0VarL.r()))) {
            throw new yy0(1, "No corresponding native ad listener");
        }
        me0 me0VarD = this.f5097b.d(new m10(hg1Var, wf1Var, kv0Var.f5729a), new we0(ke0VarL), new jg0(null, null, this.f5098c));
        ex0 ex0Var = (ex0) kv0Var.f5731c;
        e01 e01VarG = me0VarD.g();
        synchronized (ex0Var) {
            ex0Var.f4434b = e01VarG;
        }
        return me0VarD.h();
    }
}
