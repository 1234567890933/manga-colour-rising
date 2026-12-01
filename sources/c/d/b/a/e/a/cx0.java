package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class cx0 implements hv0<yy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vz f3997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jw0 f3998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dt1 f3999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t40 f4000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ScheduledExecutorService f4001e;

    public cx0(vz vzVar, jw0 jw0Var, t40 t40Var, ScheduledExecutorService scheduledExecutorService, dt1 dt1Var) {
        this.f3997a = vzVar;
        this.f3998b = jw0Var;
        this.f4000d = t40Var;
        this.f4001e = scheduledExecutorService;
        this.f3999c = dt1Var;
    }

    @Override // c.d.b.a.e.a.hv0
    public final boolean a(hg1 hg1Var, wf1 wf1Var) {
        return hg1Var.f4988a.f4324a.a() != null && this.f3998b.a(hg1Var, wf1Var);
    }

    @Override // c.d.b.a.e.a.hv0
    public final ct1<yy> b(final hg1 hg1Var, final wf1 wf1Var) {
        return this.f3999c.d(new Callable(this, hg1Var, wf1Var) { // from class: c.d.b.a.e.a.zw0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final cx0 f8861a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final hg1 f8862b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final wf1 f8863c;

            {
                this.f8861a = this;
                this.f8862b = hg1Var;
                this.f8863c = wf1Var;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                cx0 cx0Var = this.f8861a;
                hg1 hg1Var2 = this.f8862b;
                wf1 wf1Var2 = this.f8863c;
                g00 g00VarA = cx0Var.f3997a.d(new m10(hg1Var2, wf1Var2, null), new h00(hg1Var2.f4988a.f4324a.a(), new Runnable(cx0Var, hg1Var2, wf1Var2) { // from class: c.d.b.a.e.a.ax0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final cx0 f3603b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final hg1 f3604c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final wf1 f3605d;

                    {
                        this.f3603b = cx0Var;
                        this.f3604c = hg1Var2;
                        this.f3605d = wf1Var2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        cx0 cx0Var2 = this.f3603b;
                        hg1 hg1Var3 = this.f3604c;
                        wf1 wf1Var3 = this.f3605d;
                        ct1 ct1VarR = hu0.r(cx0Var2.f3998b.b(hg1Var3, wf1Var3), wf1Var3.M, TimeUnit.SECONDS, cx0Var2.f4001e);
                        ct1VarR.d(new vs1(ct1VarR, new bx0(cx0Var2)), cx0Var2.f3999c);
                    }
                })).o.a();
                Objects.requireNonNull(g00VarA, "Cannot return null from a non-@Nullable @Provides method");
                return g00VarA;
            }
        });
    }
}
