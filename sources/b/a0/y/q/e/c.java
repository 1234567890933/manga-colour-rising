package b.a0.y.q.e;

import b.a0.m;
import b.a0.y.s.p;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements b.a0.y.q.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f532a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b.a0.y.q.f.d<T> f534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f535d;

    public interface a {
    }

    public c(b.a0.y.q.f.d<T> dVar) {
        this.f534c = dVar;
    }

    @Override // b.a0.y.q.a
    public void a(T t) {
        this.f533b = t;
        e(this.f535d, t);
    }

    public abstract boolean b(p pVar);

    public abstract boolean c(T t);

    public void d(Iterable<p> iterable) {
        this.f532a.clear();
        for (p pVar : iterable) {
            if (b(pVar)) {
                this.f532a.add(pVar.f588a);
            }
        }
        if (this.f532a.isEmpty()) {
            this.f534c.b(this);
        } else {
            b.a0.y.q.f.d<T> dVar = this.f534c;
            synchronized (dVar.f541c) {
                if (dVar.f542d.add(this)) {
                    if (dVar.f542d.size() == 1) {
                        dVar.f543e = dVar.a();
                        m.c().a(b.a0.y.q.f.d.f, String.format("%s: initial state = %s", dVar.getClass().getSimpleName(), dVar.f543e), new Throwable[0]);
                        dVar.d();
                    }
                    a(dVar.f543e);
                }
            }
        }
        e(this.f535d, this.f533b);
    }

    public final void e(a aVar, T t) {
        if (this.f532a.isEmpty() || aVar == null) {
            return;
        }
        if (t == null || c(t)) {
            List<String> list = this.f532a;
            b.a0.y.q.d dVar = (b.a0.y.q.d) aVar;
            synchronized (dVar.f531c) {
                b.a0.y.q.c cVar = dVar.f529a;
                if (cVar != null) {
                    cVar.d(list);
                }
            }
            return;
        }
        List<String> list2 = this.f532a;
        b.a0.y.q.d dVar2 = (b.a0.y.q.d) aVar;
        synchronized (dVar2.f531c) {
            ArrayList arrayList = new ArrayList();
            for (String str : list2) {
                if (dVar2.a(str)) {
                    m.c().a(b.a0.y.q.d.f528d, String.format("Constraints met for %s", str), new Throwable[0]);
                    arrayList.add(str);
                }
            }
            b.a0.y.q.c cVar2 = dVar2.f529a;
            if (cVar2 != null) {
                cVar2.e(arrayList);
            }
        }
    }
}
