package c.d.b.a.e.d;

import android.content.Context;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class v1 extends t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z2<x2<h2>> f9208b;

    public v1(Context context, @Nullable z2<x2<h2>> z2Var) {
        this.f9207a = context;
        this.f9208b = z2Var;
    }

    @Override // c.d.b.a.e.d.t2
    public final Context a() {
        return this.f9207a;
    }

    @Override // c.d.b.a.e.d.t2
    @Nullable
    public final z2<x2<h2>> b() {
        return this.f9208b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t2) {
            t2 t2Var = (t2) obj;
            if (this.f9207a.equals(t2Var.a())) {
                z2<x2<h2>> z2Var = this.f9208b;
                z2<x2<h2>> z2VarB = t2Var.b();
                if (z2Var != null ? z2Var.equals(z2VarB) : z2VarB == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f9207a.hashCode() ^ 1000003) * 1000003;
        z2<x2<h2>> z2Var = this.f9208b;
        return iHashCode ^ (z2Var == null ? 0 : z2Var.hashCode());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f9207a);
        String strValueOf2 = String.valueOf(this.f9208b);
        StringBuilder sb = new StringBuilder(strValueOf2.length() + strValueOf.length() + 46);
        sb.append("FlagsContext{context=");
        sb.append(strValueOf);
        sb.append(", hermeticFileOverrides=");
        sb.append(strValueOf2);
        sb.append("}");
        return sb.toString();
    }
}
