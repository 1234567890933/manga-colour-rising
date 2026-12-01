package c.d.b.a.e.d;

import c.d.b.a.e.a.wh1;
import java.io.Serializable;
import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class b3<T> implements z2<T>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NullableDecl
    public final T f8902b;

    public b3(@NullableDecl T t) {
        this.f8902b = t;
    }

    public final boolean equals(@NullableDecl Object obj) {
        if (obj instanceof b3) {
            return wh1.l0(this.f8902b, ((b3) obj).f8902b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8902b});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f8902b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 22);
        sb.append("Suppliers.ofInstance(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }

    @Override // c.d.b.a.e.d.z2
    public final T zza() {
        return this.f8902b;
    }
}
