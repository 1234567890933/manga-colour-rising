package b.m.b;

/* JADX INFO: loaded from: classes.dex */
public class l0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r0.a f1748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f1749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b.i.f.a f1750d;

    public l0(r0.a aVar, m mVar, b.i.f.a aVar2) {
        this.f1748b = aVar;
        this.f1749c = mVar;
        this.f1750d = aVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((c0.d) this.f1748b).a(this.f1749c, this.f1750d);
    }
}
