package c.d.b.a.g;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f9903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Callable f9904c;

    public v(t tVar, Callable callable) {
        this.f9903b = tVar;
        this.f9904c = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f9903b.e(this.f9904c.call());
        } catch (Exception e2) {
            this.f9903b.d(e2);
        }
    }
}
