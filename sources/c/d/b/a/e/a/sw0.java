package c.d.b.a.e.a;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class sw0 implements pv0<yy, ue, ex0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vz f7368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f7369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public gd f7370d;

    public sw0(Context context, vz vzVar) {
        this.f7367a = context;
        this.f7368b = vzVar;
    }

    @Override // c.d.b.a.e.a.pv0
    public final void a(hg1 hg1Var, wf1 wf1Var, kv0<ue, ex0> kv0Var) throws qg1 {
        try {
            kv0Var.f5730b.U(wf1Var.T);
            if (((Boolean) ct2.j.f.a(w2.u4)).booleanValue() && wf1Var.b0) {
                kv0Var.f5730b.b1(wf1Var.O, wf1Var.u.toString(), hg1Var.f4988a.f4324a.f6045d, new c.d.b.a.c.b(this.f7367a), new rw0(this, kv0Var), (ed) kv0Var.f5731c, hg1Var.f4988a.f4324a.f6046e);
            } else {
                kv0Var.f5730b.E0(wf1Var.O, wf1Var.u.toString(), hg1Var.f4988a.f4324a.f6045d, new c.d.b.a.c.b(this.f7367a), new rw0(this, kv0Var), (ed) kv0Var.f5731c, hg1Var.f4988a.f4324a.f6046e);
            }
        } catch (RemoteException e2) {
            throw new qg1(e2);
        }
    }

    @Override // c.d.b.a.e.a.pv0
    public final yy b(hg1 hg1Var, final wf1 wf1Var, final kv0 kv0Var) throws qg1 {
        final View view;
        if (((Boolean) ct2.j.f.a(w2.u4)).booleanValue() && wf1Var.b0) {
            try {
                view = (View) c.d.b.a.c.b.J1(this.f7370d.c());
                boolean zD = this.f7370d.d();
                if (view == null) {
                    throw new qg1(new Exception("BannerRtbAdapterWrapper interscrollerView should not be null"));
                }
                if (zD) {
                    try {
                        view = (View) ((ur1) hu0.s(hu0.a(null), new is1(this, view, wf1Var) { // from class: c.d.b.a.e.a.qw0

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final sw0 f6966a;

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final View f6967b;

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            public final wf1 f6968c;

                            {
                                this.f6966a = this;
                                this.f6967b = view;
                                this.f6968c = wf1Var;
                            }

                            @Override // c.d.b.a.e.a.is1
                            public final ct1 a(Object obj) {
                                sw0 sw0Var = this.f6966a;
                                return hu0.a(l00.a(sw0Var.f7367a, this.f6967b, this.f6968c));
                            }
                        }, zm.f8795e)).get();
                    } catch (InterruptedException | ExecutionException e2) {
                        throw new qg1(e2);
                    }
                }
            } catch (RemoteException e3) {
                throw new qg1(e3);
            }
        } else {
            view = this.f7369c;
        }
        zy zyVarC = this.f7368b.c(new m10(hg1Var, wf1Var, kv0Var.f5729a), new fz(view, null, new v00(kv0Var) { // from class: c.d.b.a.e.a.pw0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final kv0 f6769a;

            {
                this.f6769a = kv0Var;
            }

            @Override // c.d.b.a.e.a.v00
            public final a1 zza() throws qg1 {
                try {
                    return ((ue) this.f6769a.f5730b).f();
                } catch (RemoteException e4) {
                    throw new qg1(e4);
                }
            }
        }, wf1Var.t.get(0)));
        ((nu) zyVarC).V0.a().M0(view);
        ex0 ex0Var = (ex0) kv0Var.f5731c;
        e01 e01VarG = zyVarC.g();
        synchronized (ex0Var) {
            ex0Var.f4434b = e01VarG;
        }
        return zyVarC.h();
    }
}
