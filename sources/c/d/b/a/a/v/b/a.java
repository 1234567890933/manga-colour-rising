package c.d.b.a.a.v.b;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f3043b;

    public a(z zVar) {
        this.f3043b = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f3043b;
        Thread.currentThread();
        Objects.requireNonNull(zVar);
        this.f3043b.a();
    }
}
