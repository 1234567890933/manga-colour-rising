package c.d.b.a.a.y;

import android.os.RemoteException;
import android.widget.ImageView;
import c.d.b.a.e.a.a5;
import c.d.b.a.e.a.p5;
import com.google.android.gms.ads.nativead.NativeAdView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeAdView f3200a;

    public e(NativeAdView nativeAdView) {
        this.f3200a = nativeAdView;
    }

    public final void a(ImageView.ScaleType scaleType) {
        p5 p5Var = this.f3200a.f10645c;
        if (p5Var == null || scaleType == null) {
            return;
        }
        try {
            p5Var.Q2(new c.d.b.a.c.b(scaleType));
        } catch (RemoteException e2) {
            b.v.c.p1("Unable to call setMediaViewImageScaleType on delegate", e2);
        }
    }
}
