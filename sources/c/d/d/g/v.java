package c.d.d.g;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class v extends c.d.d.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<Class<?>> f10398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<Class<?>> f10399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<Class<?>> f10400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<Class<?>> f10401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set<Class<?>> f10402e;
    public final e f;

    public static class a implements c.d.d.h.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c.d.d.h.c f10403a;

        public a(Set<Class<?>> set, c.d.d.h.c cVar) {
            this.f10403a = cVar;
        }
    }

    public v(d<?> dVar, e eVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        for (o oVar : dVar.f10363b) {
            if (oVar.f10388c == 0) {
                if (oVar.a()) {
                    hashSet3.add(oVar.f10386a);
                } else {
                    hashSet.add(oVar.f10386a);
                }
            } else if (oVar.a()) {
                hashSet4.add(oVar.f10386a);
            } else {
                hashSet2.add(oVar.f10386a);
            }
        }
        if (!dVar.f.isEmpty()) {
            hashSet.add(c.d.d.h.c.class);
        }
        this.f10398a = Collections.unmodifiableSet(hashSet);
        this.f10399b = Collections.unmodifiableSet(hashSet2);
        this.f10400c = Collections.unmodifiableSet(hashSet3);
        this.f10401d = Collections.unmodifiableSet(hashSet4);
        this.f10402e = dVar.f;
        this.f = eVar;
    }

    @Override // c.d.d.g.a, c.d.d.g.e
    public <T> T a(Class<T> cls) {
        if (!this.f10398a.contains(cls)) {
            throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t = (T) this.f.a(cls);
        return !cls.equals(c.d.d.h.c.class) ? t : (T) new a(this.f10402e, (c.d.d.h.c) t);
    }

    @Override // c.d.d.g.a, c.d.d.g.e
    public <T> Set<T> b(Class<T> cls) {
        if (this.f10400c.contains(cls)) {
            return this.f.b(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
    }

    @Override // c.d.d.g.e
    public <T> c.d.d.j.a<T> c(Class<T> cls) {
        if (this.f10399b.contains(cls)) {
            return this.f.c(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }

    @Override // c.d.d.g.e
    public <T> c.d.d.j.a<Set<T>> d(Class<T> cls) {
        if (this.f10401d.contains(cls)) {
            return this.f.d(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
    }
}
