package c.d.b.a.e.a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ai0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mg1 f3496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f3497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hk0 f3498c;

    public ai0(mg1 mg1Var, Executor executor, hk0 hk0Var) {
        this.f3496a = mg1Var;
        this.f3497b = executor;
        this.f3498c = hk0Var;
    }

    public final void a(ir irVar) {
        irVar.G("/video", e8.m);
        irVar.G("/videoMeta", e8.n);
        irVar.G("/precache", new rq());
        irVar.G("/delayPageLoaded", e8.q);
        irVar.G("/instrument", e8.o);
        irVar.G("/log", e8.h);
        irVar.G("/videoClicked", e8.i);
        pr prVar = (pr) irVar.L0();
        synchronized (prVar.f6748e) {
            prVar.o = true;
        }
        f8<ir> f8Var = e8.f4270a;
        irVar.G("/click", q7.f6823a);
        if (((Boolean) ct2.j.f.a(w2.L1)).booleanValue()) {
            irVar.G("/getNativeAdViewSignals", e8.t);
        }
        if (this.f3496a.f6043b != null) {
            pr prVar2 = (pr) irVar.L0();
            synchronized (prVar2.f6748e) {
                prVar2.p = true;
            }
            irVar.G("/open", new p8(null, null, null, null, null));
        } else {
            pr prVar3 = (pr) irVar.L0();
            synchronized (prVar3.f6748e) {
                prVar3.p = false;
            }
        }
        if (c.d.b.a.a.v.u.B.x.f(irVar.getContext())) {
            irVar.G("/logScionEvent", new l8(irVar.getContext()));
        }
    }
}
