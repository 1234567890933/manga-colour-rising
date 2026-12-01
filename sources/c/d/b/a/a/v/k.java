package c.d.b.a.a.v;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import c.d.b.a.e.a.b82;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.fa2;
import c.d.b.a.e.a.g52;
import c.d.b.a.e.a.gp1;
import c.d.b.a.e.a.im;
import c.d.b.a.e.a.o2;
import c.d.b.a.e.a.pn1;
import c.d.b.a.e.a.sc2;
import c.d.b.a.e.a.tm;
import c.d.b.a.e.a.w2;
import c.d.b.a.e.a.wh1;
import c.d.b.a.e.a.zm;
import java.io.File;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable, b82 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3164e;
    public final boolean f;
    public final Executor g;
    public final pn1 h;
    public Context i;
    public final Context j;
    public tm k;
    public final tm l;
    public int n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<Object[]> f3161b = new Vector();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<b82> f3162c = new AtomicReference<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference<b82> f3163d = new AtomicReference<>();
    public final CountDownLatch m = new CountDownLatch(1);

    public k(Context context, tm tmVar) {
        boolean z = true;
        this.i = context;
        this.j = context;
        this.k = tmVar;
        this.l = tmVar;
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        this.g = executorServiceNewCachedThreadPool;
        pn1 pn1VarA = pn1.a(context, executorServiceNewCachedThreadPool);
        this.h = pn1VarA;
        o2<Boolean> o2Var = w2.j1;
        ct2 ct2Var = ct2.j;
        this.f = ((Boolean) ct2Var.f.a(o2Var)).booleanValue();
        if (((Boolean) ct2Var.f.a(w2.l1)).booleanValue()) {
            this.n = 2;
        } else {
            this.n = 1;
        }
        Context context2 = this.i;
        gp1 gp1Var = new gp1(this.i, wh1.q0(context2, pn1VarA), new i(this), ((Boolean) ct2Var.f.a(w2.k1)).booleanValue());
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (gp1.f) {
            sc2 sc2VarH = gp1Var.h(1);
            if (sc2VarH == null) {
                gp1Var.g(4025, jCurrentTimeMillis);
            } else {
                File fileC = gp1Var.c(sc2VarH.v());
                if (!new File(fileC, "pcam.jar").exists()) {
                    gp1Var.g(4026, jCurrentTimeMillis);
                } else if (new File(fileC, "pcbc").exists()) {
                    gp1Var.g(5019, jCurrentTimeMillis);
                } else {
                    gp1Var.g(4027, jCurrentTimeMillis);
                }
            }
            z = false;
        }
        this.f3164e = z;
        if (!((Boolean) ct2Var.f.a(w2.z1)).booleanValue()) {
            im imVar = ct2Var.f3976a;
            if (!im.h()) {
                run();
                return;
            }
        }
        zm.f8791a.execute(this);
    }

    public static final Context j(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }

    @Override // c.d.b.a.e.a.b82
    public final String a(Context context, String str, View view) {
        return b(context, str, view, null);
    }

    @Override // c.d.b.a.e.a.b82
    public final String b(Context context, String str, View view, Activity activity) {
        boolean z;
        b82 b82VarI;
        try {
            this.m.await();
            z = true;
        } catch (InterruptedException e2) {
            b.v.c.w1("Interrupted during GADSignals creation.", e2);
            z = false;
        }
        if (!z || (b82VarI = i()) == null) {
            return "";
        }
        h();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return b82VarI.b(context, str, view, activity);
    }

    @Override // c.d.b.a.e.a.b82
    public final String c(Context context) {
        boolean z;
        b82 b82VarI;
        try {
            this.m.await();
            z = true;
        } catch (InterruptedException e2) {
            b.v.c.w1("Interrupted during GADSignals creation.", e2);
            z = false;
        }
        if (!z || (b82VarI = i()) == null) {
            return "";
        }
        h();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return b82VarI.c(context);
    }

    @Override // c.d.b.a.e.a.b82
    public final void d(int i, int i2, int i3) {
        b82 b82VarI = i();
        if (b82VarI == null) {
            this.f3161b.add(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        } else {
            h();
            b82VarI.d(i, i2, i3);
        }
    }

    @Override // c.d.b.a.e.a.b82
    public final void e(View view) {
        b82 b82VarI = i();
        if (b82VarI != null) {
            b82VarI.e(view);
        }
    }

    @Override // c.d.b.a.e.a.b82
    public final String f(Context context, View view, Activity activity) {
        b82 b82VarI = i();
        return b82VarI != null ? b82VarI.f(context, view, null) : "";
    }

    @Override // c.d.b.a.e.a.b82
    public final void g(MotionEvent motionEvent) {
        b82 b82VarI = i();
        if (b82VarI == null) {
            this.f3161b.add(new Object[]{motionEvent});
        } else {
            h();
            b82VarI.g(motionEvent);
        }
    }

    public final void h() {
        b82 b82VarI = i();
        if (this.f3161b.isEmpty() || b82VarI == null) {
            return;
        }
        for (Object[] objArr : this.f3161b) {
            int length = objArr.length;
            if (length == 1) {
                b82VarI.g((MotionEvent) objArr[0]);
            } else if (length == 3) {
                b82VarI.d(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
            }
        }
        this.f3161b.clear();
    }

    public final b82 i() {
        return (((!this.f || this.f3164e) ? this.n : 1) == 2 ? this.f3163d : this.f3162c).get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            boolean z = this.k.f7522e;
            boolean z2 = false;
            if (!((Boolean) ct2.j.f.a(w2.C0)).booleanValue() && z) {
                z2 = true;
            }
            if (((!this.f || this.f3164e) ? this.n : 1) == 1) {
                this.f3162c.set(fa2.r(this.k.f7519b, j(this.i), z2, this.n));
                if (this.n == 2) {
                    this.g.execute(new j(this, z2));
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    this.f3163d.set(g52.h(this.k.f7519b, j(this.i), z2));
                } catch (NullPointerException e2) {
                    this.n = 1;
                    this.f3162c.set(fa2.r(this.k.f7519b, j(this.i), z2, this.n));
                    this.h.c(2031, System.currentTimeMillis() - jCurrentTimeMillis, e2);
                }
            }
            this.m.countDown();
            this.i = null;
            this.k = null;
        } catch (Throwable th) {
            this.m.countDown();
            this.i = null;
            this.k = null;
            throw th;
        }
    }
}
