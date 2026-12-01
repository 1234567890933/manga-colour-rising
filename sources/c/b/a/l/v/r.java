package c.b.a.l.v;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f2629e = new c();
    public static final n<Object, Object> f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<b<?, ?>> f2630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f2631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<b<?, ?>> f2632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b.i.i.c<List<Throwable>> f2633d;

    public static class a implements n<Object, Object> {
        @Override // c.b.a.l.v.n
        public n.a<Object> a(Object obj, int i, int i2, c.b.a.l.o oVar) {
            return null;
        }

        @Override // c.b.a.l.v.n
        public boolean b(Object obj) {
            return false;
        }
    }

    public static class b<Model, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<Model> f2634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<Data> f2635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final o<? extends Model, ? extends Data> f2636c;

        public b(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
            this.f2634a = cls;
            this.f2635b = cls2;
            this.f2636c = oVar;
        }
    }

    public static class c {
    }

    public r(b.i.i.c<List<Throwable>> cVar) {
        c cVar2 = f2629e;
        this.f2630a = new ArrayList();
        this.f2632c = new HashSet();
        this.f2633d = cVar;
        this.f2631b = cVar2;
    }

    public final <Model, Data> n<Model, Data> a(b<?, ?> bVar) {
        n<Model, Data> nVar = (n<Model, Data>) bVar.f2636c.b(this);
        Objects.requireNonNull(nVar, "Argument must not be null");
        return nVar;
    }

    public synchronized <Model, Data> n<Model, Data> b(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (b<?, ?> bVar : this.f2630a) {
                if (this.f2632c.contains(bVar)) {
                    z = true;
                } else if (bVar.f2634a.isAssignableFrom(cls) && bVar.f2635b.isAssignableFrom(cls2)) {
                    this.f2632c.add(bVar);
                    arrayList.add(a(bVar));
                    this.f2632c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                c cVar = this.f2631b;
                b.i.i.c<List<Throwable>> cVar2 = this.f2633d;
                Objects.requireNonNull(cVar);
                return new q(arrayList, cVar2);
            }
            if (arrayList.size() == 1) {
                return (n) arrayList.get(0);
            }
            if (z) {
                return (n<Model, Data>) f;
            }
            throw new c.b.a.f.c((Class<?>) cls, (Class<?>) cls2);
        } catch (Throwable th) {
            this.f2632c.clear();
            throw th;
        }
    }

    public synchronized <Model> List<n<Model, ?>> c(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f2630a) {
                if (!this.f2632c.contains(bVar) && bVar.f2634a.isAssignableFrom(cls)) {
                    this.f2632c.add(bVar);
                    n<? extends Object, ? extends Object> nVarB = bVar.f2636c.b(this);
                    Objects.requireNonNull(nVarB, "Argument must not be null");
                    arrayList.add(nVarB);
                    this.f2632c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f2632c.clear();
            throw th;
        }
        return arrayList;
    }

    public synchronized List<Class<?>> d(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f2630a) {
            if (!arrayList.contains(bVar.f2635b) && bVar.f2634a.isAssignableFrom(cls)) {
                arrayList.add(bVar.f2635b);
            }
        }
        return arrayList;
    }
}
