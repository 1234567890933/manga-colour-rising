package c.d.b.a.a.y;

import android.os.RemoteException;
import c.d.b.a.a.m;
import c.d.b.a.e.a.p1;
import c.d.b.a.e.a.p5;
import com.google.android.gms.ads.nativead.NativeAdView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeAdView f3199a;

    public d(NativeAdView nativeAdView) {
        this.f3199a = nativeAdView;
    }

    public final void a(m mVar) {
        p5 p5Var = this.f3199a.f10645c;
        if (p5Var == null) {
            return;
        }
        try {
            if (mVar instanceof p1) {
                p5Var.l3(((p1) mVar).f6582a);
            } else if (mVar == null) {
                p5Var.l3(null);
            } else {
                b.v.c.h1("Use MediaContent provided by NativeAd.getMediaContent");
            }
        } catch (RemoteException e2) {
            b.v.c.p1("Unable to call setMediaContent on delegate", e2);
        }
    }
}
