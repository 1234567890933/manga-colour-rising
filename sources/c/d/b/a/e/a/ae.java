package c.d.b.a.e.a;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import c.d.a.d.e;
import c.d.a.d.f;
import com.google.ads.mediation.MediationBannerAdapter;
import com.google.ads.mediation.MediationInterstitialAdapter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ae<NETWORK_EXTRAS extends c.d.a.d.f, SERVER_PARAMETERS extends c.d.a.d.e> extends zc {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.a.d.b<NETWORK_EXTRAS, SERVER_PARAMETERS> f3462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NETWORK_EXTRAS f3463c;

    public ae(c.d.a.d.b<NETWORK_EXTRAS, SERVER_PARAMETERS> bVar, NETWORK_EXTRAS network_extras) {
        this.f3462b = bVar;
        this.f3463c = network_extras;
    }

    public static final boolean E3(ds2 ds2Var) {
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
        return null;
    }

    public final SERVER_PARAMETERS D3(String str) throws RemoteException {
        HashMap map;
        try {
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                map = new HashMap(jSONObject.length());
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.getString(next));
                }
            } else {
                map = new HashMap(0);
            }
            Class<SERVER_PARAMETERS> serverParametersType = this.f3462b.getServerParametersType();
            if (serverParametersType == null) {
                return null;
            }
            SERVER_PARAMETERS server_parametersNewInstance = serverParametersType.newInstance();
            server_parametersNewInstance.a(map);
            return server_parametersNewInstance;
        } catch (Throwable th) {
            throw c.a.a.a.a.m("", th);
        }
    }

    @Override // c.d.b.a.e.a.ad
    public final gd F() {
        return null;
    }

    @Override // c.d.b.a.e.a.ad
    public final void G0(c.d.b.a.c.a aVar, p9 p9Var, List<t9> list) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.ad
    public final void I0(c.d.b.a.c.a aVar, hs2 hs2Var, ds2 ds2Var, String str, String str2, ed edVar) throws RemoteException {
        c.d.a.c cVar;
        c.d.a.d.b<NETWORK_EXTRAS, SERVER_PARAMETERS> bVar = this.f3462b;
        if (!(bVar instanceof MediationBannerAdapter)) {
            String strValueOf = String.valueOf(bVar.getClass().getCanonicalName());
            b.v.c.t1(strValueOf.length() != 0 ? "Not a MediationBannerAdapter: ".concat(strValueOf) : new String("Not a MediationBannerAdapter: "));
            throw new RemoteException();
        }
        b.v.c.h1("Requesting banner ad from adapter.");
        try {
            MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) this.f3462b;
            de deVar = new de(edVar);
            Activity activity = (Activity) c.d.b.a.c.b.J1(aVar);
            c.d.a.d.e eVarD3 = D3(str);
            c.d.a.c[] cVarArr = {c.d.a.c.f2932b, c.d.a.c.f2933c, c.d.a.c.f2934d, c.d.a.c.f2935e, c.d.a.c.f, c.d.a.c.g};
            for (int i = 0; i < 6; i++) {
                if (cVarArr[i].f2936a.f2966a == hs2Var.f && cVarArr[i].f2936a.f2967b == hs2Var.f5074c) {
                    cVar = cVarArr[i];
                    mediationBannerAdapter.requestBannerAd(deVar, activity, eVarD3, cVar, b.v.c.G0(ds2Var, E3(ds2Var)), this.f3463c);
                }
            }
            cVar = new c.d.a.c(new c.d.b.a.a.f(hs2Var.f, hs2Var.f5074c, hs2Var.f5073b));
            mediationBannerAdapter.requestBannerAd(deVar, activity, eVarD3, cVar, b.v.c.G0(ds2Var, E3(ds2Var)), this.f3463c);
        } catch (Throwable th) {
            throw c.a.a.a.a.m("", th);
        }
    }

    @Override // c.d.b.a.e.a.ad
    public final gf J() {
        return null;
    }

    @Override // c.d.b.a.e.a.ad
    public final void K1(c.d.b.a.c.a aVar, ds2 ds2Var, String str, vi viVar, String str2) {
    }

    @Override // c.d.b.a.e.a.ad
    public final void L1(c.d.b.a.c.a aVar) {
    }

    @Override // c.d.b.a.e.a.ad
    public final void N1(c.d.b.a.c.a aVar, ds2 ds2Var, String str, ed edVar) {
    }

    @Override // c.d.b.a.e.a.ad
    public final boolean P() {
        return false;
    }

    @Override // c.d.b.a.e.a.ad
    public final void Q1(c.d.b.a.c.a aVar, hs2 hs2Var, ds2 ds2Var, String str, ed edVar) throws RemoteException {
        I0(aVar, hs2Var, ds2Var, str, null, edVar);
    }

    @Override // c.d.b.a.e.a.ad
    public final void R(c.d.b.a.c.a aVar) {
    }

    @Override // c.d.b.a.e.a.ad
    public final void R0(c.d.b.a.c.a aVar, vi viVar, List<String> list) {
    }

    @Override // c.d.b.a.e.a.ad
    public final void S2(c.d.b.a.c.a aVar, ds2 ds2Var, String str, String str2, ed edVar, b5 b5Var, List<String> list) {
    }

    @Override // c.d.b.a.e.a.ad
    public final void Y2(c.d.b.a.c.a aVar, ds2 ds2Var, String str, ed edVar) {
    }

    @Override // c.d.b.a.e.a.ad
    public final md a2() {
        return null;
    }

    @Override // c.d.b.a.e.a.ad
    public final c.d.b.a.c.a d() throws RemoteException {
        c.d.a.d.b<NETWORK_EXTRAS, SERVER_PARAMETERS> bVar = this.f3462b;
        if (bVar instanceof MediationBannerAdapter) {
            try {
                return new c.d.b.a.c.b(((MediationBannerAdapter) bVar).getBannerView());
            } catch (Throwable th) {
                throw c.a.a.a.a.m("", th);
            }
        }
        String strValueOf = String.valueOf(bVar.getClass().getCanonicalName());
        b.v.c.t1(strValueOf.length() != 0 ? "Not a MediationBannerAdapter: ".concat(strValueOf) : new String("Not a MediationBannerAdapter: "));
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.ad
    public final void d2(ds2 ds2Var, String str, String str2) {
    }

    @Override // c.d.b.a.e.a.ad
    public final void f() throws RemoteException {
        c.d.a.d.b<NETWORK_EXTRAS, SERVER_PARAMETERS> bVar = this.f3462b;
        if (!(bVar instanceof MediationInterstitialAdapter)) {
            String strValueOf = String.valueOf(bVar.getClass().getCanonicalName());
            b.v.c.t1(strValueOf.length() != 0 ? "Not a MediationInterstitialAdapter: ".concat(strValueOf) : new String("Not a MediationInterstitialAdapter: "));
            throw new RemoteException();
        }
        b.v.c.h1("Showing interstitial from adapter.");
        try {
            ((MediationInterstitialAdapter) this.f3462b).showInterstitial();
        } catch (Throwable th) {
            throw c.a.a.a.a.m("", th);
        }
    }

    @Override // c.d.b.a.e.a.ad
    public final id g0() {
        return null;
    }

    @Override // c.d.b.a.e.a.ad
    public final void i() throws RemoteException {
        try {
            this.f3462b.destroy();
        } catch (Throwable th) {
            throw c.a.a.a.a.m("", th);
        }
    }

    @Override // c.d.b.a.e.a.ad
    public final gf j0() {
        return null;
    }

    @Override // c.d.b.a.e.a.ad
    public final void k() throws RemoteException {
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.ad
    public final void k0(boolean z) {
    }

    @Override // c.d.b.a.e.a.ad
    public final void k3(c.d.b.a.c.a aVar) {
    }

    @Override // c.d.b.a.e.a.ad
    public final boolean l() {
        return true;
    }

    @Override // c.d.b.a.e.a.ad
    public final void m() throws RemoteException {
        throw new RemoteException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.ad
    public final void m1(c.d.b.a.c.a aVar, ds2 ds2Var, String str, String str2, ed edVar) throws RemoteException {
        c.d.a.d.b<NETWORK_EXTRAS, SERVER_PARAMETERS> bVar = this.f3462b;
        if (!(bVar instanceof MediationInterstitialAdapter)) {
            String strValueOf = String.valueOf(bVar.getClass().getCanonicalName());
            b.v.c.t1(strValueOf.length() != 0 ? "Not a MediationInterstitialAdapter: ".concat(strValueOf) : new String("Not a MediationInterstitialAdapter: "));
            throw new RemoteException();
        }
        b.v.c.h1("Requesting interstitial ad from adapter.");
        try {
            ((MediationInterstitialAdapter) this.f3462b).requestInterstitialAd(new de(edVar), (Activity) c.d.b.a.c.b.J1(aVar), D3(str), b.v.c.G0(ds2Var, E3(ds2Var)), this.f3463c);
        } catch (Throwable th) {
            throw c.a.a.a.a.m("", th);
        }
    }

    @Override // c.d.b.a.e.a.ad
    public final void n() {
    }

    @Override // c.d.b.a.e.a.ad
    public final Bundle o() {
        return new Bundle();
    }

    @Override // c.d.b.a.e.a.ad
    public final Bundle q() {
        return new Bundle();
    }

    @Override // c.d.b.a.e.a.ad
    public final Bundle r() {
        return new Bundle();
    }

    @Override // c.d.b.a.e.a.ad
    public final void t1(c.d.b.a.c.a aVar, ds2 ds2Var, String str, ed edVar) throws RemoteException {
        m1(aVar, ds2Var, str, null, edVar);
    }

    @Override // c.d.b.a.e.a.ad
    public final void u2(c.d.b.a.c.a aVar, hs2 hs2Var, ds2 ds2Var, String str, String str2, ed edVar) {
    }

    @Override // c.d.b.a.e.a.ad
    public final z5 v() {
        return null;
    }

    @Override // c.d.b.a.e.a.ad
    public final void y3(ds2 ds2Var, String str) {
    }
}
