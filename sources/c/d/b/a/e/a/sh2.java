package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class sh2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yh2 f7292b;

    public sh2(yh2 yh2Var) {
        this.f7292b = yh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yh2 yh2Var = this.f7292b;
        if (yh2Var.G) {
            return;
        }
        yh2Var.p.e(yh2Var);
    }
}
