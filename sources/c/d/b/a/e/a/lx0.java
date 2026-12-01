package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class lx0 implements hv0<hb0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hk0 f5932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dc0 f5933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mg1 f5934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f5935e;
    public final tm f;
    public final i8 g;
    public final boolean h = ((Boolean) ct2.j.f.a(w2.f5)).booleanValue();

    public lx0(Context context, tm tmVar, mg1 mg1Var, Executor executor, dc0 dc0Var, hk0 hk0Var, i8 i8Var) {
        this.f5931a = context;
        this.f5934d = mg1Var;
        this.f5933c = dc0Var;
        this.f5935e = executor;
        this.f = tmVar;
        this.f5932b = hk0Var;
        this.g = i8Var;
    }

    @Override // c.d.b.a.e.a.hv0
    public final boolean a(hg1 hg1Var, wf1 wf1Var) {
        bg1 bg1Var = wf1Var.r;
        return (bg1Var == null || bg1Var.f3706a == null) ? false : true;
    }

    @Override // c.d.b.a.e.a.hv0
    public final ct1<hb0> b(final hg1 hg1Var, final wf1 wf1Var) {
        final lk0 lk0Var = new lk0();
        ct1<hb0> ct1VarS = hu0.s(hu0.a(null), new is1(this, wf1Var, hg1Var, lk0Var) { // from class: c.d.b.a.e.a.gx0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final lx0 f4878a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final wf1 f4879b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final hg1 f4880c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final lk0 f4881d;

            {
                this.f4878a = this;
                this.f4879b = wf1Var;
                this.f4880c = hg1Var;
                this.f4881d = lk0Var;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                final lx0 lx0Var = this.f4878a;
                final wf1 wf1Var2 = this.f4879b;
                hg1 hg1Var2 = this.f4880c;
                lk0 lk0Var2 = this.f4881d;
                final ir irVarA = lx0Var.f5932b.a(lx0Var.f5934d.f6046e, wf1Var2, hg1Var2.f4989b.f4770b);
                irVarA.U(wf1Var2.Q);
                irVarA.J();
                Objects.requireNonNull(lk0Var2);
                dn dnVar = new dn();
                final ib0 ib0VarC = lx0Var.f5933c.c(new m10(hg1Var2, wf1Var2, null), new lb0(new kx0(lx0Var.f5931a, lx0Var.f, dnVar, wf1Var2, irVarA, lx0Var.f5934d, lx0Var.h, lx0Var.g), irVarA));
                dnVar.a(ib0VarC);
                ib0VarC.d().E0(new k50(irVarA) { // from class: c.d.b.a.e.a.ix0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final ir f5281b;

                    {
                        this.f5281b = irVarA;
                    }

                    @Override // c.d.b.a.e.a.k50
                    public final void i() {
                        ir irVar = this.f5281b;
                        if (irVar.L0() != null) {
                            ((pr) irVar.L0()).n();
                        }
                    }
                }, zm.f);
                ib0VarC.k().a(irVarA, true, lx0Var.h ? lx0Var.g : null);
                ib0VarC.k();
                bg1 bg1Var = wf1Var2.r;
                return hu0.t(gk0.b(irVarA, bg1Var.f3707b, bg1Var.f3706a), new tp1(lx0Var, irVarA, wf1Var2, ib0VarC) { // from class: c.d.b.a.e.a.jx0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final ir f5503a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final wf1 f5504b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final ib0 f5505c;

                    {
                        this.f5503a = irVarA;
                        this.f5504b = wf1Var2;
                        this.f5505c = ib0VarC;
                    }

                    @Override // c.d.b.a.e.a.tp1
                    public final Object a(Object obj2) {
                        ir irVar = this.f5503a;
                        wf1 wf1Var3 = this.f5504b;
                        ib0 ib0Var = this.f5505c;
                        if (wf1Var3.H) {
                            irVar.e0();
                        }
                        irVar.q0();
                        irVar.onPause();
                        return ib0Var.h();
                    }
                }, lx0Var.f5935e);
            }
        }, this.f5935e);
        ((ur1) ct1VarS).d(new Runnable(lk0Var) { // from class: c.d.b.a.e.a.hx0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final lk0 f5095b;

            {
                this.f5095b = lk0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f5095b.a();
            }
        }, this.f5935e);
        return ct1VarS;
    }
}
