package com.google.ads.mediation;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.RecentlyNonNull;
import b.v.c;
import c.d.a.d.i;
import c.d.a.d.j;
import c.d.a.d.l;
import c.d.b.a.a.d;
import c.d.b.a.a.f;
import c.d.b.a.a.h;
import c.d.b.a.a.r;
import c.d.b.a.a.w.a;
import c.d.b.a.a.x.e;
import c.d.b.a.a.x.k;
import c.d.b.a.a.x.m;
import c.d.b.a.a.x.o;
import c.d.b.a.a.x.q;
import c.d.b.a.a.x.u;
import c.d.b.a.c.b;
import c.d.b.a.e.a.a1;
import c.d.b.a.e.a.at2;
import c.d.b.a.e.a.b5;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.d2;
import c.d.b.a.e.a.e7;
import c.d.b.a.e.a.f7;
import c.d.b.a.e.a.g7;
import c.d.b.a.e.a.gs2;
import c.d.b.a.e.a.h1;
import c.d.b.a.e.a.h7;
import c.d.b.a.e.a.hs2;
import c.d.b.a.e.a.im;
import c.d.b.a.e.a.j1;
import c.d.b.a.e.a.p;
import c.d.b.a.e.a.s1;
import c.d.b.a.e.a.t;
import c.d.b.a.e.a.t1;
import c.d.b.a.e.a.tr2;
import c.d.b.a.e.a.uc;
import c.d.b.a.e.a.ul2;
import c.d.b.a.e.a.ur2;
import c.d.b.a.e.a.vs2;
import c.d.b.a.e.a.ws2;
import c.d.b.a.e.a.x1;
import c.d.b.a.e.a.yd;
import c.d.b.a.e.a.ys2;
import c.d.b.a.e.a.zr2;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.internal.ads.zzbhx;
import java.util.Date;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractAdViewAdapter implements com.google.android.gms.ads.mediation.MediationBannerAdapter, MediationNativeAdapter, q, zzbhx, u {

    @RecentlyNonNull
    public static final String AD_UNIT_ID_PARAMETER = "pubid";

    @RecentlyNonNull
    public h zza;

    @RecentlyNonNull
    public a zzb;
    private d zzc;

    @RecentlyNonNull
    public String getAdUnitId(@RecentlyNonNull Bundle bundle) {
        return bundle.getString(AD_UNIT_ID_PARAMETER);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    @RecentlyNonNull
    public View getBannerView() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbhx
    @RecentlyNonNull
    public Bundle getInterstitialAdapterInfo() {
        Bundle bundle = new Bundle();
        bundle.putInt("capabilities", 1);
        return bundle;
    }

    @Override // c.d.b.a.a.x.u
    public a1 getVideoController() {
        a1 a1Var;
        h hVar = this.zza;
        if (hVar == null) {
            return null;
        }
        c.d.b.a.a.q qVar = hVar.f2973b.f5298c;
        synchronized (qVar.f2979a) {
            a1Var = qVar.f2980b;
        }
        return a1Var;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, c.d.b.a.a.x.f, com.google.android.gms.ads.mediation.MediationNativeAdapter, com.google.android.gms.internal.ads.zzbhx, com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void onDestroy() {
        h hVar = this.zza;
        if (hVar != null) {
            j1 j1Var = hVar.f2973b;
            Objects.requireNonNull(j1Var);
            try {
                t tVar = j1Var.i;
                if (tVar != null) {
                    tVar.b();
                }
            } catch (RemoteException e2) {
                c.z1("#007 Could not call remote method.", e2);
            }
            this.zza = null;
        }
        if (this.zzb != null) {
            this.zzb = null;
        }
        if (this.zzc != null) {
            this.zzc = null;
        }
    }

    @Override // c.d.b.a.a.x.q
    public void onImmersiveModeUpdated(boolean z) {
        a aVar = this.zzb;
        if (aVar != null) {
            aVar.c(z);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, c.d.b.a.a.x.f, com.google.android.gms.ads.mediation.MediationNativeAdapter, com.google.android.gms.internal.ads.zzbhx, com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void onPause() {
        h hVar = this.zza;
        if (hVar != null) {
            j1 j1Var = hVar.f2973b;
            Objects.requireNonNull(j1Var);
            try {
                t tVar = j1Var.i;
                if (tVar != null) {
                    tVar.d();
                }
            } catch (RemoteException e2) {
                c.z1("#007 Could not call remote method.", e2);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, c.d.b.a.a.x.f, com.google.android.gms.ads.mediation.MediationNativeAdapter, com.google.android.gms.internal.ads.zzbhx, com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void onResume() {
        h hVar = this.zza;
        if (hVar != null) {
            j1 j1Var = hVar.f2973b;
            Objects.requireNonNull(j1Var);
            try {
                t tVar = j1Var.i;
                if (tVar != null) {
                    tVar.g();
                }
            } catch (RemoteException e2) {
                c.z1("#007 Could not call remote method.", e2);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(@RecentlyNonNull Context context, @RecentlyNonNull c.d.b.a.a.x.h hVar, @RecentlyNonNull Bundle bundle, @RecentlyNonNull f fVar, @RecentlyNonNull e eVar, @RecentlyNonNull Bundle bundle2) {
        h hVar2 = new h(context);
        this.zza = hVar2;
        hVar2.setAdSize(new f(fVar.f2966a, fVar.f2967b));
        this.zza.setAdUnitId(getAdUnitId(bundle));
        this.zza.setAdListener(new i(this, hVar));
        h hVar3 = this.zza;
        c.d.b.a.a.e eVarZzb = zzb(context, eVar, bundle2, bundle);
        j1 j1Var = hVar3.f2973b;
        h1 h1Var = eVarZzb.f2964a;
        Objects.requireNonNull(j1Var);
        try {
            if (j1Var.i == null) {
                if (j1Var.g == null || j1Var.k == null) {
                    throw new IllegalStateException("The ad size and ad unit ID must be set before loadAd is called.");
                }
                Context context2 = j1Var.l.getContext();
                hs2 hs2VarA = j1.a(context2, j1Var.g, j1Var.m);
                t tVarD = "search_v2".equals(hs2VarA.f5073b) ? new ws2(ct2.j.f3977b, context2, hs2VarA, j1Var.k).d(context2, false) : new vs2(ct2.j.f3977b, context2, hs2VarA, j1Var.k, j1Var.f5296a).d(context2, false);
                j1Var.i = tVarD;
                tVarD.U2(new zr2(j1Var.f5299d));
                tr2 tr2Var = j1Var.f5300e;
                if (tr2Var != null) {
                    j1Var.i.r2(new ur2(tr2Var));
                }
                c.d.b.a.a.s.c cVar = j1Var.h;
                if (cVar != null) {
                    j1Var.i.s3(new ul2(cVar));
                }
                r rVar = j1Var.j;
                if (rVar != null) {
                    j1Var.i.T0(new d2(rVar));
                }
                j1Var.i.o0(new x1(j1Var.o));
                j1Var.i.f1(j1Var.n);
                t tVar = j1Var.i;
                if (tVar != null) {
                    try {
                        c.d.b.a.c.a aVarA = tVar.a();
                        if (aVarA != null) {
                            j1Var.l.addView((View) b.J1(aVarA));
                        }
                    } catch (RemoteException e2) {
                        c.z1("#007 Could not call remote method.", e2);
                    }
                }
            }
            t tVar2 = j1Var.i;
            Objects.requireNonNull(tVar2);
            if (tVar2.T(j1Var.f5297b.a(j1Var.l.getContext(), h1Var))) {
                j1Var.f5296a.f7658b = h1Var.g;
            }
        } catch (RemoteException e3) {
            c.z1("#007 Could not call remote method.", e3);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(@RecentlyNonNull Context context, @RecentlyNonNull k kVar, @RecentlyNonNull Bundle bundle, @RecentlyNonNull e eVar, @RecentlyNonNull Bundle bundle2) {
        a.a(context, getAdUnitId(bundle), zzb(context, eVar, bundle2, bundle), new j(this, kVar));
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void requestNativeAd(@RecentlyNonNull Context context, @RecentlyNonNull m mVar, @RecentlyNonNull Bundle bundle, @RecentlyNonNull o oVar, @RecentlyNonNull Bundle bundle2) {
        c.d.b.a.a.t.d dVar;
        c.d.b.a.a.y.c cVar;
        d dVar2;
        l lVar = new l(this, mVar);
        String string = bundle.getString(AD_UNIT_ID_PARAMETER);
        c.h(context, "context cannot be null");
        at2 at2Var = ct2.j.f3977b;
        uc ucVar = new uc();
        Objects.requireNonNull(at2Var);
        p pVarD = new ys2(at2Var, context, string, ucVar).d(context, false);
        try {
            pVarD.C1(new zr2(lVar));
        } catch (RemoteException e2) {
            c.w1("Failed to set AdListener.", e2);
        }
        yd ydVar = (yd) oVar;
        b5 b5Var = ydVar.g;
        c.d.b.a.a.t.d.a aVar = new c.d.b.a.a.t.d.a();
        if (b5Var == null) {
            dVar = new c.d.b.a.a.t.d(aVar);
        } else {
            int i = b5Var.f3635b;
            if (i == 2) {
                aVar.f = b5Var.f;
            } else {
                if (i != 3) {
                    if (i == 4) {
                        aVar.g = b5Var.h;
                        aVar.f2995c = b5Var.i;
                    }
                }
                d2 d2Var = b5Var.g;
                if (d2Var != null) {
                    aVar.f2997e = new r(d2Var);
                }
                aVar.f = b5Var.f;
            }
            aVar.f2993a = b5Var.f3636c;
            aVar.f2994b = b5Var.f3637d;
            aVar.f2996d = b5Var.f3638e;
            dVar = new c.d.b.a.a.t.d(aVar);
        }
        try {
            pVarD.r3(new b5(dVar));
        } catch (RemoteException e3) {
            c.w1("Failed to specify native ad options", e3);
        }
        b5 b5Var2 = ydVar.g;
        c.d.b.a.a.y.c.a aVar2 = new c.d.b.a.a.y.c.a();
        if (b5Var2 == null) {
            cVar = new c.d.b.a.a.y.c(aVar2);
        } else {
            int i2 = b5Var2.f3635b;
            if (i2 == 2) {
                aVar2.f3198e = b5Var2.f;
            } else {
                if (i2 != 3) {
                    if (i2 == 4) {
                        aVar2.f = b5Var2.h;
                        aVar2.f3195b = b5Var2.i;
                    }
                }
                d2 d2Var2 = b5Var2.g;
                if (d2Var2 != null) {
                    aVar2.f3197d = new r(d2Var2);
                }
                aVar2.f3198e = b5Var2.f;
            }
            aVar2.f3194a = b5Var2.f3636c;
            aVar2.f3196c = b5Var2.f3638e;
            cVar = new c.d.b.a.a.y.c(aVar2);
        }
        try {
            boolean z = cVar.f3189a;
            boolean z2 = cVar.f3191c;
            int i3 = cVar.f3192d;
            r rVar = cVar.f3193e;
            pVarD.r3(new b5(4, z, -1, z2, i3, rVar != null ? new d2(rVar) : null, cVar.f, cVar.f3190b));
        } catch (RemoteException e4) {
            c.w1("Failed to specify native ad options", e4);
        }
        if (ydVar.h.contains("6")) {
            try {
                pVarD.O2(new h7(lVar));
            } catch (RemoteException e5) {
                c.w1("Failed to add google native ad listener", e5);
            }
        }
        if (ydVar.h.contains("3")) {
            for (String str : ydVar.j.keySet()) {
                g7 g7Var = new g7(lVar, true != ydVar.j.get(str).booleanValue() ? null : lVar);
                try {
                    pVarD.X1(str, new f7(g7Var), g7Var.f4712b == null ? null : new e7(g7Var));
                } catch (RemoteException e6) {
                    c.w1("Failed to add custom template ad listener", e6);
                }
            }
        }
        gs2 gs2Var = gs2.f4851a;
        try {
            dVar2 = new d(context, pVarD.c(), gs2Var);
        } catch (RemoteException e7) {
            c.p1("Failed to build AdLoader.", e7);
            dVar2 = new d(context, new s1(new t1()), gs2Var);
        }
        this.zzc = dVar2;
        dVar2.a(zzb(context, oVar, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        a aVar = this.zzb;
        if (aVar != null) {
            aVar.d(null);
        }
    }

    @RecentlyNonNull
    public abstract Bundle zza(@RecentlyNonNull Bundle bundle, @RecentlyNonNull Bundle bundle2);

    public final c.d.b.a.a.e zzb(Context context, e eVar, Bundle bundle, Bundle bundle2) {
        c.d.b.a.a.e.a aVar = new c.d.b.a.a.e.a();
        Date dateB = eVar.b();
        if (dateB != null) {
            aVar.f2965a.g = dateB;
        }
        int iG = eVar.g();
        if (iG != 0) {
            aVar.f2965a.i = iG;
        }
        Set<String> setD = eVar.d();
        if (setD != null) {
            Iterator<String> it = setD.iterator();
            while (it.hasNext()) {
                aVar.f2965a.f4676a.add(it.next());
            }
        }
        Location locationF = eVar.f();
        if (locationF != null) {
            aVar.f2965a.j = locationF;
        }
        if (eVar.c()) {
            im imVar = ct2.j.f3976a;
            aVar.f2965a.f4679d.add(im.l(context));
        }
        if (eVar.e() != -1) {
            aVar.f2965a.k = eVar.e() != 1 ? 0 : 1;
        }
        aVar.f2965a.l = eVar.a();
        Bundle bundleZza = zza(bundle, bundle2);
        aVar.f2965a.f4677b.putBundle(AdMobAdapter.class.getName(), bundleZza);
        if (AdMobAdapter.class.equals(AdMobAdapter.class) && bundleZza.getBoolean("_emulatorLiveAds")) {
            aVar.f2965a.f4679d.remove("B3EEABB8EE11C2BE770B684D95219ECB");
        }
        return new c.d.b.a.a.e(aVar);
    }
}
