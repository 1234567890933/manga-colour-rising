package c.d.b.a.e.a;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ys2 extends bt2<p> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xc f8629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ at2 f8630e;

    public ys2(at2 at2Var, Context context, String str, xc xcVar) {
        this.f8630e = at2Var;
        this.f8627b = context;
        this.f8628c = str;
        this.f8629d = xcVar;
    }

    @Override // c.d.b.a.e.a.bt2
    public final /* bridge */ /* synthetic */ p a() {
        at2.b(this.f8627b, "native_ad");
        return new t1();
    }

    @Override // c.d.b.a.e.a.bt2
    public final p b() {
        bs2 bs2Var = this.f8630e.f3580b;
        Context context = this.f8627b;
        String str = this.f8628c;
        xc xcVar = this.f8629d;
        Objects.requireNonNull(bs2Var);
        try {
            IBinder iBinderP1 = bs2Var.b(context).P1(new c.d.b.a.c.b(context), str, xcVar, 210402000);
            if (iBinderP1 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderP1.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            return iInterfaceQueryLocalInterface instanceof p ? (p) iInterfaceQueryLocalInterface : new n(iBinderP1);
        } catch (RemoteException | c.d.b.a.c.c.a e2) {
            b.v.c.w1("Could not create remote builder for AdLoader.", e2);
            return null;
        }
    }

    @Override // c.d.b.a.e.a.bt2
    public final p c(b0 b0Var) {
        return b0Var.V0(new c.d.b.a.c.b(this.f8627b), this.f8628c, this.f8629d, 210402000);
    }
}
