package c.d.b.a.e.a;

import android.app.NotificationManager;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public abstract class ct implements hw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("AppComponent.class")
    public static ct f3971a;

    public static ct c(Context context, xc xcVar, int i) {
        ct ctVarD = d(context, i);
        ctVarD.j().f7720b.compareAndSet(null, xcVar);
        return ctVarD;
    }

    @Deprecated
    public static ct d(Context context, int i) {
        ct ctVar;
        synchronized (ct.class) {
            ct ctVar2 = f3971a;
            if (ctVar2 != null) {
                return ctVar2;
            }
            tm tmVar = new tm(210402000, i, true, false, false);
            yt ytVar = new yt();
            synchronized (ct.class) {
                if (f3971a == null) {
                    dt dtVar = new dt();
                    dtVar.f4176a = tmVar;
                    dtVar.f4178c = new WeakReference<>(context);
                    dtVar.f4177b = context.getApplicationContext() != null ? context.getApplicationContext() : context;
                    et etVar = new et(dtVar);
                    iv ivVar = new iv(ytVar);
                    wh1.T0(etVar, et.class);
                    wh1.T0(ivVar, iv.class);
                    f3971a = new hv(etVar, ivVar, new fk1(), new rv(), new ch1());
                    w2.a(context);
                    c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
                    uVar.g.b(context, tmVar);
                    uVar.i.a(context);
                    c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
                    if (!g1Var.f) {
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction("android.intent.action.USER_PRESENT");
                        intentFilter.addAction("android.intent.action.SCREEN_OFF");
                        context.getApplicationContext().registerReceiver(new c.d.b.a.a.v.b.f1(g1Var), intentFilter);
                        g1Var.f = true;
                    }
                    c.d.b.a.a.v.b.g1 g1Var2 = uVar.f3184c;
                    if (!g1Var2.g) {
                        IntentFilter intentFilter2 = new IntentFilter();
                        intentFilter2.addAction("com.google.android.ads.intent.DEBUG_LOGGING_ENABLEMENT_CHANGED");
                        context.getApplicationContext().registerReceiver(new c.d.b.a.a.v.b.e1(), intentFilter2);
                        g1Var2.g = true;
                    }
                    Objects.requireNonNull(uVar.f3184c);
                    if (b.v.c.F()) {
                        if (((Boolean) ct2.j.f.a(w2.S4)).booleanValue()) {
                            ((ConnectivityManager) context.getSystemService("connectivity")).registerDefaultNetworkCallback(new c.d.b.a.a.v.b.d1());
                        }
                    }
                    b.v.c.t0(context);
                    uVar.f.a(context);
                    if (b.v.c.F() && !Arrays.asList(context.databaseList()).contains("AdMobOfflineBufferedPings.db")) {
                        ((NotificationManager) context.getSystemService("notification")).deleteNotificationChannel("offline_notification_channel");
                    }
                    uVar.y.a(context);
                    fk.b(context);
                    o2<Boolean> o2Var = w2.I3;
                    ct2 ct2Var = ct2.j;
                    if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                        if (!((Boolean) ct2Var.f.a(w2.l0)).booleanValue()) {
                            final mu0 mu0Var = new mu0(context, tmVar, new yn2(new co2(context)), new ut0(new qt0(context), f3971a.h()), UUID.randomUUID().toString(), f3971a.e());
                            final boolean zC = ((c.d.b.a.a.v.b.y0) uVar.g.e()).C();
                            try {
                                mu0Var.f6150c.a(new gj1(mu0Var, zC) { // from class: c.d.b.a.e.a.iu0

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final mu0 f5267a;

                                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                                    public final boolean f5268b;

                                    {
                                        this.f5267a = mu0Var;
                                        this.f5268b = zC;
                                    }

                                    /*  JADX ERROR: Type inference failed with stack overflow
                                        jadx.core.utils.exceptions.JadxOverflowException
                                        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                                        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                                        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
                                        */
                                    @Override // c.d.b.a.e.a.gj1
                                    public final java.lang.Object a(java.lang.Object r17) {
                                        /*
                                            Method dump skipped, instruction units count: 771
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.iu0.a(java.lang.Object):java.lang.Object");
                                    }
                                });
                            } catch (Exception e2) {
                                String strValueOf = String.valueOf(e2.getMessage());
                                b.v.c.n1(strValueOf.length() != 0 ? "Error in offline signals database startup: ".concat(strValueOf) : new String("Error in offline signals database startup: "));
                            }
                        }
                    }
                }
                ctVar = f3971a;
            }
            return ctVar;
        }
    }

    public abstract eu a(na1 na1Var);

    public abstract ru b();

    public abstract mk1 e();

    public abstract Executor f();

    public abstract ScheduledExecutorService g();

    public abstract dt1 h();

    public abstract e70 i();

    public abstract uk0 j();

    public abstract pv k();

    public abstract mu l();

    public abstract qu m();

    public abstract iu n();

    public abstract fu o();

    public abstract lu p();

    public abstract vu q();

    public abstract yu r();

    public abstract zt s();

    public abstract dv t();

    public abstract bv u();

    public abstract gv v();

    public abstract c.d.b.a.a.z.a.r w();

    public abstract dv0 x();

    public abstract ah1<ej0> y();

    public abstract kp0 z();
}
