package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class db implements fn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mb f4071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nb f4072b;

    public db(nb nbVar, mb mbVar) {
        this.f4072b = nbVar;
        this.f4071a = mbVar;
    }

    @Override // c.d.b.a.e.a.fn
    public final void zza() {
        synchronized (this.f4072b.f6222a) {
            this.f4072b.g = 1;
            b.v.c.w0("Failed loading new engine. Marking new engine destroyable.");
            this.f4071a.f();
        }
    }
}
