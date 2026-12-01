package c.d.b.a.e.a;

import android.content.Context;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class uo0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7758d;
    public final Context f;
    public final WeakReference<Context> g;
    public final uk0 h;
    public final Executor i;
    public final Executor j;
    public final ScheduledExecutorService k;
    public final gn0 l;
    public final tm m;
    public final Map<String, m9> n;
    public final v90 o;
    public boolean p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7755a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7756b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7757c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dn<Boolean> f7759e = new dn<>();

    public uo0(Executor executor, Context context, WeakReference<Context> weakReference, Executor executor2, uk0 uk0Var, ScheduledExecutorService scheduledExecutorService, gn0 gn0Var, tm tmVar, v90 v90Var) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.n = concurrentHashMap;
        this.p = true;
        this.h = uk0Var;
        this.f = context;
        this.g = weakReference;
        this.i = executor2;
        this.k = scheduledExecutorService;
        this.j = executor;
        this.l = gn0Var;
        this.m = tmVar;
        this.o = v90Var;
        this.f7758d = c.d.b.a.a.v.u.B.j.c();
        concurrentHashMap.put("com.google.android.gms.ads.MobileAds", new m9("com.google.android.gms.ads.MobileAds", false, 0, ""));
    }

    public static void c(uo0 uo0Var, String str, boolean z, String str2, int i) {
        uo0Var.n.put(str, new m9(str, z, i, str2));
    }

    public final void a() {
        if (!k4.f5544a.d().booleanValue()) {
            int i = this.m.f7521d;
            o2<Integer> o2Var = w2.a1;
            ct2 ct2Var = ct2.j;
            if (i >= ((Integer) ct2Var.f.a(o2Var)).intValue() && this.p) {
                if (this.f7755a) {
                    return;
                }
                synchronized (this) {
                    if (this.f7755a) {
                        return;
                    }
                    this.l.d();
                    this.o.K0(t90.f7433a);
                    dn<Boolean> dnVar = this.f7759e;
                    dnVar.f4147b.d(new Runnable(this) { // from class: c.d.b.a.e.a.jo0

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final uo0 f5458b;

                        {
                            this.f5458b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            uo0 uo0Var = this.f5458b;
                            gn0 gn0Var = uo0Var.l;
                            synchronized (gn0Var) {
                                o2<Boolean> o2Var2 = w2.g1;
                                ct2 ct2Var2 = ct2.j;
                                if (((Boolean) ct2Var2.f.a(o2Var2)).booleanValue()) {
                                    if (!((Boolean) ct2Var2.f.a(w2.Z4)).booleanValue() && !gn0Var.f4818d) {
                                        Map<String, String> mapE = gn0Var.e();
                                        ((HashMap) mapE).put("action", "init_finished");
                                        gn0Var.f4816b.add(mapE);
                                        Iterator<Map<String, String>> it = gn0Var.f4816b.iterator();
                                        while (it.hasNext()) {
                                            gn0Var.f.a(it.next());
                                        }
                                        gn0Var.f4818d = true;
                                    }
                                }
                            }
                            uo0Var.o.K0(u90.f7645a);
                            uo0Var.f7756b = true;
                        }
                    }, this.i);
                    this.f7755a = true;
                    ct1<String> ct1VarD = d();
                    this.k.schedule(new Runnable(this) { // from class: c.d.b.a.e.a.lo0

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final uo0 f5898b;

                        {
                            this.f5898b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            uo0 uo0Var = this.f5898b;
                            synchronized (uo0Var) {
                                if (!uo0Var.f7757c) {
                                    uo0Var.n.put("com.google.android.gms.ads.MobileAds", new m9("com.google.android.gms.ads.MobileAds", false, (int) (c.d.b.a.a.v.u.B.j.c() - uo0Var.f7758d), "Timeout."));
                                    uo0Var.f7759e.b(new Exception());
                                }
                            }
                        }
                    }, ((Long) ct2Var.f.a(w2.c1)).longValue(), TimeUnit.SECONDS);
                    ro0 ro0Var = new ro0(this);
                    ct1VarD.d(new vs1(ct1VarD, ro0Var), this.i);
                    return;
                }
            }
        }
        if (this.f7755a) {
            return;
        }
        this.n.put("com.google.android.gms.ads.MobileAds", new m9("com.google.android.gms.ads.MobileAds", true, 0, ""));
        this.f7759e.a(Boolean.FALSE);
        this.f7755a = true;
        this.f7756b = true;
    }

    public final List<m9> b() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.n.keySet()) {
            m9 m9Var = this.n.get(str);
            arrayList.add(new m9(str, m9Var.f6004c, m9Var.f6005d, m9Var.f6006e));
        }
        return arrayList;
    }

    public final synchronized ct1<String> d() {
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        String str = ((c.d.b.a.a.v.b.y0) uVar.g.e()).p().f8183e;
        if (!TextUtils.isEmpty(str)) {
            return hu0.a(str);
        }
        final dn dnVar = new dn();
        c.d.b.a.a.v.b.v0 v0VarE = uVar.g.e();
        ((c.d.b.a.a.v.b.y0) v0VarE).f3144c.add(new Runnable(this, dnVar) { // from class: c.d.b.a.e.a.ko0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final uo0 f5680b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final dn f5681c;

            {
                this.f5680b = this;
                this.f5681c = dnVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                final uo0 uo0Var = this.f5680b;
                final dn dnVar2 = this.f5681c;
                uo0Var.i.execute(new Runnable(uo0Var, dnVar2) { // from class: c.d.b.a.e.a.po0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final dn f6728b;

                    {
                        this.f6728b = dnVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        dn dnVar3 = this.f6728b;
                        String str2 = ((c.d.b.a.a.v.b.y0) c.d.b.a.a.v.u.B.g.e()).p().f8183e;
                        if (TextUtils.isEmpty(str2)) {
                            dnVar3.b(new Exception());
                        } else {
                            dnVar3.a(str2);
                        }
                    }
                });
            }
        });
        return dnVar;
    }

    public final void e(String str, boolean z, String str2, int i) {
        this.n.put(str, new m9(str, z, i, str2));
    }
}
