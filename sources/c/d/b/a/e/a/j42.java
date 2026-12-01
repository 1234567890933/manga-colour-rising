package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class j42 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5323b;

    public j42(Object obj, int i) {
        this.f5322a = obj;
        this.f5323b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j42)) {
            return false;
        }
        j42 j42Var = (j42) obj;
        return this.f5322a == j42Var.f5322a && this.f5323b == j42Var.f5323b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f5322a) * 65535) + this.f5323b;
    }
}
