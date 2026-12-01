package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class jq1 extends kq1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f5465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f5466e;
    public final /* synthetic */ kq1 f;

    public jq1(kq1 kq1Var, int i, int i2) {
        this.f = kq1Var;
        this.f5465d = i;
        this.f5466e = i2;
    }

    @Override // c.d.b.a.e.a.hq1
    public final Object[] g() {
        return this.f.g();
    }

    @Override // java.util.List
    public final Object get(int i) {
        wh1.Y0(i, this.f5466e, "index");
        return this.f.get(i + this.f5465d);
    }

    @Override // c.d.b.a.e.a.hq1
    public final int j() {
        return this.f.j() + this.f5465d;
    }

    @Override // c.d.b.a.e.a.hq1
    public final int k() {
        return this.f.j() + this.f5465d + this.f5466e;
    }

    @Override // c.d.b.a.e.a.hq1
    public final boolean o() {
        return true;
    }

    @Override // c.d.b.a.e.a.kq1, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final kq1 subList(int i, int i2) {
        wh1.w1(i, i2, this.f5466e);
        kq1 kq1Var = this.f;
        int i3 = this.f5465d;
        return kq1Var.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5466e;
    }
}
