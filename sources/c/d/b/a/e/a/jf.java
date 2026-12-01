package c.d.b.a.e.a;

import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.internal.ads.zzasu;

/* JADX INFO: loaded from: classes.dex */
public final class jf implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdOverlayInfoParcel f5387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzasu f5388c;

    public jf(zzasu zzasuVar, AdOverlayInfoParcel adOverlayInfoParcel) {
        this.f5388c = zzasuVar;
        this.f5387b = adOverlayInfoParcel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c.d.b.a.a.v.a.p pVar = c.d.b.a.a.v.u.B.f3183b;
        c.d.b.a.a.v.a.p.a(this.f5388c.f10657a, this.f5387b, true);
    }
}
