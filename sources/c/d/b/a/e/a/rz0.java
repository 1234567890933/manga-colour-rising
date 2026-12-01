package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class rz0 implements hv0<mj0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hk0 f7179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pj0 f7180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mg1 f7181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f7182e;
    public final tm f;
    public final i8 g;
    public final boolean h = ((Boolean) ct2.j.f.a(w2.f5)).booleanValue();

    public rz0(Context context, tm tmVar, mg1 mg1Var, Executor executor, pj0 pj0Var, hk0 hk0Var, i8 i8Var) {
        this.f7178a = context;
        this.f7181d = mg1Var;
        this.f7180c = pj0Var;
        this.f7182e = executor;
        this.f = tmVar;
        this.f7179b = hk0Var;
        this.g = i8Var;
    }

    @Override // c.d.b.a.e.a.hv0
    public final boolean a(hg1 hg1Var, wf1 wf1Var) {
        bg1 bg1Var = wf1Var.r;
        return (bg1Var == null || bg1Var.f3706a == null) ? false : true;
    }

    @Override // c.d.b.a.e.a.hv0
    public final ct1<mj0> b(final hg1 hg1Var, final wf1 wf1Var) {
        final lk0 lk0Var = new lk0();
        ct1<mj0> ct1VarS = hu0.s(hu0.a(null), new is1(this, wf1Var, hg1Var, lk0Var) { // from class: c.d.b.a.e.a.kz0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final rz0 f5751a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final wf1 f5752b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final hg1 f5753c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final lk0 f5754d;

            {
                this.f5751a = this;
                this.f5752b = wf1Var;
                this.f5753c = hg1Var;
                this.f5754d = lk0Var;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                final rz0 rz0Var = this.f5751a;
                final wf1 wf1Var2 = this.f5752b;
                hg1 hg1Var2 = this.f5753c;
                lk0 lk0Var2 = this.f5754d;
                final ir irVarA = rz0Var.f7179b.a(rz0Var.f7181d.f6046e, wf1Var2, hg1Var2.f4989b.f4770b);
                irVarA.U(wf1Var2.Q);
                irVarA.J();
                Objects.requireNonNull(lk0Var2);
                dn dnVar = new dn();
                final nj0 nj0VarC = rz0Var.f7180c.c(new m10(hg1Var2, wf1Var2, null), new oj0(new qz0(rz0Var.f7178a, rz0Var.f7179b, rz0Var.f7181d, rz0Var.f, wf1Var2, dnVar, irVarA, rz0Var.g, rz0Var.h), irVarA));
                dnVar.a(nj0VarC);
                irVarA.G("/reward", new v8(nj0VarC.k()));
                nj0VarC.d().E0(new k50(irVarA) { // from class: c.d.b.a.e.a.mz0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final ir f6168b;

                    {
                        this.f6168b = irVarA;
                    }

                    @Override // c.d.b.a.e.a.k50
                    public final void i() {
                        ir irVar = this.f6168b;
                        if (irVar.L0() != null) {
                            ((pr) irVar.L0()).n();
                        }
                    }
                }, zm.f);
                nj0VarC.l().a(irVarA, true, rz0Var.h ? rz0Var.g : null);
                nj0VarC.l();
                bg1 bg1Var = wf1Var2.r;
                return hu0.t(gk0.b(irVarA, bg1Var.f3707b, bg1Var.f3706a), new tp1(rz0Var, irVarA, wf1Var2, nj0VarC) { // from class: c.d.b.a.e.a.nz0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final ir f6375a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final wf1 f6376b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final nj0 f6377c;

                    {
                        this.f6375a = irVarA;
                        this.f6376b = wf1Var2;
                        this.f6377c = nj0VarC;
                    }

                    @Override // c.d.b.a.e.a.tp1
                    public final Object a(Object obj2) {
                        ir irVar = this.f6375a;
                        wf1 wf1Var3 = this.f6376b;
                        nj0 nj0Var = this.f6377c;
                        if (wf1Var3.H) {
                            irVar.e0();
                        }
                        irVar.q0();
                        irVar.onPause();
                        return nj0Var.h();
                    }
                }, rz0Var.f7182e);
            }
        }, this.f7182e);
        ((ur1) ct1VarS).d(new Runnable(lk0Var) { // from class: c.d.b.a.e.a.lz0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final lk0 f5946b;

            {
                this.f5946b = lk0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f5946b.a();
            }
        }, this.f7182e);
        return ct1VarS;
    }
}
