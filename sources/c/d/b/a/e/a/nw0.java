package c.d.b.a.e.a;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class nw0 implements pv0<yy, zg1, ex0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vz f6360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f6361c;

    public nw0(Context context, vz vzVar, Executor executor) {
        this.f6359a = context;
        this.f6360b = vzVar;
        this.f6361c = executor;
    }

    @Override // c.d.b.a.e.a.pv0
    public final void a(hg1 hg1Var, wf1 wf1Var, kv0<zg1, ex0> kv0Var) throws qg1 {
        hs2 hs2VarI0;
        hs2 hs2Var = hg1Var.f4988a.f4324a.f6046e;
        if (hs2Var.o) {
            Context context = this.f6359a;
            int i = hs2Var.f;
            int i2 = hs2Var.f5074c;
            c.d.b.a.a.f fVar = new c.d.b.a.a.f(i, i2);
            fVar.f2969d = true;
            fVar.f2970e = i2;
            hs2VarI0 = new hs2(context, fVar);
        } else {
            if (((Boolean) ct2.j.f.a(w2.u4)).booleanValue() && wf1Var.b0) {
                Context context2 = this.f6359a;
                int i3 = hs2Var.f;
                int i4 = hs2Var.f5074c;
                c.d.b.a.a.f fVar2 = new c.d.b.a.a.f(i3, i4);
                fVar2.f = true;
                fVar2.g = i4;
                hs2VarI0 = new hs2(context2, fVar2);
            } else {
                hs2VarI0 = b.v.c.I0(this.f6359a, wf1Var.t);
            }
        }
        hs2 hs2Var2 = hs2VarI0;
        if (((Boolean) ct2.j.f.a(w2.u4)).booleanValue() && wf1Var.b0) {
            zg1 zg1Var = kv0Var.f5730b;
            Context context3 = this.f6359a;
            ds2 ds2Var = hg1Var.f4988a.f4324a.f6045d;
            String string = wf1Var.u.toString();
            String strK = c.d.b.a.a.v.b.h0.k(wf1Var.r);
            ed edVar = (ed) kv0Var.f5731c;
            Objects.requireNonNull(zg1Var);
            try {
                zg1Var.f8751a.u2(new c.d.b.a.c.b(context3), hs2Var2, ds2Var, string, strK, edVar);
                return;
            } catch (Throwable th) {
                throw new qg1(th);
            }
        }
        zg1 zg1Var2 = kv0Var.f5730b;
        Context context4 = this.f6359a;
        ds2 ds2Var2 = hg1Var.f4988a.f4324a.f6045d;
        String string2 = wf1Var.u.toString();
        String strK2 = c.d.b.a.a.v.b.h0.k(wf1Var.r);
        ed edVar2 = (ed) kv0Var.f5731c;
        Objects.requireNonNull(zg1Var2);
        try {
            zg1Var2.f8751a.I0(new c.d.b.a.c.b(context4), hs2Var2, ds2Var2, string2, strK2, edVar2);
        } catch (Throwable th2) {
            throw new qg1(th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.pv0
    public final yy b(hg1 hg1Var, final wf1 wf1Var, kv0 kv0Var) throws qg1 {
        final View view;
        if (((Boolean) ct2.j.f.a(w2.u4)).booleanValue() && wf1Var.b0) {
            zg1 zg1Var = (zg1) kv0Var.f5730b;
            Objects.requireNonNull(zg1Var);
            try {
                gd gdVarF = zg1Var.f8751a.F();
                if (gdVarF == null) {
                    b.v.c.n1("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad.");
                    throw new qg1(new Exception("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad."));
                }
                try {
                    view = (View) c.d.b.a.c.b.J1(gdVarF.c());
                    boolean zD = gdVarF.d();
                    if (view == null) {
                        throw new qg1(new Exception("BannerAdapterWrapper interscrollerView should not be null"));
                    }
                    if (zD) {
                        try {
                            view = (View) ((ur1) hu0.s(hu0.a(null), new is1(this, view, wf1Var) { // from class: c.d.b.a.e.a.mw0

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final nw0 f6157a;

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final View f6158b;

                                /* JADX INFO: renamed from: c, reason: collision with root package name */
                                public final wf1 f6159c;

                                {
                                    this.f6157a = this;
                                    this.f6158b = view;
                                    this.f6159c = wf1Var;
                                }

                                @Override // c.d.b.a.e.a.is1
                                public final ct1 a(Object obj) {
                                    nw0 nw0Var = this.f6157a;
                                    return hu0.a(l00.a(nw0Var.f6359a, this.f6158b, this.f6159c));
                                }
                            }, zm.f8795e)).get();
                        } catch (InterruptedException | ExecutionException e2) {
                            throw new qg1(e2);
                        }
                    }
                } catch (RemoteException e3) {
                    throw new qg1(e3);
                }
            } catch (Throwable th) {
                throw new qg1(th);
            }
        } else {
            zg1 zg1Var2 = (zg1) kv0Var.f5730b;
            Objects.requireNonNull(zg1Var2);
            try {
                view = (View) c.d.b.a.c.b.J1(zg1Var2.f8751a.d());
            } catch (Throwable th2) {
                throw new qg1(th2);
            }
        }
        vz vzVar = this.f6360b;
        m10 m10Var = new m10(hg1Var, wf1Var, kv0Var.f5729a);
        final zg1 zg1Var3 = (zg1) kv0Var.f5730b;
        zy zyVarC = vzVar.c(m10Var, new fz(view, null, new v00(zg1Var3) { // from class: c.d.b.a.e.a.lw0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final zg1 f5925a;

            {
                this.f5925a = zg1Var3;
            }

            @Override // c.d.b.a.e.a.v00
            public final a1 zza() throws qg1 {
                zg1 zg1Var4 = this.f5925a;
                Objects.requireNonNull(zg1Var4);
                try {
                    return zg1Var4.f8751a.C();
                } catch (Throwable th3) {
                    throw new qg1(th3);
                }
            }
        }, wf1Var.t.get(0)));
        ((nu) zyVarC).V0.a().M0(view);
        zyVarC.a().E0(new uw((zg1) kv0Var.f5730b), this.f6361c);
        ex0 ex0Var = (ex0) kv0Var.f5731c;
        k01 k01VarF = zyVarC.f();
        synchronized (ex0Var) {
            ex0Var.f4434b = k01VarF;
        }
        return zyVarC.h();
    }
}
