package c.d.b.a.e.d;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class w2<T> extends x2<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w2<Object> f9220b = new w2<>();

    @Override // c.d.b.a.e.d.x2
    public final boolean b() {
        return false;
    }

    @Override // c.d.b.a.e.d.x2
    public final T c() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    public final boolean equals(@NullableDecl Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
