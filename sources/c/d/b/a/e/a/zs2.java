package c.d.b.a.e.a;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.widget.FrameLayout;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class zs2 extends bt2<p5> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f8837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f8838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f8839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ at2 f8840e;

    public zs2(at2 at2Var, FrameLayout frameLayout, FrameLayout frameLayout2, Context context) {
        this.f8840e = at2Var;
        this.f8837b = frameLayout;
        this.f8838c = frameLayout2;
        this.f8839d = context;
    }

    @Override // c.d.b.a.e.a.bt2
    public final /* bridge */ /* synthetic */ p5 a() {
        at2.b(this.f8839d, "native_ad_view_delegate");
        return new w1();
    }

    @Override // c.d.b.a.e.a.bt2
    public final p5 b() {
        c7 c7Var = this.f8840e.f3581c;
        Context context = this.f8839d;
        FrameLayout frameLayout = this.f8837b;
        FrameLayout frameLayout2 = this.f8838c;
        Objects.requireNonNull(c7Var);
        try {
            IBinder iBinderP1 = c7Var.b(context).P1(new c.d.b.a.c.b(context), new c.d.b.a.c.b(frameLayout), new c.d.b.a.c.b(frameLayout2), 210402000);
            if (iBinderP1 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderP1.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
            return iInterfaceQueryLocalInterface instanceof p5 ? (p5) iInterfaceQueryLocalInterface : new n5(iBinderP1);
        } catch (RemoteException | c.d.b.a.c.c.a e2) {
            b.v.c.w1("Could not create remote NativeAdViewDelegate.", e2);
            return null;
        }
    }

    @Override // c.d.b.a.e.a.bt2
    public final p5 c(b0 b0Var) {
        return b0Var.w0(new c.d.b.a.c.b(this.f8837b), new c.d.b.a.c.b(this.f8838c));
    }
}
