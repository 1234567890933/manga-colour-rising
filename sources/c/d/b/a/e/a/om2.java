package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class om2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6511c;

    public om2(long j, String str, int i) {
        this.f6509a = j;
        this.f6510b = str;
        this.f6511c = i;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof om2)) {
            om2 om2Var = (om2) obj;
            if (om2Var.f6509a == this.f6509a && om2Var.f6511c == this.f6511c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (int) this.f6509a;
    }
}
