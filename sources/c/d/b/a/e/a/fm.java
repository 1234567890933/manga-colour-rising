package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class fm extends Thread {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f4591b;

    public fm(String str) {
        this.f4591b = str;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        new sm(null).g(this.f4591b);
    }
}
