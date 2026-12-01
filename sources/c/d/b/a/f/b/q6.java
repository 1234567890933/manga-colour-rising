package c.d.b.a.f.b;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class q6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e6 f9682e;

    public q6(e6 e6Var, AtomicReference atomicReference, String str, String str2) {
        this.f9682e = e6Var;
        this.f9679b = atomicReference;
        this.f9680c = str;
        this.f9681d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s7 s7VarX = this.f9682e.f9757a.x();
        AtomicReference atomicReference = this.f9679b;
        String str = this.f9680c;
        String str2 = this.f9681d;
        s7VarX.b();
        s7VarX.t();
        s7VarX.z(new h8(s7VarX, atomicReference, null, str, str2, s7VarX.I(false)));
    }
}
