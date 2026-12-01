package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class wk2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f8177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f8178e;
    public final /* synthetic */ al2 f;

    public wk2(al2 al2Var, int i, int i2, int i3, float f) {
        this.f = al2Var;
        this.f8175b = i;
        this.f8176c = i2;
        this.f8177d = i3;
        this.f8178e = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bl2 bl2Var = this.f.f3522b;
        int i = this.f8175b;
        int i2 = this.f8176c;
        xp xpVar = ((yp) bl2Var).l;
        if (xpVar != null) {
            xpVar.d(i, i2);
        }
    }
}
