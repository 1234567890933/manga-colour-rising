package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class en2 implements c.d.b.a.b.i.b.InterfaceC0081b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fn2 f4381a;

    public en2(fn2 fn2Var) {
        this.f4381a = fn2Var;
    }

    @Override // c.d.b.a.b.i.b.InterfaceC0081b
    public final void b(c.d.b.a.b.b bVar) {
        synchronized (this.f4381a.f4604b) {
            try {
                fn2 fn2Var = this.f4381a;
                fn2Var.f4607e = null;
                if (fn2Var.f4605c != null) {
                    fn2Var.f4605c = null;
                }
                fn2Var.f4604b.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
