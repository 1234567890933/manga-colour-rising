package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class th2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wh2 f7494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ yh2 f7495c;

    public th2(yh2 yh2Var, wh2 wh2Var) {
        this.f7495c = yh2Var;
        this.f7494b = wh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wh2 wh2Var = this.f7494b;
        if (wh2Var.f8160c != null) {
            wh2Var.f8160c = null;
        }
        int size = this.f7495c.o.size();
        for (int i = 0; i < size; i++) {
            this.f7495c.o.valueAt(i).f();
        }
    }
}
