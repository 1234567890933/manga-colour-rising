package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class go implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f4824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ io f4825c;

    public go(io ioVar, boolean z) {
        this.f4825c = ioVar;
        this.f4824b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4825c.c("windowVisibilityChanged", "isVisible", String.valueOf(this.f4824b));
    }
}
