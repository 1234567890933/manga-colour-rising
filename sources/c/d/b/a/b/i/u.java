package c.d.b.a.b.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class u<TListener> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TListener f3336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3337b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f3338c;

    public u(b bVar, TListener tlistener) {
        this.f3338c = bVar;
        this.f3336a = tlistener;
    }

    public abstract void a();

    public abstract void b(TListener tlistener);

    public final void c() {
        synchronized (this) {
            this.f3336a = null;
        }
        synchronized (this.f3338c.k) {
            this.f3338c.k.remove(this);
        }
    }
}
