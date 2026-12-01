package b.a0.y.p.a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import b.a0.m;
import b.a0.t;
import b.a0.y.e;
import b.a0.y.l;
import b.a0.y.q.d;
import b.a0.y.s.p;
import b.a0.y.t.i;
import b.a0.y.t.k;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class c implements e, b.a0.y.q.c, b.a0.y.b {
    public static final String j = m.e("GreedyScheduler");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f493d;
    public b f;
    public boolean g;
    public Boolean i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set<p> f494e = new HashSet();
    public final Object h = new Object();

    public c(Context context, b.a0.c cVar, b.a0.y.t.t.a aVar, l lVar) {
        this.f491b = context;
        this.f492c = lVar;
        this.f493d = new d(context, aVar, this);
        this.f = new b(this, cVar.f393e);
    }

    @Override // b.a0.y.b
    public void a(String str, boolean z) {
        synchronized (this.h) {
            for (p pVar : this.f494e) {
                if (pVar.f588a.equals(str)) {
                    m.c().a(j, String.format("Stopping tracking for %s", str), new Throwable[0]);
                    this.f494e.remove(pVar);
                    this.f493d.b(this.f494e);
                    break;
                }
            }
        }
    }

    @Override // b.a0.y.e
    public void b(String str) {
        Runnable runnableRemove;
        if (this.i == null) {
            this.i = Boolean.valueOf(i.a(this.f491b, this.f492c.f466b));
        }
        if (!this.i.booleanValue()) {
            m.c().d(j, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        if (!this.g) {
            this.f492c.f.b(this);
            this.g = true;
        }
        m.c().a(j, String.format("Cancelling work ID %s", str), new Throwable[0]);
        b bVar = this.f;
        if (bVar != null && (runnableRemove = bVar.f490c.remove(str)) != null) {
            bVar.f489b.f439a.removeCallbacks(runnableRemove);
        }
        this.f492c.f(str);
    }

    @Override // b.a0.y.e
    public void c(p... pVarArr) {
        if (this.i == null) {
            this.i = Boolean.valueOf(i.a(this.f491b, this.f492c.f466b));
        }
        if (!this.i.booleanValue()) {
            m.c().d(j, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        if (!this.g) {
            this.f492c.f.b(this);
            this.g = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (p pVar : pVarArr) {
            long jA = pVar.a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (pVar.f589b == t.ENQUEUED) {
                if (jCurrentTimeMillis < jA) {
                    b bVar = this.f;
                    if (bVar != null) {
                        Runnable runnableRemove = bVar.f490c.remove(pVar.f588a);
                        if (runnableRemove != null) {
                            bVar.f489b.f439a.removeCallbacks(runnableRemove);
                        }
                        a aVar = new a(bVar, pVar);
                        bVar.f490c.put(pVar.f588a, aVar);
                        bVar.f489b.f439a.postDelayed(aVar, pVar.a() - System.currentTimeMillis());
                    }
                } else if (pVar.b()) {
                    int i = Build.VERSION.SDK_INT;
                    b.a0.d dVar = pVar.j;
                    if (dVar.f396c) {
                        m.c().a(j, String.format("Ignoring WorkSpec %s, Requires device idle.", pVar), new Throwable[0]);
                    } else if (i < 24 || !dVar.a()) {
                        hashSet.add(pVar);
                        hashSet2.add(pVar.f588a);
                    } else {
                        m.c().a(j, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", pVar), new Throwable[0]);
                    }
                } else {
                    m.c().a(j, String.format("Starting work for %s", pVar.f588a), new Throwable[0]);
                    l lVar = this.f492c;
                    ((b.a0.y.t.t.b) lVar.f468d).f690a.execute(new k(lVar, pVar.f588a, null));
                }
            }
        }
        synchronized (this.h) {
            if (!hashSet.isEmpty()) {
                m.c().a(j, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                this.f494e.addAll(hashSet);
                this.f493d.b(this.f494e);
            }
        }
    }

    @Override // b.a0.y.q.c
    public void d(List<String> list) {
        for (String str : list) {
            m.c().a(j, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f492c.f(str);
        }
    }

    @Override // b.a0.y.q.c
    public void e(List<String> list) {
        for (String str : list) {
            m.c().a(j, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            l lVar = this.f492c;
            ((b.a0.y.t.t.b) lVar.f468d).f690a.execute(new k(lVar, str, null));
        }
    }

    @Override // b.a0.y.e
    public boolean f() {
        return false;
    }
}
