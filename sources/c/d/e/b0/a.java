package c.d.e.b0;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<? super T> f10594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f10595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10596c;

    public a() throws CloneNotSupportedException {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        Type typeA = c.d.e.a0.a.a(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        this.f10595b = typeA;
        this.f10594a = (Class<? super T>) c.d.e.a0.a.e(typeA);
        this.f10596c = typeA.hashCode();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && c.d.e.a0.a.c(this.f10595b, ((a) obj).f10595b);
    }

    public final int hashCode() {
        return this.f10596c;
    }

    public final String toString() {
        return c.d.e.a0.a.i(this.f10595b);
    }

    public a(Type type) throws CloneNotSupportedException {
        Objects.requireNonNull(type);
        Type typeA = c.d.e.a0.a.a(type);
        this.f10595b = typeA;
        this.f10594a = (Class<? super T>) c.d.e.a0.a.e(typeA);
        this.f10596c = typeA.hashCode();
    }
}
