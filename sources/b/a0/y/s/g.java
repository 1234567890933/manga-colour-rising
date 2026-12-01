package b.a0.y.s;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f574b;

    public g(String str, int i) {
        this.f573a = str;
        this.f574b = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f574b != gVar.f574b) {
            return false;
        }
        return this.f573a.equals(gVar.f573a);
    }

    public int hashCode() {
        return (this.f573a.hashCode() * 31) + this.f574b;
    }
}
