package c.d.b.a.e.d;

import java.io.Serializable;
import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class a3<T> implements z2<T>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z2<T> f8884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile transient boolean f8885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NullableDecl
    public transient T f8886d;

    public a3(z2<T> z2Var) {
        Objects.requireNonNull(z2Var);
        this.f8884b = z2Var;
    }

    public final String toString() {
        Object string;
        if (this.f8885c) {
            String strValueOf = String.valueOf(this.f8886d);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
            sb.append("<supplier that returned ");
            sb.append(strValueOf);
            sb.append(">");
            string = sb.toString();
        } else {
            string = this.f8884b;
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
        if (!this.f8885c) {
            synchronized (this) {
                if (!this.f8885c) {
                    T tZza = this.f8884b.zza();
                    this.f8886d = tZza;
                    this.f8885c = true;
                    return tZza;
                }
            }
        }
        return this.f8886d;
    }
}
