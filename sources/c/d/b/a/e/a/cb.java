package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class cb implements hn<ha> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mb f3857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nb f3858b;

    public cb(nb nbVar, mb mbVar) {
        this.f3858b = nbVar;
        this.f3857a = mbVar;
    }

    @Override // c.d.b.a.e.a.hn
    public final /* synthetic */ void a(ha haVar) {
        synchronized (this.f3858b.f6222a) {
            nb nbVar = this.f3858b;
            nbVar.g = 0;
            mb mbVar = nbVar.f;
            if (mbVar != null && this.f3857a != mbVar) {
                b.v.c.w0("New JS engine is loaded, marking previous one as destroyable.");
                this.f3858b.f.f();
            }
            this.f3858b.f = this.f3857a;
        }
    }
}
