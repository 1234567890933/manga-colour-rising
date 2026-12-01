package c.d.b.a.e.a;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ff extends te {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RtbAdapter f4536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4537d = "";

    public ff(RtbAdapter rtbAdapter) {
        this.f4536c = rtbAdapter;
    }

    public static final Bundle E3(String str) throws RemoteException {
        String strValueOf = String.valueOf(str);
        b.v.c.t1(strValueOf.length() != 0 ? "Server parameters: ".concat(strValueOf) : new String("Server parameters: "));
        try {
            Bundle bundle = new Bundle();
            if (str == null) {
                return bundle;
            }
            JSONObject jSONObject = new JSONObject(str);
            Bundle bundle2 = new Bundle();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle2.putString(next, jSONObject.getString(next));
            }
            return bundle2;
        } catch (JSONException e2) {
            b.v.c.p1("", e2);
            throw new RemoteException();
        }
    }

    public static final boolean F3(ds2 ds2Var) {
        if (ds2Var.g) {
            return true;
        }
        im imVar = ct2.j.f3976a;
        return im.e();
    }

    @Override // c.d.b.a.e.a.ue
    public final boolean B2(c.d.b.a.c.a aVar) {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    @Override // c.d.b.a.e.a.ue
    public final void C2(c.d.b.a.c.a aVar, String str, Bundle bundle, Bundle bundle2, hs2 hs2Var, xe xeVar) {
        byte b2;
        c.d.b.a.a.b bVar;
        try {
            df dfVar = new df(xeVar);
            RtbAdapter rtbAdapter = this.f4536c;
            switch (str) {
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
            } else if (b2 == 3) {
                bVar = c.d.b.a.a.b.REWARDED_INTERSTITIAL;
            } else {
                if (b2 != 4) {
                    throw new IllegalArgumentException("Internal Error");
                }
                bVar = c.d.b.a.a.b.NATIVE;
            }
            c.d.b.a.a.x.i iVar = new c.d.b.a.a.x.i(bVar, bundle2);
            ArrayList arrayList = new ArrayList();
            arrayList.add(iVar);
            rtbAdapter.collectSignals(new c.d.b.a.a.x.t.a((Context) c.d.b.a.c.b.J1(aVar), arrayList, bundle, new c.d.b.a.a.f(hs2Var.f, hs2Var.f5074c, hs2Var.f5073b)), dfVar);
        } catch (Throwable th) {
            throw c.a.a.a.a.m("Error generating signals for RTB", th);
        }
    }

    @Override // c.d.b.a.e.a.ue
    public final void D0(String str, String str2, ds2 ds2Var, c.d.b.a.c.a aVar, ke keVar, ed edVar) {
        try {
            bf bfVar = new bf(this, keVar, edVar);
            RtbAdapter rtbAdapter = this.f4536c;
            Context context = (Context) c.d.b.a.c.b.J1(aVar);
            Bundle bundleE3 = E3(str2);
            Bundle bundleD3 = D3(ds2Var);
            boolean zF3 = F3(ds2Var);
            Location location = ds2Var.l;
            int i = ds2Var.h;
            int i2 = ds2Var.u;
            String string = ds2Var.v;
            try {
                string = new JSONObject(str2).getString("max_ad_content_rating");
            } catch (JSONException unused) {
            }
            rtbAdapter.loadRtbInterstitialAd(new c.d.b.a.a.x.j(context, str, bundleE3, bundleD3, zF3, location, i, i2, string, this.f4537d), bfVar);
        } catch (Throwable th) {
            throw c.a.a.a.a.m("Adapter failed to render interstitial ad.", th);
        }
    }

    public final Bundle D3(ds2 ds2Var) {
        Bundle bundle;
        Bundle bundle2 = ds2Var.n;
        return (bundle2 == null || (bundle = bundle2.getBundle(this.f4536c.getClass().getName())) == null) ? new Bundle() : bundle;
    }

    @Override // c.d.b.a.e.a.ue
    public final void E0(String str, String str2, ds2 ds2Var, c.d.b.a.c.a aVar, he heVar, ed edVar, hs2 hs2Var) {
        try {
            ze zeVar = new ze(heVar, edVar);
            RtbAdapter rtbAdapter = this.f4536c;
            Context context = (Context) c.d.b.a.c.b.J1(aVar);
            Bundle bundleE3 = E3(str2);
            Bundle bundleD3 = D3(ds2Var);
            boolean zF3 = F3(ds2Var);
            Location location = ds2Var.l;
            int i = ds2Var.h;
            int i2 = ds2Var.u;
            String string = ds2Var.v;
            try {
                string = new JSONObject(str2).getString("max_ad_content_rating");
            } catch (JSONException unused) {
            }
            rtbAdapter.loadRtbBannerAd(new c.d.b.a.a.x.g(context, str, bundleE3, bundleD3, zF3, location, i, i2, string, new c.d.b.a.a.f(hs2Var.f, hs2Var.f5074c, hs2Var.f5073b), this.f4537d), zeVar);
        } catch (Throwable th) {
            throw c.a.a.a.a.m("Adapter failed to render banner ad.", th);
        }
    }

    @Override // c.d.b.a.e.a.ue
    public final void E1(String str, String str2, ds2 ds2Var, c.d.b.a.c.a aVar, ne neVar, ed edVar, b5 b5Var) {
        try {
            cf cfVar = new cf(neVar, edVar);
            RtbAdapter rtbAdapter = this.f4536c;
            Context context = (Context) c.d.b.a.c.b.J1(aVar);
            Bundle bundleE3 = E3(str2);
            Bundle bundleD3 = D3(ds2Var);
            boolean zF3 = F3(ds2Var);
            Location location = ds2Var.l;
            int i = ds2Var.h;
            int i2 = ds2Var.u;
            String string = ds2Var.v;
            try {
                string = new JSONObject(str2).getString("max_ad_content_rating");
            } catch (JSONException unused) {
            }
            rtbAdapter.loadRtbNativeAd(new c.d.b.a.a.x.l(context, str, bundleE3, bundleD3, zF3, location, i, i2, string, this.f4537d, b5Var), cfVar);
        } catch (Throwable th) {
            throw c.a.a.a.a.m("Adapter failed to render native ad.", th);
        }
    }

    @Override // c.d.b.a.e.a.ue
    public final boolean P0(c.d.b.a.c.a aVar) {
        return false;
    }

    @Override // c.d.b.a.e.a.ue
    public final void U(String str) {
        this.f4537d = str;
    }

    @Override // c.d.b.a.e.a.ue
    public final void b1(String str, String str2, ds2 ds2Var, c.d.b.a.c.a aVar, he heVar, ed edVar, hs2 hs2Var) {
        try {
            af afVar = new af(heVar, edVar);
            RtbAdapter rtbAdapter = this.f4536c;
            Context context = (Context) c.d.b.a.c.b.J1(aVar);
            Bundle bundleE3 = E3(str2);
            Bundle bundleD3 = D3(ds2Var);
            boolean zF3 = F3(ds2Var);
            Location location = ds2Var.l;
            int i = ds2Var.h;
            int i2 = ds2Var.u;
            String string = ds2Var.v;
            try {
                string = new JSONObject(str2).getString("max_ad_content_rating");
            } catch (JSONException unused) {
            }
            rtbAdapter.loadRtbInterscrollerAd(new c.d.b.a.a.x.g(context, str, bundleE3, bundleD3, zF3, location, i, i2, string, new c.d.b.a.a.f(hs2Var.f, hs2Var.f5074c, hs2Var.f5073b), this.f4537d), afVar);
        } catch (Throwable th) {
            throw c.a.a.a.a.m("Adapter failed to render interscroller ad.", th);
        }
    }

    @Override // c.d.b.a.e.a.ue
    public final gf d() {
        this.f4536c.getVersionInfo();
        throw null;
    }

    @Override // c.d.b.a.e.a.ue
    public final a1 f() {
        Object obj = this.f4536c;
        if (obj instanceof c.d.b.a.a.x.u) {
            try {
                return ((c.d.b.a.a.x.u) obj).getVideoController();
            } catch (Throwable th) {
                b.v.c.p1("", th);
            }
        }
        return null;
    }

    @Override // c.d.b.a.e.a.ue
    public final gf g() {
        this.f4536c.getSDKVersionInfo();
        throw null;
    }

    @Override // c.d.b.a.e.a.ue
    public final void m2(String str, String str2, ds2 ds2Var, c.d.b.a.c.a aVar, re reVar, ed edVar) {
        try {
            ef efVar = new ef(this, reVar, edVar);
            RtbAdapter rtbAdapter = this.f4536c;
            Context context = (Context) c.d.b.a.c.b.J1(aVar);
            Bundle bundleE3 = E3(str2);
            Bundle bundleD3 = D3(ds2Var);
            boolean zF3 = F3(ds2Var);
            Location location = ds2Var.l;
            int i = ds2Var.h;
            int i2 = ds2Var.u;
            String string = ds2Var.v;
            try {
                string = new JSONObject(str2).getString("max_ad_content_rating");
            } catch (JSONException unused) {
            }
            rtbAdapter.loadRtbRewardedAd(new c.d.b.a.a.x.n(context, str, bundleE3, bundleD3, zF3, location, i, i2, string, this.f4537d), efVar);
        } catch (Throwable th) {
            throw c.a.a.a.a.m("Adapter failed to render rewarded ad.", th);
        }
    }

    @Override // c.d.b.a.e.a.ue
    public final void p3(String str, String str2, ds2 ds2Var, c.d.b.a.c.a aVar, re reVar, ed edVar) {
        try {
            ef efVar = new ef(this, reVar, edVar);
            RtbAdapter rtbAdapter = this.f4536c;
            Context context = (Context) c.d.b.a.c.b.J1(aVar);
            Bundle bundleE3 = E3(str2);
            Bundle bundleD3 = D3(ds2Var);
            boolean zF3 = F3(ds2Var);
            Location location = ds2Var.l;
            int i = ds2Var.h;
            int i2 = ds2Var.u;
            String string = ds2Var.v;
            try {
                string = new JSONObject(str2).getString("max_ad_content_rating");
            } catch (JSONException unused) {
            }
            rtbAdapter.loadRtbRewardedInterstitialAd(new c.d.b.a.a.x.n(context, str, bundleE3, bundleD3, zF3, location, i, i2, string, this.f4537d), efVar);
        } catch (Throwable th) {
            throw c.a.a.a.a.m("Adapter failed to render rewarded interstitial ad.", th);
        }
    }

    @Override // c.d.b.a.e.a.ue
    public final void z1(String str, String str2, ds2 ds2Var, c.d.b.a.c.a aVar, ne neVar, ed edVar) {
        E1(str, str2, ds2Var, aVar, neVar, edVar, null);
    }
}
