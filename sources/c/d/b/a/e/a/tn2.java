package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class tn2 implements c.d.b.a.b.i.b.InterfaceC0081b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dn f7537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ un2 f7538b;

    public tn2(un2 un2Var, dn dnVar) {
        this.f7538b = un2Var;
        this.f7537a = dnVar;
    }

    @Override // c.d.b.a.b.i.b.InterfaceC0081b
    public final void b(c.d.b.a.b.b bVar) {
        synchronized (this.f7538b.f7752d) {
            this.f7537a.b(new RuntimeException("Connection failed."));
        }
    }
}
