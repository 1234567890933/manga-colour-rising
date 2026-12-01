package c.d.e.a0;

import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Type, c.d.e.j<?>> f10495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.e.a0.a0.b f10496b = c.d.e.a0.a0.b.f10488a;

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> implements t<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c.d.e.j f10497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Type f10498b;

        public a(g gVar, c.d.e.j jVar, Type type) {
            this.f10497a = jVar;
            this.f10498b = type;
        }

        @Override // c.d.e.a0.t
        public T a() {
            return (T) this.f10497a.a(this.f10498b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> implements t<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c.d.e.j f10499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Type f10500b;

        public b(g gVar, c.d.e.j jVar, Type type) {
            this.f10499a = jVar;
            this.f10500b = type;
        }

        @Override // c.d.e.a0.t
        public T a() {
            return (T) this.f10499a.a(this.f10500b);
        }
    }

    public g(Map<Type, c.d.e.j<?>> map) {
        this.f10495a = map;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00e5  */
    public <T> t<T> a(c.d.e.b0.a<T> aVar) throws CloneNotSupportedException {
        h hVar;
        Type type = aVar.f10595b;
        Class<? super T> cls = aVar.f10594a;
        c.d.e.j<?> jVar = this.f10495a.get(type);
        if (jVar != null) {
            return new a(this, jVar, type);
        }
        c.d.e.j<?> jVar2 = this.f10495a.get(cls);
        if (jVar2 != null) {
            return new b(this, jVar2, type);
        }
        t<T> eVar = null;
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f10496b.a(declaredConstructor);
            }
            hVar = new h(this, declaredConstructor);
        } catch (NoSuchMethodException unused) {
            hVar = null;
        }
        if (hVar != null) {
            return hVar;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                eVar = new i<>(this);
            } else if (EnumSet.class.isAssignableFrom(cls)) {
                eVar = new j<>(this, type);
            } else if (Set.class.isAssignableFrom(cls)) {
                eVar = new k<>(this);
            } else {
                eVar = Queue.class.isAssignableFrom(cls) ? new l<>(this) : new m<>(this);
            }
        } else if (Map.class.isAssignableFrom(cls)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                eVar = new n<>(this);
            } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
                eVar = new c.d.e.a0.b<>(this);
            } else if (SortedMap.class.isAssignableFrom(cls)) {
                eVar = new c<>(this);
            } else if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                Objects.requireNonNull(type2);
                Type typeA = c.d.e.a0.a.a(type2);
                Class<?> clsE = c.d.e.a0.a.e(typeA);
                typeA.hashCode();
                if (String.class.isAssignableFrom(clsE)) {
                    eVar = new e<>(this);
                } else {
                    eVar = new d<>(this);
                }
            } else {
                eVar = new e<>(this);
            }
        }
        return eVar != null ? eVar : new f(this, cls, type);
    }

    public String toString() {
        return this.f10495a.toString();
    }
}
