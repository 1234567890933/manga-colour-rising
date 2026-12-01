package b.m.b;

/* JADX INFO: loaded from: classes.dex */
public class h implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0.d f1710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y0.d f1711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f1712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b.f.a f1713e;

    public h(c cVar, y0.d dVar, y0.d dVar2, boolean z, b.f.a aVar) {
        this.f1710b = dVar;
        this.f1711c = dVar2;
        this.f1712d = z;
        this.f1713e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        r0.c(this.f1710b.f1844c, this.f1711c.f1844c, this.f1712d, this.f1713e, false);
    }
}
