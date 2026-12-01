package c.d.b.a.e.a;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.internal.ads.zzbhw;
import com.google.android.gms.internal.ads.zzbhx;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class vd extends zc {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public wd f7897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public vi f7898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c.d.b.a.c.a f7899e;
    public final String f = "";

    public vd(c.d.b.a.a.x.a aVar) {
        this.f7896b = aVar;
    }

    public vd(c.d.b.a.a.x.f fVar) {
        this.f7896b = fVar;
    }

    public static final boolean F3(ds2 ds2Var) {
        if (ds2Var.g) {
            return true;
        }
        im imVar = ct2.j.f3976a;
        return im.e();
    }

    @Override // c.d.b.a.e.a.ad
    public final jd B() {
        return null;
    }

    @Override // c.d.b.a.e.a.ad
    public final a1 C() {
        Object obj = this.f7896b;
        if (obj instanceof c.d.b.a.a.x.u) {
            try {
                return ((c.d.b.a.a.x.u) obj).getVideoController();
            } catch (Throwable th) {
                b.v.c.p1("", th);
            }
        }
        return null;
    }

    public final Bundle D3(String str, ds2 ds2Var, String str2) throws RemoteException {
        String strValueOf = String.valueOf(str);
        b.v.c.h1(strValueOf.length() != 0 ? "Server parameters: ".concat(strValueOf) : new String("Server parameters: "));
        try {
            Bundle bundle = new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle2 = new Bundle();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    bundle2.putString(next, jSONObject.getString(next));
                }
                bundle = bundle2;
            }
            if (this.f7896b instanceof AdMobAdapter) {
                bundle.putString("adJson", str2);
                if (ds2Var != null) {
                    bundle.putInt("tagForChildDirectedTreatment", ds2Var.h);
                }
            }
            bundle.remove("max_ad_content_rating");
            return bundle;
        } catch (Throwable th) {
            throw c.a.a.a.a.m("", th);
        }
    }

    public final Bundle E3(ds2 ds2Var) {
        Bundle bundle;
        Bundle bundle2 = ds2Var.n;
        return (bundle2 == null || (bundle = bundle2.getBundle(this.f7896b.getClass().getName())) == null) ? new Bundle() : bundle;
    }

    @Override // c.d.b.a.e.a.ad
    public final gd F() {
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    @Override // c.d.b.a.e.a.ad
    public final void G0(c.d.b.a.c.a aVar, p9 p9Var, List<t9> list) throws RemoteException {
        byte b2;
        c.d.b.a.a.b bVar;
        if (!(this.f7896b instanceof c.d.b.a.a.x.a)) {
            throw new RemoteException();
        }
        qd qdVar = new qd(p9Var);
        ArrayList arrayList = new ArrayList();
        for (t9 t9Var : list) {
            switch (t9Var.f7431b) {
                case "banner":
                    b2 = 0;
                    break;
                case "native":
                    b2 = 4;
                    break;
                case "rewarded":
                    b2 = 2;
                    break;
                case "interstitial":
                    b2 = 1;
                    break;
                case "rewarded_interstitial":
                    b2 = 3;
                    break;
                default:
                    b2 = -1;
                    break;
            }
            if (b2 == 0) {
                bVar = c.d.b.a.a.b.BANNER;
            } else if (b2 == 1) {
                bVar = c.d.b.a.a.b.INTERSTITIAL;
            } else if (b2 == 2) {
                bVar = c.d.b.a.a.b.REWARDED;
            } else if (b2 != 3) {
                bVar = b2 != 4 ? null : c.d.b.a.a.b.NATIVE;
            } else {
                bVar = c.d.b.a.a.b.REWARDED_INTERSTITIAL;
            }
            if (bVar != null) {
                arrayList.add(new c.d.b.a.a.x.i(bVar, t9Var.f7432c));
            }
        }
        ((c.d.b.a.a.x.a) this.f7896b).initialize((Context) c.d.b.a.c.b.J1(aVar), qdVar, arrayList);
    }

    @Override // c.d.b.a.e.a.ad
    public final void I0(c.d.b.a.c.a aVar, hs2 hs2Var, ds2 ds2Var, String str, String str2, ed edVar) throws JSONException, RemoteException {
        c.d.b.a.a.f fVar;
        String string;
        String string2;
        Object obj = this.f7896b;
        if (!(obj instanceof MediationBannerAdapter) && !(obj instanceof c.d.b.a.a.x.a)) {
            String canonicalName = MediationBannerAdapter.class.getCanonicalName();
            String canonicalName2 = c.d.b.a.a.x.a.class.getCanonicalName();
            String canonicalName3 = this.f7896b.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(c.a.a.a.a.b(String.valueOf(canonicalName).length(), 26, String.valueOf(canonicalName2).length(), String.valueOf(canonicalName3).length()));
            c.a.a.a.a.k(sb, canonicalName, " or ", canonicalName2, " #009 Class mismatch: ");
            sb.append(canonicalName3);
            b.v.c.t1(sb.toString());
            throw new RemoteException();
        }
        b.v.c.h1("Requesting banner ad from adapter.");
        if (hs2Var.o) {
            int i = hs2Var.f;
            int i2 = hs2Var.f5074c;
            c.d.b.a.a.f fVar2 = new c.d.b.a.a.f(i, i2);
            fVar2.f2969d = true;
            fVar2.f2970e = i2;
            fVar = fVar2;
        } else {
            fVar = new c.d.b.a.a.f(hs2Var.f, hs2Var.f5074c, hs2Var.f5073b);
        }
        Object obj2 = this.f7896b;
        if (!(obj2 instanceof MediationBannerAdapter)) {
            if (obj2 instanceof c.d.b.a.a.x.a) {
                try {
                    c.d.b.a.a.x.a aVar2 = (c.d.b.a.a.x.a) obj2;
                    rd rdVar = new rd(this, edVar);
                    Context context = (Context) c.d.b.a.c.b.J1(aVar);
                    Bundle bundleD3 = D3(str, ds2Var, str2);
                    Bundle bundleE3 = E3(ds2Var);
                    boolean zF3 = F3(ds2Var);
                    Location location = ds2Var.l;
                    int i3 = ds2Var.h;
                    int i4 = ds2Var.u;
                    try {
                        string2 = new JSONObject(str).getString("max_ad_content_rating");
                    } catch (JSONException unused) {
                        string2 = ds2Var.v;
                    }
                    aVar2.loadBannerAd(new c.d.b.a.a.x.g(context, "", bundleD3, bundleE3, zF3, location, i3, i4, string2, fVar, this.f), rdVar);
                    return;
                } catch (Throwable th) {
                    throw c.a.a.a.a.m("", th);
                }
            }
            return;
        }
        try {
            MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) obj2;
            List<String> list = ds2Var.f;
            HashSet hashSet = list != null ? new HashSet(list) : null;
            long j = ds2Var.f4173c;
            Date date = j == -1 ? null : new Date(j);
            int i5 = ds2Var.f4175e;
            Location location2 = ds2Var.l;
            boolean zF4 = F3(ds2Var);
            int i6 = ds2Var.h;
            boolean z = ds2Var.s;
            try {
                string = new JSONObject(str).getString("max_ad_content_rating");
            } catch (JSONException unused2) {
                string = ds2Var.v;
            }
            od odVar = new od(date, i5, hashSet, location2, zF4, i6, z, string);
            Bundle bundle = ds2Var.n;
            mediationBannerAdapter.requestBannerAd((Context) c.d.b.a.c.b.J1(aVar), new wd(edVar), D3(str, ds2Var, str2), fVar, odVar, bundle != null ? bundle.getBundle(mediationBannerAdapter.getClass().getName()) : null);
        } catch (Throwable th2) {
            throw c.a.a.a.a.m("", th2);
        }
    }

    @Override // c.d.b.a.e.a.ad
    public final gf J() {
        Object obj = this.f7896b;
        if (!(obj instanceof c.d.b.a.a.x.a)) {
            return null;
        }
        ((c.d.b.a.a.x.a) obj).getVersionInfo();
        throw null;
    }

    @Override // c.d.b.a.e.a.ad
    public final void K1(c.d.b.a.c.a aVar, ds2 ds2Var, String str, vi viVar, String str2) throws RemoteException {
        Object obj = this.f7896b;
        if (obj instanceof c.d.b.a.a.x.a) {
            this.f7899e = aVar;
            this.f7898d = viVar;
            viVar.V(new c.d.b.a.c.b(obj));
            return;
        }
        String canonicalName = c.d.b.a.a.x.a.class.getCanonicalName();
        String canonicalName2 = this.f7896b.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        b.v.c.t1(sb.toString());
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.ad
    public final void L1(c.d.b.a.c.a aVar) throws RemoteException {
        Object obj = this.f7896b;
        if ((obj instanceof c.d.b.a.a.x.a) || (obj instanceof MediationInterstitialAdapter)) {
            if (obj instanceof MediationInterstitialAdapter) {
                f();
                return;
            } else {
                b.v.c.h1("Show interstitial ad from adapter.");
                b.v.c.n1("Can not show null mediation interstitial ad.");
                throw new RemoteException();
            }
        }
        String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
        String canonicalName2 = c.d.b.a.a.x.a.class.getCanonicalName();
        String canonicalName3 = this.f7896b.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(c.a.a.a.a.b(String.valueOf(canonicalName).length(), 26, String.valueOf(canonicalName2).length(), String.valueOf(canonicalName3).length()));
        c.a.a.a.a.k(sb, canonicalName, " or ", canonicalName2, " #009 Class mismatch: ");
        sb.append(canonicalName3);
        b.v.c.t1(sb.toString());
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.ad
    public final void N1(c.d.b.a.c.a aVar, ds2 ds2Var, String str, ed edVar) throws RemoteException {
        if (!(this.f7896b instanceof c.d.b.a.a.x.a)) {
            String canonicalName = c.d.b.a.a.x.a.class.getCanonicalName();
            String canonicalName2 = this.f7896b.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb.append(canonicalName);
            sb.append(" #009 Class mismatch: ");
            sb.append(canonicalName2);
            b.v.c.t1(sb.toString());
            throw new RemoteException();
        }
        b.v.c.h1("Requesting rewarded ad from adapter.");
        try {
            c.d.b.a.a.x.a aVar2 = (c.d.b.a.a.x.a) this.f7896b;
            ud udVar = new ud(this, edVar);
            Context context = (Context) c.d.b.a.c.b.J1(aVar);
            Bundle bundleD3 = D3(str, ds2Var, null);
            Bundle bundleE3 = E3(ds2Var);
            boolean zF3 = F3(ds2Var);
            Location location = ds2Var.l;
            int i = ds2Var.h;
            int i2 = ds2Var.u;
            String string = ds2Var.v;
            try {
                string = new JSONObject(str).getString("max_ad_content_rating");
            } catch (JSONException unused) {
            }
            aVar2.loadRewardedAd(new c.d.b.a.a.x.n(context, "", bundleD3, bundleE3, zF3, location, i, i2, string, ""), udVar);
        } catch (Exception e2) {
            b.v.c.p1("", e2);
            throw new RemoteException();
        }
    }

    @Override // c.d.b.a.e.a.ad
    public final boolean P() {
        return false;
    }

    @Override // c.d.b.a.e.a.ad
    public final void Q1(c.d.b.a.c.a aVar, hs2 hs2Var, ds2 ds2Var, String str, ed edVar) throws JSONException, RemoteException {
        I0(aVar, hs2Var, ds2Var, str, null, edVar);
    }

    @Override // c.d.b.a.e.a.ad
    public final void R(c.d.b.a.c.a aVar) {
        Context context = (Context) c.d.b.a.c.b.J1(aVar);
        Object obj = this.f7896b;
        if (obj instanceof c.d.b.a.a.x.p) {
            ((c.d.b.a.a.x.p) obj).a(context);
        }
    }

    @Override // c.d.b.a.e.a.ad
    public final void R0(c.d.b.a.c.a aVar, vi viVar, List<String> list) throws RemoteException {
        b.v.c.t1("Could not initialize rewarded video adapter.");
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.ad
    public final void S2(c.d.b.a.c.a aVar, ds2 ds2Var, String str, String str2, ed edVar, b5 b5Var, List<String> list) throws JSONException, RemoteException {
        String string;
        String string2;
        Object obj = this.f7896b;
        if (!(obj instanceof MediationNativeAdapter) && !(obj instanceof c.d.b.a.a.x.a)) {
            String canonicalName = MediationNativeAdapter.class.getCanonicalName();
            String canonicalName2 = c.d.b.a.a.x.a.class.getCanonicalName();
            String canonicalName3 = this.f7896b.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(c.a.a.a.a.b(String.valueOf(canonicalName).length(), 26, String.valueOf(canonicalName2).length(), String.valueOf(canonicalName3).length()));
            c.a.a.a.a.k(sb, canonicalName, " or ", canonicalName2, " #009 Class mismatch: ");
            sb.append(canonicalName3);
            b.v.c.t1(sb.toString());
            throw new RemoteException();
        }
        b.v.c.h1("Requesting native ad from adapter.");
        Object obj2 = this.f7896b;
        if (!(obj2 instanceof MediationNativeAdapter)) {
            if (obj2 instanceof c.d.b.a.a.x.a) {
                try {
                    c.d.b.a.a.x.a aVar2 = (c.d.b.a.a.x.a) obj2;
                    td tdVar = new td(this, edVar);
                    Context context = (Context) c.d.b.a.c.b.J1(aVar);
                    Bundle bundleD3 = D3(str, ds2Var, str2);
                    Bundle bundleE3 = E3(ds2Var);
                    boolean zF3 = F3(ds2Var);
                    Location location = ds2Var.l;
                    int i = ds2Var.h;
                    int i2 = ds2Var.u;
                    try {
                        string2 = new JSONObject(str).getString("max_ad_content_rating");
                    } catch (JSONException unused) {
                        string2 = ds2Var.v;
                    }
                    aVar2.loadNativeAd(new c.d.b.a.a.x.l(context, "", bundleD3, bundleE3, zF3, location, i, i2, string2, this.f, b5Var), tdVar);
                    return;
                } catch (Throwable th) {
                    throw c.a.a.a.a.m("", th);
                }
            }
            return;
        }
        try {
            MediationNativeAdapter mediationNativeAdapter = (MediationNativeAdapter) obj2;
            List<String> list2 = ds2Var.f;
            HashSet hashSet = list2 != null ? new HashSet(list2) : null;
            long j = ds2Var.f4173c;
            Date date = j == -1 ? null : new Date(j);
            int i3 = ds2Var.f4175e;
            Location location2 = ds2Var.l;
            boolean zF4 = F3(ds2Var);
            int i4 = ds2Var.h;
            boolean z = ds2Var.s;
            try {
                string = new JSONObject(str).getString("max_ad_content_rating");
            } catch (JSONException unused2) {
                string = ds2Var.v;
            }
            yd ydVar = new yd(date, i3, hashSet, location2, zF4, i4, b5Var, list, z, string);
            Bundle bundle = ds2Var.n;
            Bundle bundle2 = bundle != null ? bundle.getBundle(mediationNativeAdapter.getClass().getName()) : null;
            this.f7897c = new wd(edVar);
            mediationNativeAdapter.requestNativeAd((Context) c.d.b.a.c.b.J1(aVar), this.f7897c, D3(str, ds2Var, str2), ydVar, bundle2);
        } catch (Throwable th2) {
            throw c.a.a.a.a.m("", th2);
        }
    }

    @Override // c.d.b.a.e.a.ad
    public final void Y2(c.d.b.a.c.a aVar, ds2 ds2Var, String str, ed edVar) throws RemoteException {
        if (!(this.f7896b instanceof c.d.b.a.a.x.a)) {
            String canonicalName = c.d.b.a.a.x.a.class.getCanonicalName();
            String canonicalName2 = this.f7896b.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb.append(canonicalName);
            sb.append(" #009 Class mismatch: ");
            sb.append(canonicalName2);
            b.v.c.t1(sb.toString());
            throw new RemoteException();
        }
        b.v.c.h1("Requesting rewarded interstitial ad from adapter.");
        try {
            c.d.b.a.a.x.a aVar2 = (c.d.b.a.a.x.a) this.f7896b;
            ud udVar = new ud(this, edVar);
            Context context = (Context) c.d.b.a.c.b.J1(aVar);
            Bundle bundleD3 = D3(str, ds2Var, null);
            Bundle bundleE3 = E3(ds2Var);
            boolean zF3 = F3(ds2Var);
            Location location = ds2Var.l;
            int i = ds2Var.h;
            int i2 = ds2Var.u;
            String string = ds2Var.v;
            try {
                string = new JSONObject(str).getString("max_ad_content_rating");
            } catch (JSONException unused) {
            }
            aVar2.loadRewardedInterstitialAd(new c.d.b.a.a.x.n(context, "", bundleD3, bundleE3, zF3, location, i, i2, string, ""), udVar);
        } catch (Exception e2) {
            b.v.c.p1("", e2);
            throw new RemoteException();
        }
    }

    @Override // c.d.b.a.e.a.ad
    public final md a2() {
        c.d.a.d.h hVar;
        Object obj = this.f7896b;
        if (!(obj instanceof MediationNativeAdapter)) {
            boolean z = obj instanceof c.d.b.a.a.x.a;
            return null;
        }
        wd wdVar = this.f7897c;
        if (wdVar == null || (hVar = wdVar.f8127b) == null) {
            return null;
        }
        return new ee(hVar);
    }

    @Override // c.d.b.a.e.a.ad
    public final c.d.b.a.c.a d() throws RemoteException {
        Object obj = this.f7896b;
        if (obj instanceof MediationBannerAdapter) {
            try {
                return new c.d.b.a.c.b(((MediationBannerAdapter) obj).getBannerView());
            } catch (Throwable th) {
                throw c.a.a.a.a.m("", th);
            }
        }
        if (obj instanceof c.d.b.a.a.x.a) {
            return new c.d.b.a.c.b(null);
        }
        String canonicalName = MediationBannerAdapter.class.getCanonicalName();
        String canonicalName2 = c.d.b.a.a.x.a.class.getCanonicalName();
        String canonicalName3 = this.f7896b.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(c.a.a.a.a.b(String.valueOf(canonicalName).length(), 26, String.valueOf(canonicalName2).length(), String.valueOf(canonicalName3).length()));
        c.a.a.a.a.k(sb, canonicalName, " or ", canonicalName2, " #009 Class mismatch: ");
        sb.append(canonicalName3);
        b.v.c.t1(sb.toString());
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.ad
    public final void d2(ds2 ds2Var, String str, String str2) throws RemoteException {
        Object obj = this.f7896b;
        if (obj instanceof c.d.b.a.a.x.a) {
            N1(this.f7899e, ds2Var, str, new xd((c.d.b.a.a.x.a) obj, this.f7898d));
            return;
        }
        String canonicalName = c.d.b.a.a.x.a.class.getCanonicalName();
        String canonicalName2 = this.f7896b.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        b.v.c.t1(sb.toString());
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.ad
    public final void f() throws RemoteException {
        if (this.f7896b instanceof MediationInterstitialAdapter) {
            b.v.c.h1("Showing interstitial from adapter.");
            try {
                ((MediationInterstitialAdapter) this.f7896b).showInterstitial();
                return;
            } catch (Throwable th) {
                throw c.a.a.a.a.m("", th);
            }
        }
        String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
        String canonicalName2 = this.f7896b.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        b.v.c.t1(sb.toString());
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.ad
    public final id g0() {
        return null;
    }

    @Override // c.d.b.a.e.a.ad
    public final void i() throws RemoteException {
        Object obj = this.f7896b;
        if (obj instanceof c.d.b.a.a.x.f) {
            try {
                ((c.d.b.a.a.x.f) obj).onDestroy();
            } catch (Throwable th) {
                throw c.a.a.a.a.m("", th);
            }
        }
    }

    @Override // c.d.b.a.e.a.ad
    public final gf j0() {
        Object obj = this.f7896b;
        if (!(obj instanceof c.d.b.a.a.x.a)) {
            return null;
        }
        ((c.d.b.a.a.x.a) obj).getSDKVersionInfo();
        throw null;
    }

    @Override // c.d.b.a.e.a.ad
    public final void k() throws RemoteException {
        Object obj = this.f7896b;
        if (obj instanceof c.d.b.a.a.x.f) {
            try {
                ((c.d.b.a.a.x.f) obj).onPause();
            } catch (Throwable th) {
                throw c.a.a.a.a.m("", th);
            }
        }
    }

    @Override // c.d.b.a.e.a.ad
    public final void k0(boolean z) {
        Object obj = this.f7896b;
        if (obj instanceof c.d.b.a.a.x.q) {
            try {
                ((c.d.b.a.a.x.q) obj).onImmersiveModeUpdated(z);
                return;
            } catch (Throwable th) {
                b.v.c.p1("", th);
                return;
            }
        }
        String canonicalName = c.d.b.a.a.x.q.class.getCanonicalName();
        String canonicalName2 = this.f7896b.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        b.v.c.h1(sb.toString());
    }

    @Override // c.d.b.a.e.a.ad
    public final void k3(c.d.b.a.c.a aVar) throws RemoteException {
        if (this.f7896b instanceof c.d.b.a.a.x.a) {
            b.v.c.h1("Show rewarded ad from adapter.");
            b.v.c.n1("Can not show null mediation rewarded ad.");
            throw new RemoteException();
        }
        String canonicalName = c.d.b.a.a.x.a.class.getCanonicalName();
        String canonicalName2 = this.f7896b.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        b.v.c.t1(sb.toString());
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.ad
    public final boolean l() throws RemoteException {
        if (this.f7896b instanceof c.d.b.a.a.x.a) {
            return this.f7898d != null;
        }
        String canonicalName = c.d.b.a.a.x.a.class.getCanonicalName();
        String canonicalName2 = this.f7896b.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        b.v.c.t1(sb.toString());
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.ad
    public final void m() throws RemoteException {
        Object obj = this.f7896b;
        if (obj instanceof c.d.b.a.a.x.f) {
            try {
                ((c.d.b.a.a.x.f) obj).onResume();
            } catch (Throwable th) {
                throw c.a.a.a.a.m("", th);
            }
        }
    }

    @Override // c.d.b.a.e.a.ad
    public final void m1(c.d.b.a.c.a aVar, ds2 ds2Var, String str, String str2, ed edVar) throws JSONException, RemoteException {
        String string;
        String string2;
        Object obj = this.f7896b;
        if (!(obj instanceof MediationInterstitialAdapter) && !(obj instanceof c.d.b.a.a.x.a)) {
            String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
            String canonicalName2 = c.d.b.a.a.x.a.class.getCanonicalName();
            String canonicalName3 = this.f7896b.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(c.a.a.a.a.b(String.valueOf(canonicalName).length(), 26, String.valueOf(canonicalName2).length(), String.valueOf(canonicalName3).length()));
            c.a.a.a.a.k(sb, canonicalName, " or ", canonicalName2, " #009 Class mismatch: ");
            sb.append(canonicalName3);
            b.v.c.t1(sb.toString());
            throw new RemoteException();
        }
        b.v.c.h1("Requesting interstitial ad from adapter.");
        Object obj2 = this.f7896b;
        if (!(obj2 instanceof MediationInterstitialAdapter)) {
            if (obj2 instanceof c.d.b.a.a.x.a) {
                try {
                    c.d.b.a.a.x.a aVar2 = (c.d.b.a.a.x.a) obj2;
                    sd sdVar = new sd(this, edVar);
                    Context context = (Context) c.d.b.a.c.b.J1(aVar);
                    Bundle bundleD3 = D3(str, ds2Var, str2);
                    Bundle bundleE3 = E3(ds2Var);
                    boolean zF3 = F3(ds2Var);
                    Location location = ds2Var.l;
                    int i = ds2Var.h;
                    int i2 = ds2Var.u;
                    try {
                        string2 = new JSONObject(str).getString("max_ad_content_rating");
                    } catch (JSONException unused) {
                        string2 = ds2Var.v;
                    }
                    aVar2.loadInterstitialAd(new c.d.b.a.a.x.j(context, "", bundleD3, bundleE3, zF3, location, i, i2, string2, this.f), sdVar);
                    return;
                } catch (Throwable th) {
                    throw c.a.a.a.a.m("", th);
                }
            }
            return;
        }
        try {
            MediationInterstitialAdapter mediationInterstitialAdapter = (MediationInterstitialAdapter) obj2;
            List<String> list = ds2Var.f;
            HashSet hashSet = list != null ? new HashSet(list) : null;
            long j = ds2Var.f4173c;
            Date date = j == -1 ? null : new Date(j);
            int i3 = ds2Var.f4175e;
            Location location2 = ds2Var.l;
            boolean zF4 = F3(ds2Var);
            int i4 = ds2Var.h;
            boolean z = ds2Var.s;
            try {
                string = new JSONObject(str).getString("max_ad_content_rating");
            } catch (JSONException unused2) {
                string = ds2Var.v;
            }
            od odVar = new od(date, i3, hashSet, location2, zF4, i4, z, string);
            Bundle bundle = ds2Var.n;
            mediationInterstitialAdapter.requestInterstitialAd((Context) c.d.b.a.c.b.J1(aVar), new wd(edVar), D3(str, ds2Var, str2), odVar, bundle != null ? bundle.getBundle(mediationInterstitialAdapter.getClass().getName()) : null);
        } catch (Throwable th2) {
            throw c.a.a.a.a.m("", th2);
        }
    }

    @Override // c.d.b.a.e.a.ad
    public final void n() throws RemoteException {
        if (this.f7896b instanceof c.d.b.a.a.x.a) {
            b.v.c.n1("Can not show null mediated rewarded ad.");
            throw new RemoteException();
        }
        String canonicalName = c.d.b.a.a.x.a.class.getCanonicalName();
        String canonicalName2 = this.f7896b.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        b.v.c.t1(sb.toString());
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.ad
    public final Bundle o() {
        Object obj = this.f7896b;
        if (obj instanceof zzbhx) {
            return ((zzbhx) obj).getInterstitialAdapterInfo();
        }
        String canonicalName = zzbhx.class.getCanonicalName();
        String canonicalName2 = this.f7896b.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        b.v.c.t1(sb.toString());
        return new Bundle();
    }

    @Override // c.d.b.a.e.a.ad
    public final Bundle q() {
        return new Bundle();
    }

    @Override // c.d.b.a.e.a.ad
    public final Bundle r() {
        Object obj = this.f7896b;
        if (obj instanceof zzbhw) {
            return ((zzbhw) obj).zza();
        }
        String canonicalName = zzbhw.class.getCanonicalName();
        String canonicalName2 = this.f7896b.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        b.v.c.t1(sb.toString());
        return new Bundle();
    }

    @Override // c.d.b.a.e.a.ad
    public final void t1(c.d.b.a.c.a aVar, ds2 ds2Var, String str, ed edVar) throws JSONException, RemoteException {
        m1(aVar, ds2Var, str, null, edVar);
    }

    @Override // c.d.b.a.e.a.ad
    public final void u2(c.d.b.a.c.a aVar, hs2 hs2Var, ds2 ds2Var, String str, String str2, ed edVar) throws RemoteException {
        if (!(this.f7896b instanceof c.d.b.a.a.x.a)) {
            String canonicalName = c.d.b.a.a.x.a.class.getCanonicalName();
            String canonicalName2 = this.f7896b.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb.append(canonicalName);
            sb.append(" #009 Class mismatch: ");
            sb.append(canonicalName2);
            b.v.c.t1(sb.toString());
            throw new RemoteException();
        }
        b.v.c.h1("Requesting interscroller ad from adapter.");
        try {
            c.d.b.a.a.x.a aVar2 = (c.d.b.a.a.x.a) this.f7896b;
            pd pdVar = new pd(this, edVar, aVar2);
            Context context = (Context) c.d.b.a.c.b.J1(aVar);
            Bundle bundleD3 = D3(str, ds2Var, str2);
            Bundle bundleE3 = E3(ds2Var);
            boolean zF3 = F3(ds2Var);
            Location location = ds2Var.l;
            int i = ds2Var.h;
            int i2 = ds2Var.u;
            String string = ds2Var.v;
            try {
                string = new JSONObject(str).getString("max_ad_content_rating");
            } catch (JSONException unused) {
            }
            int i3 = hs2Var.f;
            int i4 = hs2Var.f5074c;
            c.d.b.a.a.f fVar = new c.d.b.a.a.f(i3, i4);
            fVar.f = true;
            fVar.g = i4;
            aVar2.loadInterscrollerAd(new c.d.b.a.a.x.g(context, "", bundleD3, bundleE3, zF3, location, i, i2, string, fVar, ""), pdVar);
        } catch (Exception e2) {
            b.v.c.p1("", e2);
            throw new RemoteException();
        }
    }

    @Override // c.d.b.a.e.a.ad
    public final z5 v() {
        wd wdVar = this.f7897c;
        if (wdVar == null) {
            return null;
        }
        c.d.b.a.a.t.e eVar = wdVar.f8128c;
        if (eVar instanceof b6) {
            return ((b6) eVar).f3641a;
        }
        return null;
    }

    @Override // c.d.b.a.e.a.ad
    public final void y3(ds2 ds2Var, String str) throws RemoteException {
        d2(ds2Var, str, null);
    }
}
