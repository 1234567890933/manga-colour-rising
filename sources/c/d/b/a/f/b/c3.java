package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class c3 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f9327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f9328c;

    public c3(a aVar, long j) {
        this.f9328c = aVar;
        this.f9327b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9328c.x(this.f9327b);
    }
}
