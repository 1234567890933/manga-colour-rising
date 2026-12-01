package b.i.g;

/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f1431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1432c;

    public b(c cVar, m mVar, int i) {
        this.f1431b = mVar;
        this.f1432c = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f1431b;
        int i = this.f1432c;
        b.i.c.b.h.a aVar = ((b.i.d.d.a) mVar).f1415a;
        if (aVar != null) {
            aVar.d(i);
        }
    }
}
