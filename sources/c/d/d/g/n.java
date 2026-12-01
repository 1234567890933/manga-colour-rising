package c.d.d.g;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f10384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10385b;

    public n(Class cls, boolean z, l lVar) {
        this.f10384a = cls;
        this.f10385b = z;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return nVar.f10384a.equals(this.f10384a) && nVar.f10385b == this.f10385b;
    }

    public int hashCode() {
        return ((this.f10384a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f10385b).hashCode();
    }
}
