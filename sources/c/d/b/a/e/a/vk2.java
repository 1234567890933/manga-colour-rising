package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class vk2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f7958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ al2 f7959d;

    public vk2(al2 al2Var, int i, long j) {
        this.f7959d = al2Var;
        this.f7957b = i;
        this.f7958c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((yp) this.f7959d.f3522b).n += this.f7957b;
    }
}
