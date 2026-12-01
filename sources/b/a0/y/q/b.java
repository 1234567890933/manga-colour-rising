package b.a0.y.q;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f527d;

    public b(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f524a = z;
        this.f525b = z2;
        this.f526c = z3;
        this.f527d = z4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f524a == bVar.f524a && this.f525b == bVar.f525b && this.f526c == bVar.f526c && this.f527d == bVar.f527d;
    }

    public int hashCode() {
        int i = this.f524a ? 1 : 0;
        if (this.f525b) {
            i += 16;
        }
        if (this.f526c) {
            i += 256;
        }
        return this.f527d ? i + 4096 : i;
    }

    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f524a), Boolean.valueOf(this.f525b), Boolean.valueOf(this.f526c), Boolean.valueOf(this.f527d));
    }
}
