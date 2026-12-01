package b.m.b;

/* JADX INFO: loaded from: classes.dex */
public class n0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r0.a f1763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f1764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b.i.f.a f1765d;

    public n0(r0.a aVar, m mVar, b.i.f.a aVar2) {
        this.f1763b = aVar;
        this.f1764c = mVar;
        this.f1765d = aVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((c0.d) this.f1763b).a(this.f1764c, this.f1765d);
    }
}
