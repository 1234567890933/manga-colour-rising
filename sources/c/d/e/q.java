package c.d.e;

/* JADX INFO: loaded from: classes.dex */
public final class q extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.e.a0.s<String, n> f10623a = new c.d.e.a0.s<>();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof q) && ((q) obj).f10623a.equals(this.f10623a));
    }

    public int hashCode() {
        return this.f10623a.hashCode();
    }
}
