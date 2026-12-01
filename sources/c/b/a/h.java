package c.b.a;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import c.b.a.l.u.k;
import c.b.a.m.j;
import c.b.a.m.m;
import c.b.a.m.n;
import c.b.a.m.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<c.b.a.g<android.graphics.drawable.Drawable>>] */
/* JADX INFO: loaded from: classes.dex */
public class h implements ComponentCallbacks2, c.b.a.m.i {
    public static final c.b.a.p.e m;
    public static final c.b.a.p.e n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.a.b f2274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.b.a.m.h f2276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f2277e;
    public final m f;
    public final p g;
    public final Runnable h;
    public final Handler i;
    public final c.b.a.m.c j;
    public final CopyOnWriteArrayList<c.b.a.p.d<Object>> k;
    public c.b.a.p.e l;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            hVar.f2276d.a(hVar);
        }
    }

    public class b implements c.b.a.m.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n f2279a;

        public b(n nVar) {
            this.f2279a = nVar;
        }
    }

    static {
        c.b.a.p.e eVarC = new c.b.a.p.e().c(Bitmap.class);
        eVarC.u = true;
        m = eVarC;
        c.b.a.p.e eVarC2 = new c.b.a.p.e().c(c.b.a.l.w.g.c.class);
        eVarC2.u = true;
        n = eVarC2;
        c.b.a.p.e.p(k.f2511b).h(e.LOW).l(true);
    }

    public h(c.b.a.b bVar, c.b.a.m.h hVar, m mVar, Context context) {
        c.b.a.p.e eVar;
        n nVar = new n();
        c.b.a.m.d dVar = bVar.h;
        this.g = new p();
        a aVar = new a();
        this.h = aVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.i = handler;
        this.f2274b = bVar;
        this.f2276d = hVar;
        this.f = mVar;
        this.f2277e = nVar;
        this.f2275c = context;
        Context applicationContext = context.getApplicationContext();
        b bVar2 = new b(nVar);
        Objects.requireNonNull((c.b.a.m.f) dVar);
        boolean z = b.i.c.a.a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        c.b.a.m.c eVar2 = z ? new c.b.a.m.e(applicationContext, bVar2) : new j();
        this.j = eVar2;
        if (c.b.a.r.j.g()) {
            handler.post(aVar);
        } else {
            hVar.a(this);
        }
        hVar.a(eVar2);
        this.k = new CopyOnWriteArrayList<>(bVar.f2251d.f2262e);
        d dVar2 = bVar.f2251d;
        synchronized (dVar2) {
            if (dVar2.j == null) {
                Objects.requireNonNull((c.a) dVar2.f2261d);
                c.b.a.p.e eVar3 = new c.b.a.p.e();
                eVar3.u = true;
                dVar2.j = eVar3;
            }
            eVar = dVar2.j;
        }
        synchronized (this) {
            c.b.a.p.e eVarClone = eVar.clone();
            if (eVarClone.u && !eVarClone.w) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            eVarClone.w = true;
            eVarClone.u = true;
            this.l = eVarClone;
        }
        synchronized (bVar.i) {
            if (bVar.i.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            bVar.i.add(this);
        }
    }

    @Override // c.b.a.m.i
    public synchronized void d() {
        n();
        this.g.d();
    }

    @Override // c.b.a.m.i
    public synchronized void i() {
        o();
        this.g.i();
    }

    public g<Bitmap> k() {
        return new g(this.f2274b, this, Bitmap.class, this.f2275c).a(m);
    }

    public g<c.b.a.l.w.g.c> l() {
        return new g(this.f2274b, this, c.b.a.l.w.g.c.class, this.f2275c).a(n);
    }

    public void m(c.b.a.p.h.h<?> hVar) {
        boolean z;
        if (hVar == null) {
            return;
        }
        boolean zP = p(hVar);
        c.b.a.p.b bVarF = hVar.f();
        if (zP) {
            return;
        }
        c.b.a.b bVar = this.f2274b;
        synchronized (bVar.i) {
            Iterator<h> it = bVar.i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (it.next().p(hVar)) {
                    z = true;
                    break;
                }
            }
        }
        if (z || bVarF == null) {
            return;
        }
        hVar.j(null);
        bVarF.clear();
    }

    public synchronized void n() {
        n nVar = this.f2277e;
        nVar.f2819c = true;
        for (c.b.a.p.b bVar : (ArrayList) c.b.a.r.j.e(nVar.f2817a)) {
            if (bVar.isRunning()) {
                bVar.b();
                nVar.f2818b.add(bVar);
            }
        }
    }

    public synchronized void o() {
        n nVar = this.f2277e;
        nVar.f2819c = false;
        for (c.b.a.p.b bVar : (ArrayList) c.b.a.r.j.e(nVar.f2817a)) {
            if (!bVar.d() && !bVar.isRunning()) {
                bVar.c();
            }
        }
        nVar.f2818b.clear();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // c.b.a.m.i
    public synchronized void onDestroy() {
        this.g.onDestroy();
        Iterator it = c.b.a.r.j.e(this.g.f2821b).iterator();
        while (it.hasNext()) {
            m((c.b.a.p.h.h) it.next());
        }
        this.g.f2821b.clear();
        n nVar = this.f2277e;
        Iterator it2 = ((ArrayList) c.b.a.r.j.e(nVar.f2817a)).iterator();
        while (it2.hasNext()) {
            nVar.a((c.b.a.p.b) it2.next());
        }
        nVar.f2818b.clear();
        this.f2276d.b(this);
        this.f2276d.b(this.j);
        this.i.removeCallbacks(this.h);
        c.b.a.b bVar = this.f2274b;
        synchronized (bVar.i) {
            if (!bVar.i.contains(this)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            bVar.i.remove(this);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
    }

    public synchronized boolean p(c.b.a.p.h.h<?> hVar) {
        c.b.a.p.b bVarF = hVar.f();
        if (bVarF == null) {
            return true;
        }
        if (!this.f2277e.a(bVarF)) {
            return false;
        }
        this.g.f2821b.remove(hVar);
        hVar.j(null);
        return true;
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f2277e + ", treeNode=" + this.f + "}";
    }
}
