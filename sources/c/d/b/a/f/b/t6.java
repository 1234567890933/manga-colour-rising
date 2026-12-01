package c.d.b.a.f.b;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class t6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f9736e;
    public final /* synthetic */ e6 f;

    public t6(e6 e6Var, AtomicReference atomicReference, String str, String str2, boolean z) {
        this.f = e6Var;
        this.f9733b = atomicReference;
        this.f9734c = str;
        this.f9735d = str2;
        this.f9736e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s7 s7VarX = this.f.f9757a.x();
        AtomicReference atomicReference = this.f9733b;
        String str = this.f9734c;
        String str2 = this.f9735d;
        boolean z = this.f9736e;
        s7VarX.b();
        s7VarX.t();
        s7VarX.z(new j8(s7VarX, atomicReference, null, str, str2, z, s7VarX.I(false)));
    }
}
