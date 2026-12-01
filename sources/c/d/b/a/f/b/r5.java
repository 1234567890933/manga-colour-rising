package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class r5 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f9703e;
    public final /* synthetic */ b5 f;

    public r5(b5 b5Var, String str, String str2, String str3, long j) {
        this.f = b5Var;
        this.f9700b = str;
        this.f9701c = str2;
        this.f9702d = str3;
        this.f9703e = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f9700b == null) {
            this.f.f9305b.j.w().D(this.f9701c, null);
            return;
        }
        j7 j7VarW = this.f.f9305b.j.w();
        String str = this.f9701c;
        j7VarW.b();
        synchronized (j7VarW) {
            String str2 = j7VarW.m;
            if (str2 != null) {
                str2.equals(str);
            }
            j7VarW.m = str;
        }
    }
}
