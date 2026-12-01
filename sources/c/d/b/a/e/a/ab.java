package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ab implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ mb f3444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ha f3445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nb f3446d;

    public ab(nb nbVar, mb mbVar, ha haVar) {
        this.f3446d = nbVar;
        this.f3444b = mbVar;
        this.f3445c = haVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f3446d.f6222a) {
            try {
                if (this.f3444b.c() != -1 && this.f3444b.c() != 1) {
                    this.f3444b.b();
                    dt1 dt1Var = zm.f8795e;
                    final ha haVar = this.f3445c;
                    dt1Var.execute(new Runnable(haVar) { // from class: c.d.b.a.e.a.za

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final ha f8716b;

                        {
                            this.f8716b = haVar;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f8716b.i();
                        }
                    });
                    b.v.c.w0("Could not receive loaded message in a timely manner. Rejecting.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
