package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class jw0 implements hv0<yy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vz f5493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hk0 f5495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mg1 f5496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f5497e;
    public final tp1<wf1, c.d.b.a.a.v.b.l> f;

    public jw0(vz vzVar, Context context, Executor executor, hk0 hk0Var, mg1 mg1Var, tp1<wf1, c.d.b.a.a.v.b.l> tp1Var) {
        this.f5494b = context;
        this.f5493a = vzVar;
        this.f5497e = executor;
        this.f5495c = hk0Var;
        this.f5496d = mg1Var;
        this.f = tp1Var;
    }

    @Override // c.d.b.a.e.a.hv0
    public final boolean a(hg1 hg1Var, wf1 wf1Var) {
        bg1 bg1Var = wf1Var.r;
        return (bg1Var == null || bg1Var.f3706a == null) ? false : true;
    }

    @Override // c.d.b.a.e.a.hv0
    public final ct1<yy> b(final hg1 hg1Var, final wf1 wf1Var) {
        return hu0.s(hu0.a(null), new is1(this, hg1Var, wf1Var) { // from class: c.d.b.a.e.a.dw0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final jw0 f4206a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final hg1 f4207b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final wf1 f4208c;

            {
                this.f4206a = this;
                this.f4207b = hg1Var;
                this.f4208c = wf1Var;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                final jw0 jw0Var = this.f4206a;
                hg1 hg1Var2 = this.f4207b;
                wf1 wf1Var2 = this.f4208c;
                hs2 hs2VarI0 = b.v.c.I0(jw0Var.f5494b, wf1Var2.t);
                final ir irVarA = jw0Var.f5495c.a(hs2VarI0, wf1Var2, hg1Var2.f4989b.f4770b);
                irVarA.U(wf1Var2.Q);
                final zy zyVarC = jw0Var.f5493a.c(new m10(hg1Var2, wf1Var2, null), new fz((((Boolean) ct2.j.f.a(w2.u4)).booleanValue() && wf1Var2.b0) ? l00.a(jw0Var.f5494b, irVarA.J(), wf1Var2) : new kk0(jw0Var.f5494b, irVarA.J(), jw0Var.f.a(wf1Var2)), irVarA, new v00(irVarA) { // from class: c.d.b.a.e.a.ew0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final ir f4432a;

                    {
                        this.f4432a = irVarA;
                    }

                    @Override // c.d.b.a.e.a.v00
                    public final a1 zza() {
                        return this.f4432a.f();
                    }
                }, b.v.c.T0(hs2VarI0)));
                ((nu) zyVarC).b1.a().a(irVarA, false, null);
                i50 i50VarD = zyVarC.d();
                k50 k50Var = new k50(irVarA) { // from class: c.d.b.a.e.a.fw0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final ir f4654b;

                    {
                        this.f4654b = irVarA;
                    }

                    @Override // c.d.b.a.e.a.k50
                    public final void i() {
                        ir irVar = this.f4654b;
                        if (irVar.L0() != null) {
                            ((pr) irVar.L0()).n();
                        }
                    }
                };
                dt1 dt1Var = zm.f;
                i50VarD.E0(k50Var, dt1Var);
                ((nu) zyVarC).b1.a();
                bg1 bg1Var = wf1Var2.r;
                ct1<?> ct1VarB = gk0.b(irVarA, bg1Var.f3707b, bg1Var.f3706a);
                if (wf1Var2.H) {
                    ((dn) ct1VarB).f4147b.d(new Runnable(irVarA) { // from class: c.d.b.a.e.a.gw0

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final ir f4874b;

                        {
                            this.f4874b = irVarA;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f4874b.e0();
                        }
                    }, jw0Var.f5497e);
                }
                ((dn) ct1VarB).f4147b.d(new Runnable(jw0Var, irVarA) { // from class: c.d.b.a.e.a.hw0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final jw0 f5090b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final ir f5091c;

                    {
                        this.f5090b = jw0Var;
                        this.f5091c = irVarA;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        jw0 jw0Var2 = this.f5090b;
                        ir irVar = this.f5091c;
                        Objects.requireNonNull(jw0Var2);
                        irVar.q0();
                        es esVarF = irVar.f();
                        d2 d2Var = jw0Var2.f5496d.f6042a;
                        if (d2Var == null || esVarF == null) {
                            return;
                        }
                        esVarF.E3(d2Var);
                    }
                }, jw0Var.f5497e);
                return hu0.t(ct1VarB, new tp1(zyVarC) { // from class: c.d.b.a.e.a.iw0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final zy f5277a;

                    {
                        this.f5277a = zyVarC;
                    }

                    @Override // c.d.b.a.e.a.tp1
                    public final Object a(Object obj2) {
                        return this.f5277a.h();
                    }
                }, dt1Var);
            }
        }, this.f5497e);
    }
}
