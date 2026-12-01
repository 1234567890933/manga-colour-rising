package b.p;

import android.annotation.SuppressLint;
import androidx.lifecycle.CompositeGeneratedAdaptersObserver;
import androidx.lifecycle.FullLifecycleObserverAdapter;
import androidx.lifecycle.ReflectiveGenericLifecycleObserver;
import androidx.lifecycle.SingleGeneratedAdapterObserver;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<g> f1880c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b.c.a.b.a<f, a> f1878a = new b.c.a.b.a<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1881d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1882e = false;
    public boolean f = false;
    public ArrayList<d.b> g = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d.b f1879b = d.b.INITIALIZED;
    public final boolean h = true;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d.b f1883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e f1884b;

        public a(f fVar, d.b bVar) {
            e reflectiveGenericLifecycleObserver;
            Map<Class<?>, Integer> map = k.f1886a;
            boolean z = fVar instanceof e;
            boolean z2 = fVar instanceof b;
            if (z && z2) {
                reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((b) fVar, (e) fVar);
            } else if (z2) {
                reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((b) fVar, null);
            } else if (z) {
                reflectiveGenericLifecycleObserver = (e) fVar;
            } else {
                Class<?> cls = fVar.getClass();
                if (k.c(cls) == 2) {
                    List<Constructor<? extends c>> list = k.f1887b.get(cls);
                    if (list.size() == 1) {
                        reflectiveGenericLifecycleObserver = new SingleGeneratedAdapterObserver(k.a(list.get(0), fVar));
                    } else {
                        c[] cVarArr = new c[list.size()];
                        for (int i = 0; i < list.size(); i++) {
                            cVarArr[i] = k.a(list.get(i), fVar);
                        }
                        reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(cVarArr);
                    }
                } else {
                    reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(fVar);
                }
            }
            this.f1884b = reflectiveGenericLifecycleObserver;
            this.f1883a = bVar;
        }

        public void a(g gVar, d.a aVar) {
            d.b bVarD = aVar.d();
            this.f1883a = h.e(this.f1883a, bVarD);
            this.f1884b.d(gVar, aVar);
            this.f1883a = bVarD;
        }
    }

    public h(g gVar) {
        this.f1880c = new WeakReference<>(gVar);
    }

    public static d.b e(d.b bVar, d.b bVar2) {
        return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
    }

    @Override // b.p.d
    public void a(f fVar) {
        g gVar;
        c("addObserver");
        d.b bVar = this.f1879b;
        d.b bVar2 = d.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = d.b.INITIALIZED;
        }
        a aVar = new a(fVar, bVar2);
        if (this.f1878a.k(fVar, aVar) == null && (gVar = this.f1880c.get()) != null) {
            boolean z = this.f1881d != 0 || this.f1882e;
            d.b bVarB = b(fVar);
            this.f1881d++;
            while (aVar.f1883a.compareTo(bVarB) < 0 && this.f1878a.f.containsKey(fVar)) {
                this.g.add(aVar.f1883a);
                d.a aVarF = d.a.f(aVar.f1883a);
                if (aVarF == null) {
                    StringBuilder sbJ = c.a.a.a.a.j("no event up from ");
                    sbJ.append(aVar.f1883a);
                    throw new IllegalStateException(sbJ.toString());
                }
                aVar.a(gVar, aVarF);
                g();
                bVarB = b(fVar);
            }
            if (!z) {
                h();
            }
            this.f1881d--;
        }
    }

    public final d.b b(f fVar) {
        b.c.a.b.a<f, a> aVar = this.f1878a;
        d.b bVar = null;
        b.c.a.b.b.c<f, a> cVar = aVar.f.containsKey(fVar) ? aVar.f.get(fVar).f1125e : null;
        d.b bVar2 = cVar != null ? cVar.f1123c.f1883a : null;
        if (!this.g.isEmpty()) {
            ArrayList<d.b> arrayList = this.g;
            bVar = arrayList.get(arrayList.size() - 1);
        }
        return e(e(this.f1879b, bVar2), bVar);
    }

    @SuppressLint({"RestrictedApi"})
    public final void c(String str) {
        if (this.h && !b.c.a.a.a.d().b()) {
            throw new IllegalStateException(c.a.a.a.a.e("Method ", str, " must be called on the main thread"));
        }
    }

    public void d(d.a aVar) {
        c("handleLifecycleEvent");
        f(aVar.d());
    }

    public final void f(d.b bVar) {
        if (this.f1879b == bVar) {
            return;
        }
        this.f1879b = bVar;
        if (this.f1882e || this.f1881d != 0) {
            this.f = true;
            return;
        }
        this.f1882e = true;
        h();
        this.f1882e = false;
    }

    public final void g() {
        ArrayList<d.b> arrayList = this.g;
        arrayList.remove(arrayList.size() - 1);
    }

    public final void h() {
        d.a aVar;
        g gVar = this.f1880c.get();
        if (gVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            b.c.a.b.a<f, a> aVar2 = this.f1878a;
            boolean z = true;
            if (aVar2.f1121e != 0) {
                d.b bVar = aVar2.f1118b.f1123c.f1883a;
                d.b bVar2 = aVar2.f1119c.f1123c.f1883a;
                if (bVar != bVar2 || this.f1879b != bVar2) {
                    z = false;
                }
            }
            this.f = false;
            if (z) {
                return;
            }
            if (this.f1879b.compareTo(aVar2.f1118b.f1123c.f1883a) < 0) {
                b.c.a.b.a<f, a> aVar3 = this.f1878a;
                b.c.a.b.b.C0018b c0018b = new b.c.a.b.b.C0018b(aVar3.f1119c, aVar3.f1118b);
                aVar3.f1120d.put(c0018b, Boolean.FALSE);
                while (c0018b.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) c0018b.next();
                    a aVar4 = (a) entry.getValue();
                    while (aVar4.f1883a.compareTo(this.f1879b) > 0 && !this.f && this.f1878a.contains((f) entry.getKey())) {
                        int iOrdinal = aVar4.f1883a.ordinal();
                        if (iOrdinal == 2) {
                            aVar = d.a.ON_DESTROY;
                        } else if (iOrdinal != 3) {
                            aVar = iOrdinal != 4 ? null : d.a.ON_PAUSE;
                        } else {
                            aVar = d.a.ON_STOP;
                        }
                        if (aVar == null) {
                            StringBuilder sbJ = c.a.a.a.a.j("no event down from ");
                            sbJ.append(aVar4.f1883a);
                            throw new IllegalStateException(sbJ.toString());
                        }
                        this.g.add(aVar.d());
                        aVar4.a(gVar, aVar);
                        g();
                    }
                }
            }
            b.c.a.b.b.c<f, a> cVar = this.f1878a.f1119c;
            if (!this.f && cVar != null && this.f1879b.compareTo(cVar.f1123c.f1883a) > 0) {
                b.c.a.b.b<f, a>.d dVarG = this.f1878a.g();
                while (dVarG.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) dVarG.next();
                    a aVar5 = (a) entry2.getValue();
                    while (aVar5.f1883a.compareTo(this.f1879b) < 0 && !this.f && this.f1878a.contains((f) entry2.getKey())) {
                        this.g.add(aVar5.f1883a);
                        d.a aVarF = d.a.f(aVar5.f1883a);
                        if (aVarF == null) {
                            StringBuilder sbJ2 = c.a.a.a.a.j("no event up from ");
                            sbJ2.append(aVar5.f1883a);
                            throw new IllegalStateException(sbJ2.toString());
                        }
                        aVar5.a(gVar, aVarF);
                        g();
                    }
                }
            }
        }
    }
}
