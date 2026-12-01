package c.b.a.p;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import c.b.a.l.u.l;
import c.b.a.l.u.r;
import c.b.a.l.u.w;
import c.b.a.p.h.h;
import c.b.a.r.j;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class g<R> implements b, c.b.a.p.h.g, f {
    public static final boolean D = Log.isLoggable("Request", 2);
    public int A;
    public boolean B;
    public RuntimeException C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.a.r.k.d f2844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d<R> f2846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f2847e;
    public final Context f;
    public final c.b.a.d g;
    public final Object h;
    public final Class<R> i;
    public final c.b.a.p.a<?> j;
    public final int k;
    public final int l;
    public final c.b.a.e m;
    public final h<R> n;
    public final List<d<R>> o;
    public final c.b.a.p.i.c<? super R> p;
    public final Executor q;
    public w<R> r;
    public l.d s;
    public long t;
    public volatile l u;
    public a v;
    public Drawable w;
    public Drawable x;
    public Drawable y;
    public int z;

    public enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public g(Context context, c.b.a.d dVar, Object obj, Object obj2, Class<R> cls, c.b.a.p.a<?> aVar, int i, int i2, c.b.a.e eVar, h<R> hVar, d<R> dVar2, List<d<R>> list, c cVar, l lVar, c.b.a.p.i.c<? super R> cVar2, Executor executor) {
        this.f2843a = D ? String.valueOf(hashCode()) : null;
        this.f2844b = new c.b.a.r.k.d.b();
        this.f2845c = obj;
        this.f = context;
        this.g = dVar;
        this.h = obj2;
        this.i = cls;
        this.j = aVar;
        this.k = i;
        this.l = i2;
        this.m = eVar;
        this.n = hVar;
        this.f2846d = dVar2;
        this.o = list;
        this.f2847e = cVar;
        this.u = lVar;
        this.p = cVar2;
        this.q = executor;
        this.v = a.PENDING;
        if (this.C == null && dVar.h) {
            this.C = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // c.b.a.p.b
    public boolean a() {
        boolean z;
        synchronized (this.f2845c) {
            z = this.v == a.CLEARED;
        }
        return z;
    }

    @Override // c.b.a.p.b
    public void b() {
        synchronized (this.f2845c) {
            if (isRunning()) {
                clear();
            }
        }
    }

    @Override // c.b.a.p.b
    public void c() {
        synchronized (this.f2845c) {
            f();
            this.f2844b.a();
            int i = c.b.a.r.f.f2886b;
            this.t = SystemClock.elapsedRealtimeNanos();
            if (this.h == null) {
                if (j.i(this.k, this.l)) {
                    this.z = this.k;
                    this.A = this.l;
                }
                n(new r("Received null model"), h() == null ? 5 : 3);
                return;
            }
            a aVar = this.v;
            a aVar2 = a.RUNNING;
            if (aVar == aVar2) {
                throw new IllegalArgumentException("Cannot restart a running request");
            }
            if (aVar == a.COMPLETE) {
                o(this.r, c.b.a.l.a.MEMORY_CACHE);
                return;
            }
            a aVar3 = a.WAITING_FOR_SIZE;
            this.v = aVar3;
            if (j.i(this.k, this.l)) {
                e(this.k, this.l);
            } else {
                this.n.h(this);
            }
            a aVar4 = this.v;
            if (aVar4 == aVar2 || aVar4 == aVar3) {
                c cVar = this.f2847e;
                if (cVar == null || cVar.c(this)) {
                    this.n.e(i());
                }
            }
            if (D) {
                m("finished run method in " + c.b.a.r.f.a(this.t));
            }
        }
    }

    @Override // c.b.a.p.b
    public void clear() {
        synchronized (this.f2845c) {
            f();
            this.f2844b.a();
            a aVar = this.v;
            a aVar2 = a.CLEARED;
            if (aVar == aVar2) {
                return;
            }
            g();
            w<R> wVar = this.r;
            if (wVar != null) {
                this.r = null;
            } else {
                wVar = null;
            }
            c cVar = this.f2847e;
            if (cVar == null || cVar.g(this)) {
                this.n.g(i());
            }
            this.v = aVar2;
            if (wVar != null) {
                this.u.f(wVar);
            }
        }
    }

    @Override // c.b.a.p.b
    public boolean d() {
        boolean z;
        synchronized (this.f2845c) {
            z = this.v == a.COMPLETE;
        }
        return z;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0103 */
    @Override // c.b.a.p.h.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(int i, int i2) throws Throwable {
        Object obj;
        int iRound = i;
        this.f2844b.a();
        Object obj2 = this.f2845c;
        synchronized (obj2) {
            try {
                boolean z = D;
                if (z) {
                    m("Got onSizeReady in " + c.b.a.r.f.a(this.t));
                }
                if (this.v == a.WAITING_FOR_SIZE) {
                    a aVar = a.RUNNING;
                    this.v = aVar;
                    float f = this.j.f2840c;
                    if (iRound != Integer.MIN_VALUE) {
                        iRound = Math.round(iRound * f);
                    }
                    this.z = iRound;
                    this.A = i2 == Integer.MIN_VALUE ? i2 : Math.round(f * i2);
                    if (z) {
                        m("finished setup for calling load in " + c.b.a.r.f.a(this.t));
                    }
                    l lVar = this.u;
                    c.b.a.d dVar = this.g;
                    Object obj3 = this.h;
                    c.b.a.p.a<?> aVar2 = this.j;
                    try {
                        obj = obj2;
                        try {
                            try {
                                this.s = lVar.b(dVar, obj3, aVar2.m, this.z, this.A, aVar2.t, this.i, this.m, aVar2.f2841d, aVar2.s, aVar2.n, aVar2.z, aVar2.r, aVar2.j, aVar2.x, aVar2.A, aVar2.y, this, this.q);
                                if (this.v != aVar) {
                                    this.s = null;
                                }
                                if (z) {
                                    m("finished onSizeReady in " + c.b.a.r.f.a(this.t));
                                }
                            } catch (Throwable th) {
                                th = th;
                                while (true) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = obj2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                obj = obj2;
            }
        }
    }

    public final void f() {
        if (this.B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    public final void g() {
        f();
        this.f2844b.a();
        this.n.a(this);
        l.d dVar = this.s;
        if (dVar != null) {
            synchronized (l.this) {
                dVar.f2530a.g(dVar.f2531b);
            }
            this.s = null;
        }
    }

    public final Drawable h() {
        int i;
        if (this.y == null) {
            c.b.a.p.a<?> aVar = this.j;
            Drawable drawable = aVar.p;
            this.y = drawable;
            if (drawable == null && (i = aVar.q) > 0) {
                this.y = l(i);
            }
        }
        return this.y;
    }

    public final Drawable i() {
        int i;
        if (this.x == null) {
            c.b.a.p.a<?> aVar = this.j;
            Drawable drawable = aVar.h;
            this.x = drawable;
            if (drawable == null && (i = aVar.i) > 0) {
                this.x = l(i);
            }
        }
        return this.x;
    }

    @Override // c.b.a.p.b
    public boolean isRunning() {
        boolean z;
        synchronized (this.f2845c) {
            a aVar = this.v;
            z = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
        }
        return z;
    }

    public boolean j(b bVar) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        c.b.a.p.a<?> aVar;
        c.b.a.e eVar;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        c.b.a.p.a<?> aVar2;
        c.b.a.e eVar2;
        int size2;
        boolean zA;
        if (!(bVar instanceof g)) {
            return false;
        }
        synchronized (this.f2845c) {
            i = this.k;
            i2 = this.l;
            obj = this.h;
            cls = this.i;
            aVar = this.j;
            eVar = this.m;
            List<d<R>> list = this.o;
            size = list != null ? list.size() : 0;
        }
        g gVar = (g) bVar;
        synchronized (gVar.f2845c) {
            i3 = gVar.k;
            i4 = gVar.l;
            obj2 = gVar.h;
            cls2 = gVar.i;
            aVar2 = gVar.j;
            eVar2 = gVar.m;
            List<d<R>> list2 = gVar.o;
            size2 = list2 != null ? list2.size() : 0;
        }
        if (i == i3 && i2 == i4) {
            char[] cArr = j.f2894a;
            if (obj == null) {
                zA = obj2 == null;
            } else {
                zA = obj instanceof c.b.a.l.v.l ? ((c.b.a.l.v.l) obj).a(obj2) : obj.equals(obj2);
            }
            if (zA && cls.equals(cls2) && aVar.equals(aVar2) && eVar == eVar2 && size == size2) {
                return true;
            }
        }
        return false;
    }

    public final boolean k() {
        c cVar = this.f2847e;
        return cVar == null || !cVar.e().b();
    }

    public final Drawable l(int i) {
        Resources.Theme theme = this.j.v;
        if (theme == null) {
            theme = this.f.getTheme();
        }
        c.b.a.d dVar = this.g;
        return c.b.a.l.w.e.a.a(dVar, dVar, i, theme);
    }

    public final void m(String str) {
        Log.v("Request", str + " this: " + this.f2843a);
    }

    public final void n(r rVar, int i) {
        boolean zB;
        this.f2844b.a();
        synchronized (this.f2845c) {
            Objects.requireNonNull(rVar);
            int i2 = this.g.i;
            if (i2 <= i) {
                Log.w("Glide", "Load failed for " + this.h + " with size [" + this.z + "x" + this.A + "]", rVar);
                if (i2 <= 4) {
                    rVar.e("Glide");
                }
            }
            this.s = null;
            this.v = a.FAILED;
            boolean z = true;
            this.B = true;
            try {
                List<d<R>> list = this.o;
                if (list != null) {
                    Iterator<d<R>> it = list.iterator();
                    zB = false;
                    while (it.hasNext()) {
                        zB |= it.next().b(rVar, this.h, this.n, k());
                    }
                } else {
                    zB = false;
                }
                d<R> dVar = this.f2846d;
                if (dVar == null || !dVar.b(rVar, this.h, this.n, k())) {
                    z = false;
                }
                if (!(zB | z)) {
                    q();
                }
                this.B = false;
                c cVar = this.f2847e;
                if (cVar != null) {
                    cVar.a(this);
                }
            } catch (Throwable th) {
                this.B = false;
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void o(w<?> wVar, c.b.a.l.a aVar) {
        this.f2844b.a();
        w<?> wVar2 = null;
        try {
            synchronized (this.f2845c) {
                try {
                    this.s = null;
                    if (wVar == null) {
                        n(new r("Expected to receive a Resource<R> with an object of " + this.i + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = wVar.get();
                    try {
                        if (obj != null && this.i.isAssignableFrom(obj.getClass())) {
                            c cVar = this.f2847e;
                            if (cVar == null || cVar.d(this)) {
                                p(wVar, obj, aVar);
                                return;
                            }
                            this.r = null;
                            this.v = a.COMPLETE;
                            this.u.f(wVar);
                            return;
                        }
                        this.r = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.i);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(wVar);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        n(new r(sb.toString()), 5);
                        this.u.f(wVar);
                    } catch (Throwable th) {
                        wVar2 = wVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (wVar2 != null) {
                this.u.f(wVar2);
            }
            throw th3;
        }
    }

    public final void p(w<R> wVar, R r, c.b.a.l.a aVar) {
        boolean zA;
        boolean zK = k();
        this.v = a.COMPLETE;
        this.r = wVar;
        if (this.g.i <= 3) {
            StringBuilder sbJ = c.a.a.a.a.j("Finished loading ");
            sbJ.append(r.getClass().getSimpleName());
            sbJ.append(" from ");
            sbJ.append(aVar);
            sbJ.append(" for ");
            sbJ.append(this.h);
            sbJ.append(" with size [");
            sbJ.append(this.z);
            sbJ.append("x");
            sbJ.append(this.A);
            sbJ.append("] in ");
            sbJ.append(c.b.a.r.f.a(this.t));
            sbJ.append(" ms");
            Log.d("Glide", sbJ.toString());
        }
        boolean z = true;
        this.B = true;
        try {
            List<d<R>> list = this.o;
            if (list != null) {
                Iterator<d<R>> it = list.iterator();
                zA = false;
                while (it.hasNext()) {
                    zA |= it.next().a(r, this.h, this.n, aVar, zK);
                }
            } else {
                zA = false;
            }
            d<R> dVar = this.f2846d;
            if (dVar == null || !dVar.a(r, this.h, this.n, aVar, zK)) {
                z = false;
            }
            if (!(z | zA)) {
                Objects.requireNonNull(this.p);
                this.n.b(r, c.b.a.p.i.a.f2863a);
            }
            this.B = false;
            c cVar = this.f2847e;
            if (cVar != null) {
                cVar.f(this);
            }
        } catch (Throwable th) {
            this.B = false;
            throw th;
        }
    }

    public final void q() {
        int i;
        c cVar = this.f2847e;
        if (cVar == null || cVar.c(this)) {
            Drawable drawableH = this.h == null ? h() : null;
            if (drawableH == null) {
                if (this.w == null) {
                    c.b.a.p.a<?> aVar = this.j;
                    Drawable drawable = aVar.f;
                    this.w = drawable;
                    if (drawable == null && (i = aVar.g) > 0) {
                        this.w = l(i);
                    }
                }
                drawableH = this.w;
            }
            if (drawableH == null) {
                drawableH = i();
            }
            this.n.c(drawableH);
        }
    }
}
