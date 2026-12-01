package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class r92<T> implements q92, m92 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r92<Object> f7041b = new r92<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f7042a;

    public r92(T t) {
        this.f7042a = t;
    }

    public static <T> q92<T> b(T t) {
        Objects.requireNonNull(t, "instance cannot be null");
        return new r92(t);
    }

    public static <T> q92<T> c(T t) {
        return t == null ? f7041b : new r92(t);
    }

    @Override // c.d.b.a.e.a.w92
    public final T a() {
        return this.f7042a;
    }
}
