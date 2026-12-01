package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class as2<AdT> extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.a.w.b<AdT> f3572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AdT f3573c;

    public as2(c.d.b.a.a.w.b<AdT> bVar, AdT adt) {
        this.f3572b = bVar;
        this.f3573c = adt;
    }

    @Override // c.d.b.a.e.a.j
    public final void a() {
        AdT adt;
        c.d.b.a.a.w.b<AdT> bVar = this.f3572b;
        if (bVar == null || (adt = this.f3573c) == null) {
            return;
        }
        bVar.b(adt);
    }

    @Override // c.d.b.a.e.a.j
    public final void g3(xr2 xr2Var) {
        c.d.b.a.a.w.b<AdT> bVar = this.f3572b;
        if (bVar != null) {
            bVar.a(xr2Var.u());
        }
    }
}
