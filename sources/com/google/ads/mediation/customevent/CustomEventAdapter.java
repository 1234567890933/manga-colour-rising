package com.google.ads.mediation.customevent;

import android.app.Activity;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.RecentlyNonNull;
import c.d.a.d.a;
import c.d.a.d.g.d;
import c.d.a.d.g.e;
import c.d.b.a.a.x.s.c;
import c.d.b.a.e.a.be;
import c.d.b.a.e.a.ce;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.de;
import c.d.b.a.e.a.im;
import com.google.ads.mediation.MediationBannerAdapter;
import com.google.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.common.annotation.KeepName;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@KeepName
public final class CustomEventAdapter implements MediationBannerAdapter<c, c.d.a.d.g.c>, MediationInterstitialAdapter<c, c.d.a.d.g.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CustomEventBanner f10628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CustomEventInterstitial f10629b;

    public static <T> T a(String str) {
        try {
            return (T) Class.forName(null).newInstance();
        } catch (Throwable th) {
            String message = th.getMessage();
            StringBuilder sb = new StringBuilder("null".length() + 46 + String.valueOf(message).length());
            sb.append("Could not instantiate custom event adapter: ");
            sb.append((String) null);
            sb.append(". ");
            sb.append(message);
            b.v.c.t1(sb.toString());
            return null;
        }
    }

    @Override // com.google.ads.mediation.MediationBannerAdapter, c.d.a.d.b
    public void destroy() {
        CustomEventBanner customEventBanner = this.f10628a;
        if (customEventBanner != null) {
            customEventBanner.destroy();
        }
        CustomEventInterstitial customEventInterstitial = this.f10629b;
        if (customEventInterstitial != null) {
            customEventInterstitial.destroy();
        }
    }

    @Override // com.google.ads.mediation.MediationBannerAdapter, c.d.a.d.b
    @RecentlyNonNull
    public Class<c> getAdditionalParametersType() {
        return c.class;
    }

    @Override // com.google.ads.mediation.MediationBannerAdapter
    @RecentlyNonNull
    public View getBannerView() {
        return null;
    }

    @Override // com.google.ads.mediation.MediationBannerAdapter, c.d.a.d.b
    @RecentlyNonNull
    public Class<c.d.a.d.g.c> getServerParametersType() {
        return c.d.a.d.g.c.class;
    }

    @Override // com.google.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(@RecentlyNonNull c.d.a.d.c cVar, @RecentlyNonNull Activity activity, @RecentlyNonNull c.d.a.d.g.c cVar2, @RecentlyNonNull c.d.a.c cVar3, @RecentlyNonNull a aVar, @RecentlyNonNull c cVar4) {
        Objects.requireNonNull(cVar2);
        CustomEventBanner customEventBanner = (CustomEventBanner) a(null);
        this.f10628a = customEventBanner;
        if (customEventBanner != null) {
            this.f10628a.requestBannerAd(new d(this, cVar), activity, null, null, cVar3, aVar, cVar4 != null ? cVar4.f3187a.get(null) : null);
            return;
        }
        c.d.a.a aVar2 = c.d.a.a.INTERNAL_ERROR;
        de deVar = (de) cVar;
        Objects.requireNonNull(deVar);
        String strValueOf = String.valueOf(aVar2);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
        sb.append("Adapter called onFailedToReceiveAd with error. ");
        sb.append(strValueOf);
        b.v.c.h1(sb.toString());
        im imVar = ct2.j.f3976a;
        if (!im.h()) {
            b.v.c.z1("#008 Must be called on the main UI thread.", null);
            im.f5220b.post(new be(deVar, aVar2));
        } else {
            try {
                deVar.f4084a.e0(b.v.c.g0(aVar2));
            } catch (RemoteException e2) {
                b.v.c.z1("#007 Could not call remote method.", e2);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(@RecentlyNonNull c.d.a.d.d dVar, @RecentlyNonNull Activity activity, @RecentlyNonNull c.d.a.d.g.c cVar, @RecentlyNonNull a aVar, @RecentlyNonNull c cVar2) {
        Objects.requireNonNull(cVar);
        CustomEventInterstitial customEventInterstitial = (CustomEventInterstitial) a(null);
        this.f10629b = customEventInterstitial;
        if (customEventInterstitial != null) {
            this.f10629b.requestInterstitialAd(new e(this, this, dVar), activity, null, null, aVar, cVar2 != null ? cVar2.f3187a.get(null) : null);
            return;
        }
        c.d.a.a aVar2 = c.d.a.a.INTERNAL_ERROR;
        de deVar = (de) dVar;
        Objects.requireNonNull(deVar);
        String strValueOf = String.valueOf(aVar2);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
        sb.append("Adapter called onFailedToReceiveAd with error ");
        sb.append(strValueOf);
        sb.append(".");
        b.v.c.h1(sb.toString());
        im imVar = ct2.j.f3976a;
        if (!im.h()) {
            b.v.c.z1("#008 Must be called on the main UI thread.", null);
            im.f5220b.post(new ce(deVar, aVar2));
        } else {
            try {
                deVar.f4084a.e0(b.v.c.g0(aVar2));
            } catch (RemoteException e2) {
                b.v.c.z1("#007 Could not call remote method.", e2);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        this.f10629b.showInterstitial();
    }
}
