package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f3385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f3386d;

    public a(s0 s0Var, String str, long j) {
        this.f3386d = s0Var;
        this.f3384b = str;
        this.f3385c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3386d.f7183b.a(this.f3384b, this.f3385c);
        s0 s0Var = this.f3386d;
        s0Var.f7183b.b(s0Var.toString());
    }
}
