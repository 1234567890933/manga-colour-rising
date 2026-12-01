package b.a0.y.q;

import android.content.Context;
import b.a0.m;
import b.a0.y.q.e.e;
import b.a0.y.q.e.f;
import b.a0.y.q.e.g;
import b.a0.y.q.e.h;
import b.a0.y.s.p;

/* JADX INFO: loaded from: classes.dex */
public class d implements b.a0.y.q.e.c.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f528d = m.e("WorkConstraintsTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.a0.y.q.e.c<?>[] f530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f531c;

    public d(Context context, b.a0.y.t.t.a aVar, c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.f529a = cVar;
        this.f530b = new b.a0.y.q.e.c[]{new b.a0.y.q.e.a(applicationContext, aVar), new b.a0.y.q.e.b(applicationContext, aVar), new h(applicationContext, aVar), new b.a0.y.q.e.d(applicationContext, aVar), new g(applicationContext, aVar), new f(applicationContext, aVar), new e(applicationContext, aVar)};
        this.f531c = new Object();
    }

    public boolean a(String str) {
        synchronized (this.f531c) {
            for (b.a0.y.q.e.c<?> cVar : this.f530b) {
                Object obj = cVar.f533b;
                if (obj != null && cVar.c(obj) && cVar.f532a.contains(str)) {
                    m.c().a(f528d, String.format("Work %s constrained by %s", str, cVar.getClass().getSimpleName()), new Throwable[0]);
                    return false;
                }
            }
            return true;
        }
    }

    public void b(Iterable<p> iterable) {
        synchronized (this.f531c) {
            for (b.a0.y.q.e.c<?> cVar : this.f530b) {
                if (cVar.f535d != null) {
                    cVar.f535d = null;
                    cVar.e(null, cVar.f533b);
                }
            }
            for (b.a0.y.q.e.c<?> cVar2 : this.f530b) {
                cVar2.d(iterable);
            }
            for (b.a0.y.q.e.c<?> cVar3 : this.f530b) {
                if (cVar3.f535d != this) {
                    cVar3.f535d = this;
                    cVar3.e(this, cVar3.f533b);
                }
            }
        }
    }

    public void c() {
        synchronized (this.f531c) {
            for (b.a0.y.q.e.c<?> cVar : this.f530b) {
                if (!cVar.f532a.isEmpty()) {
                    cVar.f532a.clear();
                    cVar.f534c.b(cVar);
                }
            }
        }
    }
}
