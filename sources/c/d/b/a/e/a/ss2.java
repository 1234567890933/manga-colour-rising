package c.d.b.a.e.a;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class ss2 extends bt2<ll> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f7356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xc f7357c;

    public ss2(Context context, xc xcVar) {
        this.f7356b = context;
        this.f7357c = xcVar;
    }

    @Override // c.d.b.a.e.a.bt2
    public final /* bridge */ /* synthetic */ ll a() {
        return null;
    }

    @Override // c.d.b.a.e.a.bt2
    public final ll b() {
        try {
            return ((ol) b.v.c.n0(this.f7356b, "com.google.android.gms.ads.DynamiteSignalGeneratorCreatorImpl", rs2.f7160a)).d0(new c.d.b.a.c.b(this.f7356b), this.f7357c, 210402000);
        } catch (RemoteException | rm | NullPointerException unused) {
            return null;
        }
    }

    @Override // c.d.b.a.e.a.bt2
    public final ll c(b0 b0Var) {
        return b0Var.w1(new c.d.b.a.c.b(this.f7356b), this.f7357c, 210402000);
    }
}
