package c.d.d.g;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<Class<? super T>> f10362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<o> f10363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f<T> f10366e;
    public final Set<Class<?>> f;

    public static class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<Class<? super T>> f10367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Set<o> f10368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f10370d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public f<T> f10371e;
        public Set<Class<?>> f;

        public b(Class cls, Class[] clsArr, a aVar) {
            HashSet hashSet = new HashSet();
            this.f10367a = hashSet;
            this.f10368b = new HashSet();
            this.f10369c = 0;
            this.f10370d = 0;
            this.f = new HashSet();
            Objects.requireNonNull(cls, "Null interface");
            hashSet.add(cls);
            for (Class cls2 : clsArr) {
                Objects.requireNonNull(cls2, "Null interface");
            }
            Collections.addAll(this.f10367a, clsArr);
        }

        public b<T> a(o oVar) {
            if (!(!this.f10367a.contains(oVar.f10386a))) {
                throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
            }
            this.f10368b.add(oVar);
            return this;
        }

        public d<T> b() {
            if (this.f10371e != null) {
                return new d<>(new HashSet(this.f10367a), new HashSet(this.f10368b), this.f10369c, this.f10370d, this.f10371e, this.f, null);
            }
            throw new IllegalStateException("Missing required property: factory.");
        }

        public b<T> c(f<T> fVar) {
            this.f10371e = fVar;
            return this;
        }
    }

    public d(Set set, Set set2, int i, int i2, f fVar, Set set3, a aVar) {
        this.f10362a = Collections.unmodifiableSet(set);
        this.f10363b = Collections.unmodifiableSet(set2);
        this.f10364c = i;
        this.f10365d = i2;
        this.f10366e = fVar;
        this.f = Collections.unmodifiableSet(set3);
    }

    public static <T> b<T> a(Class<T> cls) {
        return new b<>(cls, new Class[0], null);
    }

    @SafeVarargs
    public static <T> d<T> c(final T t, Class<T> cls, Class<? super T>... clsArr) {
        b bVar = new b(cls, clsArr, null);
        bVar.c(new f(t) { // from class: c.d.d.g.b

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Object f10360a;

            {
                this.f10360a = t;
            }

            @Override // c.d.d.g.f
            public Object a(e eVar) {
                return this.f10360a;
            }
        });
        return bVar.b();
    }

    public boolean b() {
        return this.f10365d == 0;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f10362a.toArray()) + ">{" + this.f10364c + ", type=" + this.f10365d + ", deps=" + Arrays.toString(this.f10363b.toArray()) + "}";
    }
}
