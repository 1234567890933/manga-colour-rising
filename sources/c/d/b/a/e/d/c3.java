package c.d.b.a.e.d;

import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class c3<T> implements z2<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile z2<T> f8912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f8913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NullableDecl
    public T f8914d;

    public c3(z2<T> z2Var) {
        Objects.requireNonNull(z2Var);
        this.f8912b = z2Var;
    }

    public final String toString() {
        Object string = this.f8912b;
        if (string == null) {
            String strValueOf = String.valueOf(this.f8914d);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
            sb.append("<supplier that returned ");
            sb.append(strValueOf);
            sb.append(">");
            string = sb.toString();
        }
        String strValueOf2 = String.valueOf(string);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // c.d.b.a.e.d.z2
    public final T zza() {
        if (!this.f8913c) {
            synchronized (this) {
                if (!this.f8913c) {
                    T tZza = this.f8912b.zza();
                    this.f8914d = tZza;
                    this.f8913c = true;
                    this.f8912b = null;
                    return tZza;
                }
            }
        }
        return this.f8914d;
    }
}
