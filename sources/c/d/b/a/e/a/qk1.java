package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class qk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6901b;

    public qk1(String str, String str2) {
        this.f6900a = str;
        this.f6901b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qk1)) {
            return false;
        }
        qk1 qk1Var = (qk1) obj;
        return this.f6900a.equals(qk1Var.f6900a) && this.f6901b.equals(qk1Var.f6901b);
    }

    public final int hashCode() {
        String strValueOf = String.valueOf(this.f6900a);
        String strValueOf2 = String.valueOf(this.f6901b);
        return (strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf)).hashCode();
    }
}
