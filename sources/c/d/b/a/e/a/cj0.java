package c.d.b.a.e.a;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class cj0 implements Callable<ej0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.a.v.c f3901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ur f3902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f3903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xm0 f3904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mk1 f3905e;
    public final uu0 f;
    public final Executor g;
    public final ga2 h;
    public final tm i;
    public final el1 j;

    public cj0(Context context, Executor executor, ga2 ga2Var, tm tmVar, c.d.b.a.a.v.c cVar, ur urVar, uu0 uu0Var, el1 el1Var, xm0 xm0Var, mk1 mk1Var) {
        this.f3903c = context;
        this.g = executor;
        this.h = ga2Var;
        this.i = tmVar;
        this.f3901a = cVar;
        this.f3902b = urVar;
        this.f = uu0Var;
        this.j = el1Var;
        this.f3904d = xm0Var;
        this.f3905e = mk1Var;
    }

    @Override // java.util.concurrent.Callable
    public final ej0 call() {
        final ej0 ej0Var = new ej0(this);
        synchronized (ej0Var) {
            final Context context = ej0Var.f4338c;
            final tm tmVar = ej0Var.h;
            final String str = (String) ct2.j.f.a(w2.J1);
            final ga2 ga2Var = ej0Var.g;
            final c.d.b.a.a.v.c cVar = ej0Var.f4337b;
            ct1<ir> ct1VarT = hu0.t(hu0.s(hu0.a(null), new is1(context, ga2Var, tmVar, cVar, str) { // from class: c.d.b.a.e.a.qr

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final Context f6936a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final ga2 f6937b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final tm f6938c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final c.d.b.a.a.v.c f6939d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final String f6940e;

                {
                    this.f6936a = context;
                    this.f6937b = ga2Var;
                    this.f6938c = tmVar;
                    this.f6939d = cVar;
                    this.f6940e = str;
                }

                @Override // c.d.b.a.e.a.is1
                public final ct1 a(Object obj) throws tr {
                    Context context2 = this.f6936a;
                    ga2 ga2Var2 = this.f6937b;
                    tm tmVar2 = this.f6938c;
                    c.d.b.a.a.v.c cVar2 = this.f6939d;
                    String str2 = this.f6940e;
                    ur urVar = c.d.b.a.a.v.u.B.f3185d;
                    ir irVarA = ur.a(context2, ws.b(), "", false, false, ga2Var2, null, tmVar2, null, null, cVar2, new yn2(), null, null);
                    final cn cnVar = new cn(irVarA);
                    ((pr) irVarA.L0()).h = new ss(cnVar) { // from class: c.d.b.a.e.a.sr

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final cn f7348b;

                        {
                            this.f7348b = cnVar;
                        }

                        @Override // c.d.b.a.e.a.ss
                        public final void a(boolean z) {
                            cn cnVar2 = this.f7348b;
                            cnVar2.a(cnVar2.f3940c);
                        }
                    };
                    irVarA.loadUrl(str2);
                    return cnVar;
                }
            }, zm.f8795e), new tp1(ej0Var) { // from class: c.d.b.a.e.a.ri0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final ej0 f7100a;

                {
                    this.f7100a = ej0Var;
                }

                @Override // c.d.b.a.e.a.tp1
                public final Object a(Object obj) {
                    ej0 ej0Var2 = this.f7100a;
                    ir irVar = (ir) obj;
                    irVar.G("/result", ej0Var2.i);
                    us usVarL0 = irVar.L0();
                    zi0 zi0Var = ej0Var2.f4336a;
                    ((pr) usVarL0).b(null, zi0Var, zi0Var, zi0Var, zi0Var, false, null, new c.d.b.a.a.v.d(ej0Var2.f4338c, null), null, null, ej0Var2.j, ej0Var2.k, ej0Var2.f4339d, ej0Var2.f4340e, null);
                    return irVar;
                }
            }, ej0Var.f);
            ej0Var.l = ct1VarT;
            b.v.c.v0(ct1VarT, "NativeJavascriptExecutor.initializeEngine");
        }
        return ej0Var;
    }
}
