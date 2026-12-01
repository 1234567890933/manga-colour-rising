package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import b.v.c;
import c.d.b.a.a.v.a.f;
import c.d.b.a.a.v.b.g1;
import c.d.b.a.a.v.u;
import c.d.b.a.a.x.e;
import c.d.b.a.a.x.k;
import c.d.b.a.e.a.Cif;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.jf;
import c.d.b.a.e.a.q3;
import c.d.b.a.e.a.tm;
import c.d.b.a.e.a.w2;
import c.d.b.a.e.a.wd;
import c.d.b.a.e.a.zl;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class zzasu implements MediationInterstitialAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f10657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f10658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f10659c;

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void onDestroy() {
        c.h1("Destroying AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void onPause() {
        c.h1("Pausing AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void onResume() {
        c.h1("Resuming AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void requestInterstitialAd(Context context, k kVar, Bundle bundle, e eVar, Bundle bundle2) {
        this.f10658b = kVar;
        if (kVar == null) {
            c.t1("Listener not set for mediation. Returning.");
            return;
        }
        if (!(context instanceof Activity)) {
            c.t1("AdMobCustomTabs can only work with Activity context. Bailing out.");
            ((wd) this.f10658b).c(this, 0);
            return;
        }
        if (!q3.a(context)) {
            c.t1("Default browser does not support custom tabs. Bailing out.");
            ((wd) this.f10658b).c(this, 0);
            return;
        }
        String string = bundle.getString("tab_url");
        if (TextUtils.isEmpty(string)) {
            c.t1("The tab_url retrieved from mediation metadata is empty. Bailing out.");
            ((wd) this.f10658b).c(this, 0);
        } else {
            this.f10657a = (Activity) context;
            this.f10659c = Uri.parse(string);
            ((wd) this.f10658b).f(this);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void showInterstitial() {
        Intent intent = new Intent("android.intent.action.VIEW");
        Bundle bundle = new Bundle();
        bundle.putBinder("android.support.customtabs.extra.SESSION", null);
        intent.putExtras(bundle);
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
        b.d.a.c cVar = new b.d.a.c(intent, null);
        cVar.f1134a.setData(this.f10659c);
        g1.i.post(new jf(this, new AdOverlayInfoParcel(new f(cVar.f1134a, null), null, new Cif(this), null, new tm(0, 0, false, false, false), null)));
        u uVar = u.B;
        zl zlVar = uVar.g.j;
        Objects.requireNonNull(zlVar);
        long jA = uVar.j.a();
        synchronized (zlVar.f8781a) {
            if (zlVar.f8783c == 3) {
                if (zlVar.f8782b + ((Long) ct2.j.f.a(w2.w3)).longValue() <= jA) {
                    zlVar.f8783c = 1;
                }
            }
        }
        long jA2 = uVar.j.a();
        synchronized (zlVar.f8781a) {
            if (zlVar.f8783c == 2) {
                zlVar.f8783c = 3;
                if (zlVar.f8783c == 3) {
                    zlVar.f8782b = jA2;
                }
            }
        }
    }
}
