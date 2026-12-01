package c.b.a.l.u;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class x implements g, c.b.a.l.t.d.a<Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g.a f2567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h<?> f2568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2570e = -1;
    public c.b.a.l.m f;
    public List<c.b.a.l.v.n<File, ?>> g;
    public int h;
    public volatile c.b.a.l.v.n.a<?> i;
    public File j;
    public y k;

    public x(h<?> hVar, g.a aVar) {
        this.f2568c = hVar;
        this.f2567b = aVar;
    }

    @Override // c.b.a.l.u.g
    public boolean a() {
        List<Class<?>> orDefault;
        List<Class<?>> listD;
        List<c.b.a.l.m> listA = this.f2568c.a();
        if (listA.isEmpty()) {
            return false;
        }
        h<?> hVar = this.f2568c;
        c.b.a.f fVar = hVar.f2482c.f2259b;
        Class<?> cls = hVar.f2483d.getClass();
        Class<?> cls2 = hVar.g;
        Class<?> cls3 = hVar.k;
        c.b.a.o.d dVar = fVar.h;
        c.b.a.r.i andSet = dVar.f2829a.getAndSet(null);
        if (andSet == null) {
            andSet = new c.b.a.r.i(cls, cls2, cls3);
        } else {
            andSet.f2891a = cls;
            andSet.f2892b = cls2;
            andSet.f2893c = cls3;
        }
        synchronized (dVar.f2830b) {
            orDefault = dVar.f2830b.getOrDefault(andSet, null);
        }
        dVar.f2829a.set(andSet);
        List list = orDefault;
        if (orDefault == null) {
            ArrayList arrayList = new ArrayList();
            c.b.a.l.v.p pVar = fVar.f2267a;
            synchronized (pVar) {
                listD = pVar.f2619a.d(cls);
            }
            Iterator it = ((ArrayList) listD).iterator();
            while (it.hasNext()) {
                for (Class cls4 : (ArrayList) fVar.f2269c.b((Class) it.next(), cls2)) {
                    if (!((ArrayList) fVar.f.a(cls4, cls3)).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            c.b.a.o.d dVar2 = fVar.h;
            List<Class<?>> listUnmodifiableList = Collections.unmodifiableList(arrayList);
            synchronized (dVar2.f2830b) {
                dVar2.f2830b.put(new c.b.a.r.i(cls, cls2, cls3), listUnmodifiableList);
            }
            list = arrayList;
        }
        if (list.isEmpty()) {
            if (File.class.equals(this.f2568c.k)) {
                return false;
            }
            StringBuilder sbJ = c.a.a.a.a.j("Failed to find any load path from ");
            sbJ.append(this.f2568c.f2483d.getClass());
            sbJ.append(" to ");
            sbJ.append(this.f2568c.k);
            throw new IllegalStateException(sbJ.toString());
        }
        while (true) {
            List<c.b.a.l.v.n<File, ?>> list2 = this.g;
            if (list2 != null) {
                if (this.h < list2.size()) {
                    this.i = null;
                    boolean z = false;
                    while (!z) {
                        if (!(this.h < this.g.size())) {
                            break;
                        }
                        List<c.b.a.l.v.n<File, ?>> list3 = this.g;
                        int i = this.h;
                        this.h = i + 1;
                        c.b.a.l.v.n<File, ?> nVar = list3.get(i);
                        File file = this.j;
                        h<?> hVar2 = this.f2568c;
                        this.i = nVar.a(file, hVar2.f2484e, hVar2.f, hVar2.i);
                        if (this.i != null && this.f2568c.g(this.i.f2618c.a())) {
                            this.i.f2618c.f(this.f2568c.o, this);
                            z = true;
                        }
                    }
                    return z;
                }
            }
            int i2 = this.f2570e + 1;
            this.f2570e = i2;
            if (i2 >= list.size()) {
                int i3 = this.f2569d + 1;
                this.f2569d = i3;
                if (i3 >= listA.size()) {
                    return false;
                }
                this.f2570e = 0;
            }
            c.b.a.l.m mVar = listA.get(this.f2569d);
            Class cls5 = (Class) list.get(this.f2570e);
            c.b.a.l.s<Z> sVarF = this.f2568c.f(cls5);
            h<?> hVar3 = this.f2568c;
            this.k = new y(hVar3.f2482c.f2258a, mVar, hVar3.n, hVar3.f2484e, hVar3.f, sVarF, cls5, hVar3.i);
            File fileB = hVar3.b().b(this.k);
            this.j = fileB;
            if (fileB != null) {
                this.f = mVar;
                this.g = this.f2568c.f2482c.f2259b.f(fileB);
                this.h = 0;
            }
        }
    }

    @Override // c.b.a.l.t.d.a
    public void c(Exception exc) {
        this.f2567b.f(this.k, exc, this.i.f2618c, c.b.a.l.a.RESOURCE_DISK_CACHE);
    }

    @Override // c.b.a.l.u.g
    public void cancel() {
        c.b.a.l.v.n.a<?> aVar = this.i;
        if (aVar != null) {
            aVar.f2618c.cancel();
        }
    }

    @Override // c.b.a.l.t.d.a
    public void d(Object obj) {
        this.f2567b.g(this.f, obj, this.i.f2618c, c.b.a.l.a.RESOURCE_DISK_CACHE, this.k);
    }
}
