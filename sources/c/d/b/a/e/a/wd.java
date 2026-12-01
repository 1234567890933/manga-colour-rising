package c.d.b.a.e.a;

import android.os.RemoteException;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class wd implements c.d.b.a.a.x.h, c.d.b.a.a.x.k, c.d.b.a.a.x.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ed f8126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c.d.a.d.h f8127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.d.b.a.a.t.e f8128c;

    public wd(ed edVar) {
        this.f8126a = edVar;
    }

    public final void a(MediationInterstitialAdapter mediationInterstitialAdapter) {
        b.v.c.e("#008 Must be called on the main UI thread.");
        b.v.c.h1("Adapter called onAdClosed.");
        try {
            this.f8126a.d();
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    public final void b(MediationBannerAdapter mediationBannerAdapter, c.d.b.a.a.a aVar) {
        b.v.c.e("#008 Must be called on the main UI thread.");
        int i = aVar.f2950a;
        String str = aVar.f2951b;
        String str2 = aVar.f2952c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 97 + String.valueOf(str2).length());
        sb.append("Adapter called onAdFailedToLoad with error. ErrorCode: ");
        sb.append(i);
        sb.append(". ErrorMessage: ");
        sb.append(str);
        sb.append(". ErrorDomain: ");
        sb.append(str2);
        b.v.c.h1(sb.toString());
        try {
            this.f8126a.K0(aVar.a());
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    public final void c(MediationInterstitialAdapter mediationInterstitialAdapter, int i) {
        b.v.c.e("#008 Must be called on the main UI thread.");
        StringBuilder sb = new StringBuilder(55);
        sb.append("Adapter called onAdFailedToLoad with error ");
        sb.append(i);
        sb.append(".");
        b.v.c.h1(sb.toString());
        try {
            this.f8126a.e0(i);
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    public final void d(MediationInterstitialAdapter mediationInterstitialAdapter, c.d.b.a.a.a aVar) {
        b.v.c.e("#008 Must be called on the main UI thread.");
        int i = aVar.f2950a;
        String str = aVar.f2951b;
        String str2 = aVar.f2952c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 97 + String.valueOf(str2).length());
        sb.append("Adapter called onAdFailedToLoad with error. ErrorCode: ");
        sb.append(i);
        sb.append(". ErrorMessage: ");
        sb.append(str);
        sb.append(". ErrorDomain: ");
        sb.append(str2);
        b.v.c.h1(sb.toString());
        try {
            this.f8126a.K0(aVar.a());
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    public final void e(MediationNativeAdapter mediationNativeAdapter, c.d.b.a.a.a aVar) {
        b.v.c.e("#008 Must be called on the main UI thread.");
        int i = aVar.f2950a;
        String str = aVar.f2951b;
        String str2 = aVar.f2952c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 97 + String.valueOf(str2).length());
        sb.append("Adapter called onAdFailedToLoad with error. ErrorCode: ");
        sb.append(i);
        sb.append(". ErrorMessage: ");
        sb.append(str);
        sb.append(". ErrorDomain: ");
        sb.append(str2);
        b.v.c.h1(sb.toString());
        try {
            this.f8126a.K0(aVar.a());
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    public final void f(MediationInterstitialAdapter mediationInterstitialAdapter) {
        b.v.c.e("#008 Must be called on the main UI thread.");
        b.v.c.h1("Adapter called onAdLoaded.");
        try {
            this.f8126a.h();
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    public final void g(MediationInterstitialAdapter mediationInterstitialAdapter) {
        b.v.c.e("#008 Must be called on the main UI thread.");
        b.v.c.h1("Adapter called onAdOpened.");
        try {
            this.f8126a.i();
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }
}
