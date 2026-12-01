package c.d.b.a.a.v.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import c.d.b.a.a.v.b.g1;
import c.d.b.a.e.a.tr2;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    public static final void a(Context context, AdOverlayInfoParcel adOverlayInfoParcel, boolean z) {
        if (adOverlayInfoParcel.l == 4 && adOverlayInfoParcel.f10634d == null) {
            tr2 tr2Var = adOverlayInfoParcel.f10633c;
            if (tr2Var != null) {
                tr2Var.z();
            }
            Activity activityH = adOverlayInfoParcel.f10635e.h();
            f fVar = adOverlayInfoParcel.f10632b;
            if (fVar != null && fVar.k && activityH != null) {
                context = activityH;
            }
            a aVar = c.d.b.a.a.v.u.B.f3182a;
            a.b(context, fVar, adOverlayInfoParcel.j, fVar != null ? fVar.j : null);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context, "com.google.android.gms.ads.AdActivity");
        intent.putExtra("com.google.android.gms.ads.internal.overlay.useClientJar", adOverlayInfoParcel.n.f7522e);
        intent.putExtra("shouldCallOnOverlayOpened", z);
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", adOverlayInfoParcel);
        intent.putExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", bundle);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        g1.k(context, intent);
    }
}
