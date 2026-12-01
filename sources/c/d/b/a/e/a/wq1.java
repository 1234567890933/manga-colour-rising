package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class wq1 extends kq1<Object> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f8223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f8224e;
    public final transient int f;

    public wq1(Object[] objArr, int i, int i2) {
        this.f8223d = objArr;
        this.f8224e = i;
        this.f = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wh1.Y0(i, this.f, "index");
        return this.f8223d[i + i + this.f8224e];
    }

    @Override // c.d.b.a.e.a.hq1
    public final boolean o() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f;
    }
}
