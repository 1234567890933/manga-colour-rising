package c.d.b.a.e.a;

import android.os.Binder;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class ar0 implements wr0 {
    public static final Pattern f = Pattern.compile("Received error HTTP response code: (.*)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aq0 f3562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dt1 f3563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mg1 f3564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f3565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final yt0 f3566e;

    public ar0(mg1 mg1Var, aq0 aq0Var, dt1 dt1Var, ScheduledExecutorService scheduledExecutorService, yt0 yt0Var) {
        this.f3564c = mg1Var;
        this.f3562a = aq0Var;
        this.f3563b = dt1Var;
        this.f3565d = scheduledExecutorService;
        this.f3566e = yt0Var;
    }

    @Override // c.d.b.a.e.a.wr0
    public final ct1<hg1> a(final xh xhVar) {
        final aq0 aq0Var = this.f3562a;
        Objects.requireNonNull(aq0Var);
        String str = xhVar.f8374e;
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        ct1 xs1Var = c.d.b.a.a.v.b.g1.d(str) ? new xs1(new xr0(1)) : hu0.q(aq0Var.f3553a.d(new Callable(aq0Var, xhVar) { // from class: c.d.b.a.e.a.xp0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final aq0 f8411a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final xh f8412b;

            {
                this.f8411a = aq0Var;
                this.f8412b = xhVar;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                dn<InputStream> dnVar;
                aq0 aq0Var2 = this.f8411a;
                xh xhVar2 = this.f8412b;
                hr0 hr0Var = aq0Var2.f3555c;
                synchronized (hr0Var.f5472b) {
                    if (!hr0Var.f5473c) {
                        hr0Var.f5473c = true;
                        hr0Var.f5475e = xhVar2;
                        hr0Var.f.a();
                        hr0Var.f5471a.f4147b.d(new Runnable(hr0Var) { // from class: c.d.b.a.e.a.gr0

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final hr0 f4849b;

                            {
                                this.f4849b = hr0Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f4849b.d();
                            }
                        }, zm.f);
                    }
                    dnVar = hr0Var.f5471a;
                }
                return dnVar.get(((Integer) ct2.j.f.a(w2.e3)).intValue(), TimeUnit.SECONDS);
            }
        }), ExecutionException.class, yp0.f8607a, aq0Var.f3554b);
        final int callingUid = Binder.getCallingUid();
        ct1<hg1> ct1VarS = hu0.s(hu0.q(xs1Var, xr0.class, new is1(aq0Var, xhVar, callingUid) { // from class: c.d.b.a.e.a.zp0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final aq0 f8818a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final xh f8819b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f8820c;

            {
                this.f8818a = aq0Var;
                this.f8819b = xhVar;
                this.f8820c = callingUid;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                aq0 aq0Var2 = this.f8818a;
                return aq0Var2.f3556d.a().D3(this.f8819b, this.f8820c);
            }
        }, aq0Var.f3554b), new is1(this) { // from class: c.d.b.a.e.a.xq0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ar0 f8417a;

            {
                this.f8417a = this;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                return hu0.a(new hg1(new eg1(this.f8417a.f3564c), gg1.a(new InputStreamReader((InputStream) obj))));
            }
        }, this.f3563b);
        o2<Boolean> o2Var = w2.d3;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            ct1VarS = hu0.q(hu0.r(ct1VarS, ((Integer) ct2Var.f.a(w2.e3)).intValue(), TimeUnit.SECONDS, this.f3565d), TimeoutException.class, yq0.f8614a, zm.f);
        }
        ((ur1) ct1VarS).d(new vs1(ct1VarS, new zq0(this)), zm.f);
        return ct1VarS;
    }
}
