package c.b.a.l.u;

import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class l implements n, c.b.a.l.u.d0.i.a, q.a {
    public static final boolean i = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f2513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f2514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.b.a.l.u.d0.i f2515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f2516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f2517e;
    public final c f;
    public final a g;
    public final c.b.a.l.u.a h;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i.d f2518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b.i.i.c<i<?>> f2519b = c.b.a.r.k.a.a(150, new C0062a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2520c;

        /* JADX INFO: renamed from: c.b.a.l.u.l$a$a, reason: collision with other inner class name */
        public class C0062a implements c.b.a.r.k.a.b<i<?>> {
            public C0062a() {
            }

            @Override // c.b.a.r.k.a.b
            public i<?> a() {
                a aVar = a.this;
                return new i<>(aVar.f2518a, aVar.f2519b);
            }
        }

        public a(i.d dVar) {
            this.f2518a = dVar;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c.b.a.l.u.e0.a f2522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c.b.a.l.u.e0.a f2523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c.b.a.l.u.e0.a f2524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c.b.a.l.u.e0.a f2525d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final n f2526e;
        public final q.a f;
        public final b.i.i.c<m<?>> g = c.b.a.r.k.a.a(150, new a());

        public class a implements c.b.a.r.k.a.b<m<?>> {
            public a() {
            }

            @Override // c.b.a.r.k.a.b
            public m<?> a() {
                b bVar = b.this;
                return new m<>(bVar.f2522a, bVar.f2523b, bVar.f2524c, bVar.f2525d, bVar.f2526e, bVar.f, bVar.g);
            }
        }

        public b(c.b.a.l.u.e0.a aVar, c.b.a.l.u.e0.a aVar2, c.b.a.l.u.e0.a aVar3, c.b.a.l.u.e0.a aVar4, n nVar, q.a aVar5) {
            this.f2522a = aVar;
            this.f2523b = aVar2;
            this.f2524c = aVar3;
            this.f2525d = aVar4;
            this.f2526e = nVar;
            this.f = aVar5;
        }
    }

    public static class c implements i.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c.b.a.l.u.d0.a.InterfaceC0058a f2528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile c.b.a.l.u.d0.a f2529b;

        public c(c.b.a.l.u.d0.a.InterfaceC0058a interfaceC0058a) {
            this.f2528a = interfaceC0058a;
        }

        public c.b.a.l.u.d0.a a() {
            if (this.f2529b == null) {
                synchronized (this) {
                    if (this.f2529b == null) {
                        c.b.a.l.u.d0.d dVar = (c.b.a.l.u.d0.d) this.f2528a;
                        c.b.a.l.u.d0.f fVar = (c.b.a.l.u.d0.f) dVar.f2443b;
                        File cacheDir = fVar.f2449a.getCacheDir();
                        c.b.a.l.u.d0.e eVar = null;
                        if (cacheDir == null) {
                            cacheDir = null;
                        } else if (fVar.f2450b != null) {
                            cacheDir = new File(cacheDir, fVar.f2450b);
                        }
                        if (cacheDir != null && (cacheDir.mkdirs() || (cacheDir.exists() && cacheDir.isDirectory()))) {
                            eVar = new c.b.a.l.u.d0.e(cacheDir, dVar.f2442a);
                        }
                        this.f2529b = eVar;
                    }
                    if (this.f2529b == null) {
                        this.f2529b = new c.b.a.l.u.d0.b();
                    }
                }
            }
            return this.f2529b;
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m<?> f2530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c.b.a.p.f f2531b;

        public d(c.b.a.p.f fVar, m<?> mVar) {
            this.f2531b = fVar;
            this.f2530a = mVar;
        }
    }

    public l(c.b.a.l.u.d0.i iVar, c.b.a.l.u.d0.a.InterfaceC0058a interfaceC0058a, c.b.a.l.u.e0.a aVar, c.b.a.l.u.e0.a aVar2, c.b.a.l.u.e0.a aVar3, c.b.a.l.u.e0.a aVar4, boolean z) {
        this.f2515c = iVar;
        c cVar = new c(interfaceC0058a);
        this.f = cVar;
        c.b.a.l.u.a aVar5 = new c.b.a.l.u.a(z);
        this.h = aVar5;
        synchronized (this) {
            synchronized (aVar5) {
                aVar5.f2392e = this;
            }
        }
        this.f2514b = new p();
        this.f2513a = new t();
        this.f2516d = new b(aVar, aVar2, aVar3, aVar4, this, this);
        this.g = new a(cVar);
        this.f2517e = new z();
        ((c.b.a.l.u.d0.h) iVar).f2451d = this;
    }

    public static void d(String str, long j, c.b.a.l.m mVar) {
        Log.v("Engine", str + " in " + c.b.a.r.f.a(j) + "ms, key: " + mVar);
    }

    @Override // c.b.a.l.u.q.a
    public void a(c.b.a.l.m mVar, q<?> qVar) {
        c.b.a.l.u.a aVar = this.h;
        synchronized (aVar) {
            c.b.a.l.u.a.b bVarRemove = aVar.f2390c.remove(mVar);
            if (bVarRemove != null) {
                bVarRemove.f2396c = null;
                bVarRemove.clear();
            }
        }
        if (qVar.f2548b) {
            ((c.b.a.l.u.d0.h) this.f2515c).d(mVar, qVar);
        } else {
            this.f2517e.a(qVar, false);
        }
    }

    public <R> d b(c.b.a.d dVar, Object obj, c.b.a.l.m mVar, int i2, int i3, Class<?> cls, Class<R> cls2, c.b.a.e eVar, k kVar, Map<Class<?>, c.b.a.l.s<?>> map, boolean z, boolean z2, c.b.a.l.o oVar, boolean z3, boolean z4, boolean z5, boolean z6, c.b.a.p.f fVar, Executor executor) {
        long jElapsedRealtimeNanos;
        if (i) {
            int i4 = c.b.a.r.f.f2886b;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        long j = jElapsedRealtimeNanos;
        Objects.requireNonNull(this.f2514b);
        o oVar2 = new o(obj, mVar, i2, i3, map, cls, cls2, oVar);
        synchronized (this) {
            q<?> qVarC = c(oVar2, z3, j);
            if (qVarC == null) {
                return g(dVar, obj, mVar, i2, i3, cls, cls2, eVar, kVar, map, z, z2, oVar, z3, z4, z5, z6, fVar, executor, oVar2, j);
            }
            ((c.b.a.p.g) fVar).o(qVarC, c.b.a.l.a.MEMORY_CACHE);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final q<?> c(o oVar, boolean z, long j) {
        q<?> qVar;
        Object objRemove;
        q<?> qVar2;
        if (!z) {
            return null;
        }
        c.b.a.l.u.a aVar = this.h;
        synchronized (aVar) {
            c.b.a.l.u.a.b bVar = aVar.f2390c.get(oVar);
            if (bVar == null) {
                qVar = null;
            } else {
                qVar = bVar.get();
                if (qVar == null) {
                    aVar.b(bVar);
                }
            }
        }
        if (qVar != null) {
            qVar.a();
        }
        if (qVar != null) {
            if (i) {
                d("Loaded resource from active resources", j, oVar);
            }
            return qVar;
        }
        c.b.a.l.u.d0.h hVar = (c.b.a.l.u.d0.h) this.f2515c;
        synchronized (hVar) {
            objRemove = hVar.f2887a.remove(oVar);
            if (objRemove != null) {
                hVar.f2889c -= (long) hVar.b(objRemove);
            }
        }
        w wVar = (w) objRemove;
        if (wVar == null) {
            qVar2 = null;
        } else {
            qVar2 = wVar instanceof q ? (q) wVar : new q<>(wVar, true, true, oVar, this);
        }
        if (qVar2 != null) {
            qVar2.a();
            this.h.a(oVar, qVar2);
        }
        if (qVar2 == null) {
            return null;
        }
        if (i) {
            d("Loaded resource from cache", j, oVar);
        }
        return qVar2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021 A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000c, B:9:0x0021), top: B:15:0x0003 }] */
    public synchronized void e(m<?> mVar, c.b.a.l.m mVar2, q<?> qVar) {
        Map<c.b.a.l.m, m<?>> mapA;
        if (qVar != null) {
            if (qVar.f2548b) {
                this.h.a(mVar2, qVar);
            }
            t tVar = this.f2513a;
            Objects.requireNonNull(tVar);
            mapA = tVar.a(mVar.q);
            if (mVar.equals(mapA.get(mVar2))) {
                mapA.remove(mVar2);
            }
        } else {
            t tVar2 = this.f2513a;
            Objects.requireNonNull(tVar2);
            mapA = tVar2.a(mVar.q);
            if (mVar.equals(mapA.get(mVar2))) {
                mapA.remove(mVar2);
            }
        }
        throw th;
    }

    public void f(w<?> wVar) {
        if (!(wVar instanceof q)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((q) wVar).e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> d g(c.b.a.d dVar, Object obj, c.b.a.l.m mVar, int i2, int i3, Class<?> cls, Class<R> cls2, c.b.a.e eVar, k kVar, Map<Class<?>, c.b.a.l.s<?>> map, boolean z, boolean z2, c.b.a.l.o oVar, boolean z3, boolean z4, boolean z5, boolean z6, c.b.a.p.f fVar, Executor executor, o oVar2, long j) {
        c.b.a.l.u.e0.a aVar;
        t tVar = this.f2513a;
        m<?> mVar2 = (z6 ? tVar.f2559b : tVar.f2558a).get(oVar2);
        if (mVar2 != null) {
            mVar2.a(fVar, executor);
            if (i) {
                d("Added to existing load", j, oVar2);
            }
            return new d(fVar, mVar2);
        }
        m<?> mVarB = this.f2516d.g.b();
        Objects.requireNonNull(mVarB, "Argument must not be null");
        synchronized (mVarB) {
            mVarB.m = oVar2;
            mVarB.n = z3;
            mVarB.o = z4;
            mVarB.p = z5;
            mVarB.q = z6;
        }
        a aVar2 = this.g;
        i<R> iVar = (i) aVar2.f2519b.b();
        Objects.requireNonNull(iVar, "Argument must not be null");
        int i4 = aVar2.f2520c;
        aVar2.f2520c = i4 + 1;
        h<R> hVar = iVar.f2485b;
        i.d dVar2 = iVar.f2488e;
        hVar.f2482c = dVar;
        hVar.f2483d = obj;
        hVar.n = mVar;
        hVar.f2484e = i2;
        hVar.f = i3;
        hVar.p = kVar;
        hVar.g = cls;
        hVar.h = dVar2;
        hVar.k = cls2;
        hVar.o = eVar;
        hVar.i = oVar;
        hVar.j = map;
        hVar.q = z;
        hVar.r = z2;
        iVar.i = dVar;
        iVar.j = mVar;
        iVar.k = eVar;
        iVar.l = oVar2;
        iVar.m = i2;
        iVar.n = i3;
        iVar.o = kVar;
        iVar.v = z6;
        iVar.p = oVar;
        iVar.q = mVarB;
        iVar.r = i4;
        iVar.t = i.f.INITIALIZE;
        iVar.w = obj;
        t tVar2 = this.f2513a;
        Objects.requireNonNull(tVar2);
        tVar2.a(mVarB.q).put(oVar2, mVarB);
        mVarB.a(fVar, executor);
        synchronized (mVarB) {
            mVarB.x = iVar;
            i.g gVarO = iVar.o(i.g.INITIALIZE);
            if (gVarO == i.g.RESOURCE_CACHE || gVarO == i.g.DATA_CACHE) {
                aVar = mVarB.h;
            } else if (mVarB.o) {
                aVar = mVarB.j;
            } else {
                aVar = mVarB.p ? mVarB.k : mVarB.i;
            }
            aVar.f2470b.execute(iVar);
        }
        if (i) {
            d("Started new load", j, oVar2);
        }
        return new d(fVar, mVarB);
    }
}
