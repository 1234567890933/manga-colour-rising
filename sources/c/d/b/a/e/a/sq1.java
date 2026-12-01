package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class sq1<E> extends kq1<E> {
    public static final kq1<Object> f = new sq1(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f7346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f7347e;

    public sq1(Object[] objArr, int i) {
        this.f7346d = objArr;
        this.f7347e = i;
    }

    @Override // c.d.b.a.e.a.hq1
    public final Object[] g() {
        return this.f7346d;
    }

    @Override // java.util.List
    public final E get(int i) {
        wh1.Y0(i, this.f7347e, "index");
        return (E) this.f7346d[i];
    }

    @Override // c.d.b.a.e.a.hq1
    public final int j() {
        return 0;
    }

    @Override // c.d.b.a.e.a.hq1
    public final int k() {
        return this.f7347e;
    }

    @Override // c.d.b.a.e.a.hq1
    public final boolean o() {
        return false;
    }

    @Override // c.d.b.a.e.a.kq1, c.d.b.a.e.a.hq1
    public final int p(Object[] objArr, int i) {
        System.arraycopy(this.f7346d, 0, objArr, i, this.f7347e);
        return i + this.f7347e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7347e;
    }
}
