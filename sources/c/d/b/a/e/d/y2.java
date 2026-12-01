package c.d.b.a.e.d;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class y2<T> extends x2<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f9247b;

    public y2(T t) {
        this.f9247b = t;
    }

    @Override // c.d.b.a.e.d.x2
    public final boolean b() {
        return true;
    }

    @Override // c.d.b.a.e.d.x2
    public final T c() {
        return this.f9247b;
    }

    public final boolean equals(@NullableDecl Object obj) {
        if (obj instanceof y2) {
            return this.f9247b.equals(((y2) obj).f9247b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9247b.hashCode() + 1502476572;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f9247b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 13);
        sb.append("Optional.of(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }
}
