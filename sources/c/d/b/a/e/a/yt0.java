package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class yt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8631a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f8632b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f8633c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f8634d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f8635e = new Object();
    public final Object f = new Object();
    public final Object g = new Object();
    public final Object h = new Object();

    public final synchronized long a() {
        long j;
        synchronized (this.g) {
            j = this.f8633c;
        }
        return j;
    }

    public final synchronized void b(long j) {
        synchronized (this.h) {
            this.f8634d = j;
        }
    }
}
