package c.d.b.a.e.a;

import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class zw implements r40, e60, k50, tr2, g50 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f8858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f8859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hg1 f8860e;
    public final wf1 f;
    public final bl1 g;
    public final ug1 h;
    public final ga2 i;
    public final r3 j;
    public final WeakReference<View> k;

    @GuardedBy("this")
    public boolean l;

    @GuardedBy("this")
    public boolean m;

    public zw(Context context, Executor executor, ScheduledExecutorService scheduledExecutorService, hg1 hg1Var, wf1 wf1Var, bl1 bl1Var, ug1 ug1Var, View view, ga2 ga2Var, r3 r3Var, u3 u3Var) {
        this.f8857b = context;
        this.f8858c = executor;
        this.f8859d = scheduledExecutorService;
        this.f8860e = hg1Var;
        this.f = wf1Var;
        this.g = bl1Var;
        this.h = ug1Var;
        this.i = ga2Var;
        this.k = new WeakReference<>(view);
        this.j = r3Var;
    }

    @Override // c.d.b.a.e.a.r40
    public final void b() {
    }

    @Override // c.d.b.a.e.a.g50
    public final void b0(xr2 xr2Var) {
        if (((Boolean) ct2.j.f.a(w2.T0)).booleanValue()) {
            int i = xr2Var.f8422b;
            List<String> list = this.f.n;
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                StringBuilder sb = new StringBuilder(23);
                sb.append("2.");
                sb.append(i);
                arrayList.add(bl1.c(str, "@gw_mpe@", sb.toString()));
            }
            this.h.a(this.g.a(this.f8860e, this.f, arrayList));
        }
    }

    @Override // c.d.b.a.e.a.r40
    public final void c() {
    }

    @Override // c.d.b.a.e.a.r40
    public final void e() {
    }

    @Override // c.d.b.a.e.a.r40
    public final void f() {
        ug1 ug1Var = this.h;
        bl1 bl1Var = this.g;
        hg1 hg1Var = this.f8860e;
        wf1 wf1Var = this.f;
        ug1Var.a(bl1Var.a(hg1Var, wf1Var, wf1Var.i));
    }

    @Override // c.d.b.a.e.a.r40
    public final void g() {
        ug1 ug1Var = this.h;
        bl1 bl1Var = this.g;
        hg1 hg1Var = this.f8860e;
        wf1 wf1Var = this.f;
        ug1Var.a(bl1Var.a(hg1Var, wf1Var, wf1Var.g));
    }

    @Override // c.d.b.a.e.a.k50
    public final synchronized void i() {
        if (this.m) {
            return;
        }
        o2<Boolean> o2Var = w2.F1;
        ct2 ct2Var = ct2.j;
        String strF = ((Boolean) ct2Var.f.a(o2Var)).booleanValue() ? this.i.f4733b.f(this.f8857b, this.k.get(), null) : null;
        if (!(((Boolean) ct2Var.f.a(w2.f0)).booleanValue() && this.f8860e.f4989b.f4770b.g) && g4.f4696b.d().booleanValue()) {
            qs1 qs1Var = (qs1) hu0.r(qs1.x(hu0.a(null)), ((Long) ct2Var.f.a(w2.B0)).longValue(), TimeUnit.MILLISECONDS, this.f8859d);
            qs1Var.d(new vs1(qs1Var, new yw(this, strF)), this.f8858c);
            this.m = true;
            return;
        }
        ug1 ug1Var = this.h;
        bl1 bl1Var = this.g;
        hg1 hg1Var = this.f8860e;
        wf1 wf1Var = this.f;
        ug1Var.a(bl1Var.b(hg1Var, wf1Var, false, strF, null, wf1Var.f8146d));
        this.m = true;
    }

    @Override // c.d.b.a.e.a.e60
    public final synchronized void m() {
        ug1 ug1Var;
        List<String> listA;
        if (this.l) {
            ArrayList arrayList = new ArrayList(this.f.f8146d);
            arrayList.addAll(this.f.f);
            ug1Var = this.h;
            listA = this.g.b(this.f8860e, this.f, true, null, null, arrayList);
        } else {
            ug1 ug1Var2 = this.h;
            bl1 bl1Var = this.g;
            hg1 hg1Var = this.f8860e;
            wf1 wf1Var = this.f;
            ug1Var2.a(bl1Var.a(hg1Var, wf1Var, wf1Var.m));
            ug1Var = this.h;
            bl1 bl1Var2 = this.g;
            hg1 hg1Var2 = this.f8860e;
            wf1 wf1Var2 = this.f;
            listA = bl1Var2.a(hg1Var2, wf1Var2, wf1Var2.f);
        }
        ug1Var.a(listA);
        this.l = true;
    }

    @Override // c.d.b.a.e.a.r40
    public final void y(mi miVar, String str, String str2) {
        String str3;
        ug1 ug1Var = this.h;
        bl1 bl1Var = this.g;
        wf1 wf1Var = this.f;
        List<String> list = wf1Var.h;
        Objects.requireNonNull(bl1Var);
        ArrayList arrayList = new ArrayList();
        long jA = bl1Var.g.a();
        try {
            String str4 = ((ki) miVar).f5644b;
            String string = Integer.toString(((ki) miVar).f5645c);
            ig1 ig1Var = bl1Var.f;
            String str5 = "";
            if (ig1Var == null) {
                str3 = "";
            } else {
                str3 = ig1Var.f5183a;
                if (!TextUtils.isEmpty(str3) && pm.d()) {
                    str3 = "fakeForAdDebugLog";
                }
            }
            ig1 ig1Var2 = bl1Var.f;
            if (ig1Var2 != null) {
                str5 = ig1Var2.f5184b;
                if (!TextUtils.isEmpty(str5) && pm.d()) {
                    str5 = "fakeForAdDebugLog";
                }
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(b.v.c.q0(bl1.c(bl1.c(bl1.c(bl1.c(bl1.c(bl1.c(it.next(), "@gw_rwd_userid@", Uri.encode(str3)), "@gw_rwd_custom_data@", Uri.encode(str5)), "@gw_tmstmp@", Long.toString(jA)), "@gw_rwd_itm@", Uri.encode(str4)), "@gw_rwd_amt@", string), "@gw_sdkver@", bl1Var.f3742b), bl1Var.f3745e, wf1Var.Q));
            }
        } catch (RemoteException e2) {
            b.v.c.p1("Unable to determine award type and amount.", e2);
        }
        ug1Var.a(arrayList);
    }

    @Override // c.d.b.a.e.a.tr2
    public final void z() {
        o2<Boolean> o2Var = w2.f0;
        ct2 ct2Var = ct2.j;
        if (!(((Boolean) ct2Var.f.a(o2Var)).booleanValue() && this.f8860e.f4989b.f4770b.g) && g4.f4695a.d().booleanValue()) {
            r3 r3Var = this.j;
            MotionEvent motionEvent = r3Var.f7000a;
            MotionEvent motionEvent2 = r3Var.f7001b;
            qs1 qs1Var = (qs1) hu0.r(qs1.x(hu0.a(null)), ((Long) ct2Var.f.a(w2.B0)).longValue(), TimeUnit.MILLISECONDS, this.f8859d);
            qs1Var.d(new vs1(qs1Var, new xw(this)), this.f8858c);
            return;
        }
        ug1 ug1Var = this.h;
        bl1 bl1Var = this.g;
        hg1 hg1Var = this.f8860e;
        wf1 wf1Var = this.f;
        List<String> listA = bl1Var.a(hg1Var, wf1Var, wf1Var.f8145c);
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        ug1Var.b(listA, true == c.d.b.a.a.v.b.g1.f(this.f8857b) ? 2 : 1);
    }
}
