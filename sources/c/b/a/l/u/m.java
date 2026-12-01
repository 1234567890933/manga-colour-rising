package c.b.a.l.u;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class m<R> implements i.a<R>, c.b.a.r.k.a.d {
    public static final c z = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f2533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.b.a.r.k.d f2534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q.a f2535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b.i.i.c<m<?>> f2536e;
    public final c f;
    public final n g;
    public final c.b.a.l.u.e0.a h;
    public final c.b.a.l.u.e0.a i;
    public final c.b.a.l.u.e0.a j;
    public final c.b.a.l.u.e0.a k;
    public final AtomicInteger l;
    public c.b.a.l.m m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public w<?> r;
    public c.b.a.l.a s;
    public boolean t;
    public r u;
    public boolean v;
    public q<?> w;
    public i<R> x;
    public volatile boolean y;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c.b.a.p.f f2537b;

        public a(c.b.a.p.f fVar) {
            this.f2537b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.b.a.p.g gVar = (c.b.a.p.g) this.f2537b;
            gVar.f2844b.a();
            synchronized (gVar.f2845c) {
                synchronized (m.this) {
                    if (m.this.f2533b.f2543b.contains(new d(this.f2537b, c.b.a.r.e.f2883b))) {
                        m mVar = m.this;
                        c.b.a.p.f fVar = this.f2537b;
                        Objects.requireNonNull(mVar);
                        try {
                            ((c.b.a.p.g) fVar).n(mVar.u, 5);
                        } catch (Throwable th) {
                            throw new c.b.a.l.u.c(th);
                        }
                    }
                    m.this.c();
                }
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c.b.a.p.f f2539b;

        public b(c.b.a.p.f fVar) {
            this.f2539b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.b.a.p.g gVar = (c.b.a.p.g) this.f2539b;
            gVar.f2844b.a();
            synchronized (gVar.f2845c) {
                synchronized (m.this) {
                    if (m.this.f2533b.f2543b.contains(new d(this.f2539b, c.b.a.r.e.f2883b))) {
                        m.this.w.a();
                        m mVar = m.this;
                        c.b.a.p.f fVar = this.f2539b;
                        Objects.requireNonNull(mVar);
                        try {
                            ((c.b.a.p.g) fVar).o(mVar.w, mVar.s);
                            m.this.g(this.f2539b);
                        } catch (Throwable th) {
                            throw new c.b.a.l.u.c(th);
                        }
                    }
                    m.this.c();
                }
            }
        }
    }

    public static class c {
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c.b.a.p.f f2541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f2542b;

        public d(c.b.a.p.f fVar, Executor executor) {
            this.f2541a = fVar;
            this.f2542b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f2541a.equals(((d) obj).f2541a);
            }
            return false;
        }

        public int hashCode() {
            return this.f2541a.hashCode();
        }
    }

    public static final class e implements Iterable<d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<d> f2543b = new ArrayList(2);

        public boolean isEmpty() {
            return this.f2543b.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<d> iterator() {
            return this.f2543b.iterator();
        }
    }

    public m(c.b.a.l.u.e0.a aVar, c.b.a.l.u.e0.a aVar2, c.b.a.l.u.e0.a aVar3, c.b.a.l.u.e0.a aVar4, n nVar, q.a aVar5, b.i.i.c<m<?>> cVar) {
        c cVar2 = z;
        this.f2533b = new e();
        this.f2534c = new c.b.a.r.k.d.b();
        this.l = new AtomicInteger();
        this.h = aVar;
        this.i = aVar2;
        this.j = aVar3;
        this.k = aVar4;
        this.g = nVar;
        this.f2535d = aVar5;
        this.f2536e = cVar;
        this.f = cVar2;
    }

    public synchronized void a(c.b.a.p.f fVar, Executor executor) {
        Runnable aVar;
        this.f2534c.a();
        this.f2533b.f2543b.add(new d(fVar, executor));
        boolean z2 = true;
        if (this.t) {
            d(1);
            aVar = new b(fVar);
        } else if (this.v) {
            d(1);
            aVar = new a(fVar);
        } else {
            if (this.y) {
                z2 = false;
            }
            b.v.c.d(z2, "Cannot add callbacks to a cancelled EngineJob");
        }
        executor.execute(aVar);
    }

    public void b() {
        if (e()) {
            return;
        }
        this.y = true;
        i<R> iVar = this.x;
        iVar.F = true;
        g gVar = iVar.D;
        if (gVar != null) {
            gVar.cancel();
        }
        n nVar = this.g;
        c.b.a.l.m mVar = this.m;
        l lVar = (l) nVar;
        synchronized (lVar) {
            t tVar = lVar.f2513a;
            Objects.requireNonNull(tVar);
            Map<c.b.a.l.m, m<?>> mapA = tVar.a(this.q);
            if (equals(mapA.get(mVar))) {
                mapA.remove(mVar);
            }
        }
    }

    public void c() {
        q<?> qVar;
        synchronized (this) {
            this.f2534c.a();
            b.v.c.d(e(), "Not yet complete!");
            int iDecrementAndGet = this.l.decrementAndGet();
            b.v.c.d(iDecrementAndGet >= 0, "Can't decrement below 0");
            if (iDecrementAndGet == 0) {
                qVar = this.w;
                f();
            } else {
                qVar = null;
            }
        }
        if (qVar != null) {
            qVar.e();
        }
    }

    public synchronized void d(int i) {
        q<?> qVar;
        b.v.c.d(e(), "Not yet complete!");
        if (this.l.getAndAdd(i) == 0 && (qVar = this.w) != null) {
            qVar.a();
        }
    }

    public final boolean e() {
        return this.v || this.t || this.y;
    }

    public final synchronized void f() {
        boolean zA;
        if (this.m == null) {
            throw new IllegalArgumentException();
        }
        this.f2533b.f2543b.clear();
        this.m = null;
        this.w = null;
        this.r = null;
        this.v = false;
        this.y = false;
        this.t = false;
        i<R> iVar = this.x;
        i.e eVar = iVar.h;
        synchronized (eVar) {
            eVar.f2494a = true;
            zA = eVar.a(false);
        }
        if (zA) {
            iVar.r();
        }
        this.x = null;
        this.u = null;
        this.s = null;
        this.f2536e.a(this);
    }

    public synchronized void g(c.b.a.p.f fVar) {
        this.f2534c.a();
        this.f2533b.f2543b.remove(new d(fVar, c.b.a.r.e.f2883b));
        if (this.f2533b.isEmpty()) {
            b();
            if ((this.t || this.v) && this.l.get() == 0) {
                f();
            }
        }
    }

    public void h(i<?> iVar) {
        c.b.a.l.u.e0.a aVar;
        if (this.o) {
            aVar = this.j;
        } else {
            aVar = this.p ? this.k : this.i;
        }
        aVar.f2470b.execute(iVar);
    }

    @Override // c.b.a.r.k.a.d
    public c.b.a.r.k.d j() {
        return this.f2534c;
    }
}
