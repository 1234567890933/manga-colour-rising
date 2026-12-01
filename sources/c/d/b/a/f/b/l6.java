package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class l6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f9567e;
    public final /* synthetic */ e6 f;

    public l6(e6 e6Var, String str, String str2, Object obj, long j) {
        this.f = e6Var;
        this.f9564b = str;
        this.f9565c = str2;
        this.f9566d = obj;
        this.f9567e = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.K(this.f9564b, this.f9565c, this.f9566d, this.f9567e);
    }
}
