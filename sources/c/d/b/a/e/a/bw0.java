package c.d.b.a.e.a;

import android.content.Context;
import android.view.View;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class bw0 implements hv0<jy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dy f3807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f3808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hk0 f3809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f3810d;

    public bw0(dy dyVar, Context context, Executor executor, hk0 hk0Var) {
        this.f3808b = context;
        this.f3807a = dyVar;
        this.f3810d = executor;
        this.f3809c = hk0Var;
    }

    @Override // c.d.b.a.e.a.hv0
    public final boolean a(hg1 hg1Var, wf1 wf1Var) {
        bg1 bg1Var = wf1Var.r;
        return (bg1Var == null || bg1Var.f3706a == null) ? false : true;
    }

    @Override // c.d.b.a.e.a.hv0
    public final ct1<jy> b(final hg1 hg1Var, final wf1 wf1Var) {
        return hu0.s(hu0.a(null), new is1(this, hg1Var, wf1Var) { // from class: c.d.b.a.e.a.yv0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final bw0 f8644a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final hg1 f8645b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final wf1 f8646c;

            {
                this.f8644a = this;
                this.f8645b = hg1Var;
                this.f8646c = wf1Var;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                bw0 bw0Var = this.f8644a;
                hg1 hg1Var2 = this.f8645b;
                wf1 wf1Var2 = this.f8646c;
                hs2 hs2VarI0 = b.v.c.I0(bw0Var.f3808b, wf1Var2.t);
                final ir irVarA = bw0Var.f3809c.a(hs2VarI0, wf1Var2, hg1Var2.f4989b.f4770b);
                xx xxVarC = bw0Var.f3807a.c(new m10(hg1Var2, wf1Var2, null), new yx(irVarA.J(), irVarA, b.v.c.T0(hs2VarI0), wf1Var2.U, wf1Var2.Y, wf1Var2.J));
                ((ju) xxVarC).F0.a().a(irVarA, false, null);
                i50 i50VarD = xxVarC.d();
                k50 k50Var = new k50(irVarA) { // from class: c.d.b.a.e.a.zv0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final ir f8856b;

                    {
                        this.f8856b = irVarA;
                    }

                    @Override // c.d.b.a.e.a.k50
                    public final void i() {
                        ir irVar = this.f8856b;
                        if (irVar.L0() != null) {
                            ((pr) irVar.L0()).n();
                        }
                    }
                };
                dt1 dt1Var = zm.f;
                i50VarD.E0(k50Var, dt1Var);
                ((ju) xxVarC).F0.a();
                bg1 bg1Var = wf1Var2.r;
                return hu0.t(gk0.b(irVarA, bg1Var.f3707b, bg1Var.f3706a), new tp1(xxVarC) { // from class: c.d.b.a.e.a.aw0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final xx f3597a;

                    {
                        this.f3597a = xxVarC;
                    }

                    @Override // c.d.b.a.e.a.tp1
                    public final Object a(Object obj2) {
                        ju juVar = (ju) this.f3597a;
                        hg1 hg1Var3 = juVar.f5487b.f5957a;
                        Objects.requireNonNull(hg1Var3, "Cannot return null from a non-@Nullable @Provides method");
                        wf1 wf1Var3 = juVar.f5487b.f5958b;
                        Objects.requireNonNull(wf1Var3, "Cannot return null from a non-@Nullable @Provides method");
                        p50 p50VarA = juVar.q.a();
                        c60 c60VarA = juVar.f0.a();
                        md1 md1Var = juVar.G0.f5724e.n;
                        wf1 wf1Var4 = juVar.f5487b.f5958b;
                        Objects.requireNonNull(wf1Var4, "Cannot return null from a non-@Nullable @Provides method");
                        k40 k40Var = new k40(wf1Var4, juVar.f5487b.f5959c, juVar.G0.S0.a());
                        p70 p70VarA = juVar.r.a();
                        int i = oq1.f6533d;
                        nq1 nq1Var = new nq1(2);
                        nq1Var.f(juVar.G0.f5724e.f);
                        ap0 ap0VarA = juVar.G0.y.a();
                        dt1 dt1Var2 = zm.f8791a;
                        Objects.requireNonNull(dt1Var2, "Cannot return null from a non-@Nullable @Provides method");
                        nq1Var.d(new la0(ap0VarA, dt1Var2));
                        w00 w00Var = new w00(hg1Var3, wf1Var3, p50VarA, c60VarA, md1Var, k40Var, p70VarA, new g60(nq1Var.g()));
                        yx yxVar = juVar.f5488c;
                        View view = yxVar.f8653a;
                        ir irVar = yxVar.f8654b;
                        xf1 xf1Var = yxVar.f8655c;
                        int i2 = yxVar.f8656d;
                        boolean z = yxVar.f8657e;
                        boolean z2 = yxVar.f;
                        xm0 xm0VarA = juVar.G0.Z1.R.a();
                        hg1 hg1Var4 = juVar.f5487b.f5957a;
                        Objects.requireNonNull(hg1Var4, "Cannot return null from a non-@Nullable @Provides method");
                        return new jy(w00Var, view, irVar, xf1Var, i2, z, z2, new cy(xm0VarA, hg1Var4, juVar.G0.Z1.n.a()));
                    }
                }, dt1Var);
            }
        }, this.f3810d);
    }
}
