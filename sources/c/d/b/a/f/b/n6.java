package c.d.b.a.f.b;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class n6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f9621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e6 f9622c;

    public n6(e6 e6Var, long j) {
        this.f9622c = e6Var;
        this.f9621b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9622c.w(this.f9621b, true);
        this.f9622c.p().A(new AtomicReference<>());
    }
}
