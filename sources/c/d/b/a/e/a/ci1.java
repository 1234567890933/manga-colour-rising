package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ci1 implements ai1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3900a;

    public ci1(String str) {
        this.f3900a = str;
    }

    @Override // c.d.b.a.e.a.ai1
    public final boolean equals(Object obj) {
        if (obj instanceof ci1) {
            return this.f3900a.equals(((ci1) obj).f3900a);
        }
        return false;
    }

    @Override // c.d.b.a.e.a.ai1
    public final int hashCode() {
        return this.f3900a.hashCode();
    }

    public final String toString() {
        return this.f3900a;
    }
}
