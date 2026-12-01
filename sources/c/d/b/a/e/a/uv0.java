package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class uv0 implements hv0<ry> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final my f7800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f7801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hk0 f7802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mg1 f7803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f7804e;
    public final tm f;
    public final i8 g;
    public final boolean h = ((Boolean) ct2.j.f.a(w2.f5)).booleanValue();

    public uv0(my myVar, Context context, Executor executor, hk0 hk0Var, mg1 mg1Var, tm tmVar, i8 i8Var) {
        this.f7801b = context;
        this.f7800a = myVar;
        this.f7804e = executor;
        this.f7802c = hk0Var;
        this.f7803d = mg1Var;
        this.f = tmVar;
        this.g = i8Var;
    }

    @Override // c.d.b.a.e.a.hv0
    public final boolean a(hg1 hg1Var, wf1 wf1Var) {
        bg1 bg1Var = wf1Var.r;
        return (bg1Var == null || bg1Var.f3706a == null) ? false : true;
    }

    @Override // c.d.b.a.e.a.hv0
    public final ct1<ry> b(final hg1 hg1Var, final wf1 wf1Var) {
        final lk0 lk0Var = new lk0();
        ct1<ry> ct1VarS = hu0.s(hu0.a(null), new is1(this, wf1Var, hg1Var, lk0Var) { // from class: c.d.b.a.e.a.qv0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final uv0 f6961a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final wf1 f6962b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final hg1 f6963c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final lk0 f6964d;

            {
                this.f6961a = this;
                this.f6962b = wf1Var;
                this.f6963c = hg1Var;
                this.f6964d = lk0Var;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                final uv0 uv0Var = this.f6961a;
                final wf1 wf1Var2 = this.f6962b;
                hg1 hg1Var2 = this.f6963c;
                lk0 lk0Var2 = this.f6964d;
                final ir irVarA = uv0Var.f7802c.a(uv0Var.f7803d.f6046e, wf1Var2, hg1Var2.f4989b.f4770b);
                irVarA.U(wf1Var2.Q);
                irVarA.J();
                Objects.requireNonNull(lk0Var2);
                dn dnVar = new dn();
                final ky kyVarC = uv0Var.f7800a.c(new m10(hg1Var2, wf1Var2, null), new lb0(new wv0(uv0Var.f, dnVar, wf1Var2, irVarA, uv0Var.f7803d, uv0Var.h, uv0Var.g), irVarA), new ly(wf1Var2.U));
                kyVarC.i().a(irVarA, false, uv0Var.h ? uv0Var.g : null);
                dnVar.a(kyVarC);
                kyVarC.d().E0(new k50(irVarA) { // from class: c.d.b.a.e.a.sv0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final ir f7365b;

                    {
                        this.f7365b = irVarA;
                    }

                    @Override // c.d.b.a.e.a.k50
                    public final void i() {
                        ir irVar = this.f7365b;
                        if (irVar.L0() != null) {
                            ((pr) irVar.L0()).n();
                        }
                    }
                }, zm.f);
                kyVarC.i();
                bg1 bg1Var = wf1Var2.r;
                return hu0.t(gk0.b(irVarA, bg1Var.f3707b, bg1Var.f3706a), new tp1(uv0Var, irVarA, wf1Var2, kyVarC) { // from class: c.d.b.a.e.a.tv0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final ir f7575a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final wf1 f7576b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final ky f7577c;

                    {
                        this.f7575a = irVarA;
                        this.f7576b = wf1Var2;
                        this.f7577c = kyVarC;
                    }

                    @Override // c.d.b.a.e.a.tp1
                    public final Object a(Object obj2) {
                        ir irVar = this.f7575a;
                        wf1 wf1Var3 = this.f7576b;
                        ky kyVar = this.f7577c;
                        if (wf1Var3.H) {
                            irVar.e0();
                        }
                        irVar.q0();
                        irVar.onPause();
                        return kyVar.h();
                    }
                }, uv0Var.f7804e);
            }
        }, this.f7804e);
        ((ur1) ct1VarS).d(new Runnable(lk0Var) { // from class: c.d.b.a.e.a.rv0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final lk0 f7167b;

            {
                this.f7167b = lk0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f7167b.a();
            }
        }, this.f7804e);
        return ct1VarS;
    }
}
