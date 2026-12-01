package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class d62 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d72 f4043b;

    public d62(d72 d72Var) {
        this.f4043b = d72Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue;
        if (this.f4043b.f4050b != null) {
            return;
        }
        synchronized (d72.f4046c) {
            if (this.f4043b.f4050b == null) {
                boolean z = false;
                try {
                    zBooleanValue = w2.n1.d().booleanValue();
                } catch (IllegalStateException unused) {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    try {
                        d72.f4047d = new co2(this.f4043b.f4049a.f4295a, "ADSHIELD", null);
                    } catch (Throwable unused2) {
                    }
                }
                z = zBooleanValue;
                this.f4043b.f4050b = Boolean.valueOf(z);
                d72.f4046c.open();
            }
        }
    }
}
