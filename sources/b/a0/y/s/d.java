package b.a0.y.s;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f570b;

    public d(String str, long j) {
        this.f569a = str;
        this.f570b = Long.valueOf(j);
    }

    public d(String str, boolean z) {
        long j = z ? 1L : 0L;
        this.f569a = str;
        this.f570b = Long.valueOf(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!this.f569a.equals(dVar.f569a)) {
            return false;
        }
        Long l = this.f570b;
        Long l2 = dVar.f570b;
        if (l != null) {
            return l.equals(l2);
        }
        return l2 == null;
    }

    public int hashCode() {
        int iHashCode = this.f569a.hashCode() * 31;
        Long l = this.f570b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }
}
