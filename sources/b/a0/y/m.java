package b.a0.y;

/* JADX INFO: loaded from: classes.dex */
public class m implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.d.c.a.a.a f470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b.a0.y.t.s.c f471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f472d;

    public m(o oVar, c.d.c.a.a.a aVar, b.a0.y.t.s.c cVar) {
        this.f472d = oVar;
        this.f470b = aVar;
        this.f471c = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ((b.a0.y.t.s.a) this.f470b).get();
            b.a0.m.c().a(o.u, String.format("Starting work for %s", this.f472d.f.f590c), new Throwable[0]);
            o oVar = this.f472d;
            oVar.s = oVar.g.startWork();
            this.f471c.m(this.f472d.s);
        } catch (Throwable th) {
            this.f471c.l(th);
        }
    }
}
