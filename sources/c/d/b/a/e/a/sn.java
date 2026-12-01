package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class sn implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yn f7324d;

    public sn(yn ynVar, String str, String str2) {
        this.f7324d = ynVar;
        this.f7322b = str;
        this.f7323c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zn znVar = this.f7324d.q;
        if (znVar != null) {
            ((io) znVar).h(this.f7322b, this.f7323c);
        }
    }
}
