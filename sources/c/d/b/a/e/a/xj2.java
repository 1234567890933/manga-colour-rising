package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class xj2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8390a;

    public final synchronized boolean a() {
        if (this.f8390a) {
            return false;
        }
        this.f8390a = true;
        notifyAll();
        return true;
    }
}
