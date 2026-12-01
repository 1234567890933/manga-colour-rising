package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class hb extends kn<ob> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4948c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mb f4949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4950e;

    public hb(mb mbVar) {
        this.f4949d = mbVar;
    }

    public final void d() {
        synchronized (this.f4948c) {
            if (this.f4950e) {
                return;
            }
            this.f4950e = true;
            a(new eb(), new gn());
            a(new fb(this), new gb(this));
        }
    }
}
