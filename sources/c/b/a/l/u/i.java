package c.b.a.l.u;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class i<R> implements c.b.a.l.u.g.a, Runnable, Comparable<i<?>>, c.b.a.r.k.a.d {
    public Object A;
    public c.b.a.l.a B;
    public c.b.a.l.t.d<?> C;
    public volatile c.b.a.l.u.g D;
    public volatile boolean E;
    public volatile boolean F;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f2488e;
    public final b.i.i.c<i<?>> f;
    public c.b.a.d i;
    public c.b.a.l.m j;
    public c.b.a.e k;
    public o l;
    public int m;
    public int n;
    public k o;
    public c.b.a.l.o p;
    public a<R> q;
    public int r;
    public g s;
    public f t;
    public long u;
    public boolean v;
    public Object w;
    public Thread x;
    public c.b.a.l.m y;
    public c.b.a.l.m z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h<R> f2485b = new h<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<Throwable> f2486c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.b.a.r.k.d f2487d = new c.b.a.r.k.d.b();
    public final c<?> g = new c<>();
    public final e h = new e();

    public interface a<R> {
    }

    public final class b<Z> implements j.a<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c.b.a.l.a f2489a;

        public b(c.b.a.l.a aVar) {
            this.f2489a = aVar;
        }
    }

    public static class c<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c.b.a.l.m f2491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c.b.a.l.r<Z> f2492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public v<Z> f2493c;
    }

    public interface d {
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2496c;

        public final boolean a(boolean z) {
            return (this.f2496c || z || this.f2495b) && this.f2494a;
        }
    }

    public enum f {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    public enum g {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public i(d dVar, b.i.i.c<i<?>> cVar) {
        this.f2488e = dVar;
        this.f = cVar;
    }

    @Override // java.lang.Comparable
    public int compareTo(i<?> iVar) {
        i<?> iVar2 = iVar;
        int iOrdinal = this.k.ordinal() - iVar2.k.ordinal();
        return iOrdinal == 0 ? this.r - iVar2.r : iOrdinal;
    }

    @Override // c.b.a.l.u.g.a
    public void d() {
        this.t = f.SWITCH_TO_SOURCE_SERVICE;
        ((m) this.q).h(this);
    }

    @Override // c.b.a.l.u.g.a
    public void f(c.b.a.l.m mVar, Exception exc, c.b.a.l.t.d<?> dVar, c.b.a.l.a aVar) {
        dVar.b();
        r rVar = new r("Fetching data failed", exc);
        Class<?> clsA = dVar.a();
        rVar.f2553c = mVar;
        rVar.f2554d = aVar;
        rVar.f2555e = clsA;
        this.f2486c.add(rVar);
        if (Thread.currentThread() == this.x) {
            s();
        } else {
            this.t = f.SWITCH_TO_SOURCE_SERVICE;
            ((m) this.q).h(this);
        }
    }

    @Override // c.b.a.l.u.g.a
    public void g(c.b.a.l.m mVar, Object obj, c.b.a.l.t.d<?> dVar, c.b.a.l.a aVar, c.b.a.l.m mVar2) {
        this.y = mVar;
        this.A = obj;
        this.C = dVar;
        this.B = aVar;
        this.z = mVar2;
        if (Thread.currentThread() == this.x) {
            m();
        } else {
            this.t = f.DECODE_DATA;
            ((m) this.q).h(this);
        }
    }

    @Override // c.b.a.r.k.a.d
    public c.b.a.r.k.d j() {
        return this.f2487d;
    }

    public final <Data> w<R> k(c.b.a.l.t.d<?> dVar, Data data, c.b.a.l.a aVar) {
        if (data == null) {
            dVar.b();
            return null;
        }
        try {
            int i = c.b.a.r.f.f2886b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            w<R> wVarL = l(data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                p("Decoded result " + wVarL, jElapsedRealtimeNanos, null);
            }
            return wVarL;
        } finally {
            dVar.b();
        }
    }

    public final <Data> w<R> l(Data data, c.b.a.l.a aVar) {
        c.b.a.l.t.e<Data> eVarB;
        u<Data, ?, R> uVarD = this.f2485b.d(data.getClass());
        c.b.a.l.o oVar = this.p;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z = aVar == c.b.a.l.a.RESOURCE_DISK_CACHE || this.f2485b.r;
            c.b.a.l.n<Boolean> nVar = c.b.a.l.w.c.m.i;
            Boolean bool = (Boolean) oVar.c(nVar);
            if (bool == null || (bool.booleanValue() && !z)) {
                oVar = new c.b.a.l.o();
                oVar.d(this.p);
                oVar.f2346b.put(nVar, Boolean.valueOf(z));
            }
        }
        c.b.a.l.o oVar2 = oVar;
        c.b.a.l.t.f fVar = this.i.f2259b.f2271e;
        synchronized (fVar) {
            c.b.a.l.t.e.a<?> aVar2 = fVar.f2358a.get(data.getClass());
            if (aVar2 == null) {
                for (c.b.a.l.t.e.a<?> aVar3 : fVar.f2358a.values()) {
                    if (aVar3.a().isAssignableFrom(data.getClass())) {
                        aVar2 = aVar3;
                        break;
                    }
                }
            }
            if (aVar2 == null) {
                aVar2 = c.b.a.l.t.f.f2357b;
            }
            eVarB = aVar2.b(data);
        }
        try {
            return uVarD.a(eVarB, oVar2, this.m, this.n, new b(aVar));
        } finally {
            eVarB.b();
        }
    }

    public final void m() {
        v vVarK;
        boolean zA;
        if (Log.isLoggable("DecodeJob", 2)) {
            long j = this.u;
            StringBuilder sbJ = c.a.a.a.a.j("data: ");
            sbJ.append(this.A);
            sbJ.append(", cache key: ");
            sbJ.append(this.y);
            sbJ.append(", fetcher: ");
            sbJ.append(this.C);
            p("Retrieved data", j, sbJ.toString());
        }
        v vVarA = null;
        try {
            vVarK = k(this.C, this.A, this.B);
        } catch (r e2) {
            c.b.a.l.m mVar = this.z;
            c.b.a.l.a aVar = this.B;
            e2.f2553c = mVar;
            e2.f2554d = aVar;
            e2.f2555e = null;
            this.f2486c.add(e2);
            vVarK = null;
        }
        if (vVarK == null) {
            s();
            return;
        }
        c.b.a.l.a aVar2 = this.B;
        if (vVarK instanceof s) {
            ((s) vVarK).a();
        }
        if (this.g.f2493c != null) {
            vVarA = v.a(vVarK);
            vVarK = vVarA;
        }
        u();
        m<?> mVar2 = (m) this.q;
        synchronized (mVar2) {
            mVar2.r = vVarK;
            mVar2.s = aVar2;
        }
        synchronized (mVar2) {
            mVar2.f2534c.a();
            if (mVar2.y) {
                mVar2.r.d();
                mVar2.f();
            } else {
                if (mVar2.f2533b.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (mVar2.t) {
                    throw new IllegalStateException("Already have resource");
                }
                m.c cVar = mVar2.f;
                w<?> wVar = mVar2.r;
                boolean z = mVar2.n;
                c.b.a.l.m mVar3 = mVar2.m;
                q.a aVar3 = mVar2.f2535d;
                Objects.requireNonNull(cVar);
                mVar2.w = new q<>(wVar, z, true, mVar3, aVar3);
                mVar2.t = true;
                m.e eVar = mVar2.f2533b;
                Objects.requireNonNull(eVar);
                ArrayList<m.d> arrayList = new ArrayList(eVar.f2543b);
                mVar2.d(arrayList.size() + 1);
                ((l) mVar2.g).e(mVar2, mVar2.m, mVar2.w);
                for (m.d dVar : arrayList) {
                    dVar.f2542b.execute(new m.b(dVar.f2541a));
                }
                mVar2.c();
            }
        }
        this.s = g.ENCODE;
        try {
            c<?> cVar2 = this.g;
            if (cVar2.f2493c != null) {
                try {
                    ((l.c) this.f2488e).a().a(cVar2.f2491a, new c.b.a.l.u.f(cVar2.f2492b, cVar2.f2493c, this.p));
                    cVar2.f2493c.e();
                } catch (Throwable th) {
                    cVar2.f2493c.e();
                    throw th;
                }
            }
            if (vVarA != null) {
                vVarA.e();
            }
            e eVar2 = this.h;
            synchronized (eVar2) {
                eVar2.f2495b = true;
                zA = eVar2.a(false);
            }
            if (zA) {
                r();
            }
        } catch (Throwable th2) {
            if (vVarA != null) {
                vVarA.e();
            }
            throw th2;
        }
    }

    public final c.b.a.l.u.g n() {
        int iOrdinal = this.s.ordinal();
        if (iOrdinal == 1) {
            return new x(this.f2485b, this);
        }
        if (iOrdinal == 2) {
            return new c.b.a.l.u.d(this.f2485b, this);
        }
        if (iOrdinal == 3) {
            return new b0(this.f2485b, this);
        }
        if (iOrdinal == 5) {
            return null;
        }
        StringBuilder sbJ = c.a.a.a.a.j("Unrecognized stage: ");
        sbJ.append(this.s);
        throw new IllegalStateException(sbJ.toString());
    }

    public final g o(g gVar) {
        g gVar2 = g.RESOURCE_CACHE;
        g gVar3 = g.DATA_CACHE;
        g gVar4 = g.FINISHED;
        int iOrdinal = gVar.ordinal();
        if (iOrdinal == 0) {
            return this.o.b() ? gVar2 : o(gVar2);
        }
        if (iOrdinal == 1) {
            return this.o.a() ? gVar3 : o(gVar3);
        }
        if (iOrdinal == 2) {
            return this.v ? gVar4 : g.SOURCE;
        }
        if (iOrdinal == 3 || iOrdinal == 5) {
            return gVar4;
        }
        throw new IllegalArgumentException("Unrecognized stage: " + gVar);
    }

    public final void p(String str, long j, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(c.b.a.r.f.a(j));
        sb.append(", load key: ");
        sb.append(this.l);
        sb.append(str2 != null ? c.a.a.a.a.d(", ", str2) : "");
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    public final void q() {
        boolean zA;
        u();
        r rVar = new r("Failed to load resource", new ArrayList(this.f2486c));
        m<?> mVar = (m) this.q;
        synchronized (mVar) {
            mVar.u = rVar;
        }
        synchronized (mVar) {
            mVar.f2534c.a();
            if (mVar.y) {
                mVar.f();
            } else {
                if (mVar.f2533b.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (mVar.v) {
                    throw new IllegalStateException("Already failed once");
                }
                mVar.v = true;
                c.b.a.l.m mVar2 = mVar.m;
                m.e eVar = mVar.f2533b;
                Objects.requireNonNull(eVar);
                ArrayList<m.d> arrayList = new ArrayList(eVar.f2543b);
                mVar.d(arrayList.size() + 1);
                ((l) mVar.g).e(mVar, mVar2, null);
                for (m.d dVar : arrayList) {
                    dVar.f2542b.execute(new m.a(dVar.f2541a));
                }
                mVar.c();
            }
        }
        e eVar2 = this.h;
        synchronized (eVar2) {
            eVar2.f2496c = true;
            zA = eVar2.a(false);
        }
        if (zA) {
            r();
        }
    }

    public final void r() {
        e eVar = this.h;
        synchronized (eVar) {
            eVar.f2495b = false;
            eVar.f2494a = false;
            eVar.f2496c = false;
        }
        c<?> cVar = this.g;
        cVar.f2491a = null;
        cVar.f2492b = null;
        cVar.f2493c = null;
        h<R> hVar = this.f2485b;
        hVar.f2482c = null;
        hVar.f2483d = null;
        hVar.n = null;
        hVar.g = null;
        hVar.k = null;
        hVar.i = null;
        hVar.o = null;
        hVar.j = null;
        hVar.p = null;
        hVar.f2480a.clear();
        hVar.l = false;
        hVar.f2481b.clear();
        hVar.m = false;
        this.E = false;
        this.i = null;
        this.j = null;
        this.p = null;
        this.k = null;
        this.l = null;
        this.q = null;
        this.s = null;
        this.D = null;
        this.x = null;
        this.y = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.u = 0L;
        this.F = false;
        this.w = null;
        this.f2486c.clear();
        this.f.a(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        c.b.a.l.t.d<?> dVar = this.C;
        try {
            try {
                try {
                    if (this.F) {
                        q();
                        if (dVar != null) {
                            dVar.b();
                            return;
                        }
                        return;
                    }
                    t();
                    if (dVar != null) {
                        dVar.b();
                    }
                } catch (c.b.a.l.u.c e2) {
                    throw e2;
                }
            } catch (Throwable th) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.F + ", stage: " + this.s, th);
                }
                if (this.s != g.ENCODE) {
                    this.f2486c.add(th);
                    q();
                }
                if (!this.F) {
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (dVar != null) {
                dVar.b();
            }
            throw th2;
        }
    }

    public final void s() {
        this.x = Thread.currentThread();
        int i = c.b.a.r.f.f2886b;
        this.u = SystemClock.elapsedRealtimeNanos();
        boolean zA = false;
        while (!this.F && this.D != null && !(zA = this.D.a())) {
            this.s = o(this.s);
            this.D = n();
            if (this.s == g.SOURCE) {
                this.t = f.SWITCH_TO_SOURCE_SERVICE;
                ((m) this.q).h(this);
                return;
            }
        }
        if ((this.s == g.FINISHED || this.F) && !zA) {
            q();
        }
    }

    public final void t() {
        int iOrdinal = this.t.ordinal();
        if (iOrdinal == 0) {
            this.s = o(g.INITIALIZE);
            this.D = n();
        } else if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                m();
                return;
            } else {
                StringBuilder sbJ = c.a.a.a.a.j("Unrecognized run reason: ");
                sbJ.append(this.t);
                throw new IllegalStateException(sbJ.toString());
            }
        }
        s();
    }

    public final void u() {
        Throwable th;
        this.f2487d.a();
        if (!this.E) {
            this.E = true;
            return;
        }
        if (this.f2486c.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.f2486c;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }
}
