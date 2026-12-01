package c.d.b.a.a.v;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import c.a.a.a.a;
import c.d.b.a.c.b;
import c.d.b.a.e.a.a1;
import c.d.b.a.e.a.c0;
import c.d.b.a.e.a.d2;
import c.d.b.a.e.a.ds2;
import c.d.b.a.e.a.e1;
import c.d.b.a.e.a.f0;
import c.d.b.a.e.a.ga2;
import c.d.b.a.e.a.hs2;
import c.d.b.a.e.a.l81;
import c.d.b.a.e.a.o3;
import c.d.b.a.e.a.os2;
import c.d.b.a.e.a.qi;
import c.d.b.a.e.a.tm;
import c.d.b.a.e.a.ug;
import c.d.b.a.e.a.v0;
import c.d.b.a.e.a.w;
import c.d.b.a.e.a.wg;
import c.d.b.a.e.a.x0;
import c.d.b.a.e.a.x3;
import c.d.b.a.e.a.xm2;
import c.d.b.a.e.a.y;
import c.d.b.a.e.a.zm;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.Objects;
import java.util.concurrent.Future;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class t extends c.d.b.a.e.a.s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tm f3178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hs2 f3179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Future<ga2> f3180d = zm.f8791a.d(new q(this));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f3181e;
    public final s f;
    public WebView g;
    public c.d.b.a.e.a.g h;
    public ga2 i;
    public AsyncTask<Void, Void, String> j;

    public t(Context context, hs2 hs2Var, String str, tm tmVar) {
        this.f3181e = context;
        this.f3178b = tmVar;
        this.f3179c = hs2Var;
        this.g = new WebView(context);
        this.f = new s(context, str);
        D3(0);
        this.g.setVerticalScrollBarEnabled(false);
        this.g.getSettings().setJavaScriptEnabled(true);
        this.g.setWebViewClient(new o(this));
        this.g.setOnTouchListener(new p(this));
    }

    @Override // c.d.b.a.e.a.t
    public final c.d.b.a.e.a.g A() {
        throw new IllegalStateException("getIAdListener not implemented");
    }

    @Override // c.d.b.a.e.a.t
    public final void B3(qi qiVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final void D1(String str) {
        throw new IllegalStateException("Unused method");
    }

    public final void D3(int i) {
        if (this.g == null) {
            return;
        }
        this.g.setLayoutParams(new ViewGroup.LayoutParams(-1, i));
    }

    @Override // c.d.b.a.e.a.t
    public final void E2(hs2 hs2Var) {
        throw new IllegalStateException("AdSize must be set before initialization");
    }

    public final String E3() {
        String str = this.f.f3177e;
        if (true == TextUtils.isEmpty(str)) {
            str = "www.google.com";
        }
        String strD = x3.f8293d.d();
        return a.g(new StringBuilder(String.valueOf(str).length() + 8 + String.valueOf(strD).length()), "https://", str, strD);
    }

    @Override // c.d.b.a.e.a.t
    public final void F2(f0 f0Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final void H1(ds2 ds2Var, c.d.b.a.e.a.j jVar) {
    }

    @Override // c.d.b.a.e.a.t
    public final void J2(wg wgVar, String str) {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final a1 O() {
        return null;
    }

    @Override // c.d.b.a.e.a.t
    public final boolean Q() {
        return false;
    }

    @Override // c.d.b.a.e.a.t
    public final boolean T(ds2 ds2Var) {
        b.v.c.h(this.g, "This Search Ad has already been torn down");
        s sVar = this.f;
        tm tmVar = this.f3178b;
        Objects.requireNonNull(sVar);
        sVar.f3176d = ds2Var.k.f3392b;
        Bundle bundle = ds2Var.n;
        Bundle bundle2 = bundle != null ? bundle.getBundle(AdMobAdapter.class.getName()) : null;
        if (bundle2 != null) {
            String strD = x3.f8292c.d();
            for (String str : bundle2.keySet()) {
                if (strD.equals(str)) {
                    sVar.f3177e = bundle2.getString(str);
                } else if (str.startsWith("csa_")) {
                    sVar.f3175c.put(str.substring(4), bundle2.getString(str));
                }
            }
            sVar.f3175c.put("SDKVersion", tmVar.f7519b);
            if (x3.f8290a.d().booleanValue()) {
                try {
                    Bundle bundleA = l81.a(sVar.f3173a, new JSONArray(x3.f8291b.d()));
                    for (String str2 : bundleA.keySet()) {
                        sVar.f3175c.put(str2, bundleA.get(str2).toString());
                    }
                } catch (JSONException e2) {
                    b.v.c.p1("Flag gads:afs:csa_tcf_data_to_collect not a valid JSON array", e2);
                }
            }
        }
        this.j = new r(this).execute(new Void[0]);
        return true;
    }

    @Override // c.d.b.a.e.a.t
    public final void T0(d2 d2Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final void U2(c.d.b.a.e.a.g gVar) {
        this.h = gVar;
    }

    @Override // c.d.b.a.e.a.t
    public final void V2(ug ugVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final void X0(c.d.b.a.c.a aVar) {
    }

    @Override // c.d.b.a.e.a.t
    public final boolean Y1() {
        return false;
    }

    @Override // c.d.b.a.e.a.t
    public final c.d.b.a.c.a a() {
        b.v.c.e("getAdFrame must be called on the main UI thread.");
        return new b(this.g);
    }

    @Override // c.d.b.a.e.a.t
    public final void a1(os2 os2Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final void b() {
        b.v.c.e("destroy must be called on the main UI thread.");
        this.j.cancel(true);
        this.f3180d.cancel(true);
        this.g.destroy();
        this.g = null;
    }

    @Override // c.d.b.a.e.a.t
    public final void d() {
        b.v.c.e("pause must be called on the main UI thread.");
    }

    @Override // c.d.b.a.e.a.t
    public final void f1(boolean z) {
    }

    @Override // c.d.b.a.e.a.t
    public final void g() {
        b.v.c.e("resume must be called on the main UI thread.");
    }

    @Override // c.d.b.a.e.a.t
    public final void h2(e1 e1Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final Bundle j() {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final void k() {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final void l2(String str) {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final void m() {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final void m0(boolean z) {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final void n2(c0 c0Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final x0 o() {
        return null;
    }

    @Override // c.d.b.a.e.a.t
    public final void o0(v0 v0Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final hs2 p() {
        return this.f3179c;
    }

    @Override // c.d.b.a.e.a.t
    public final void p1(w wVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final String q() {
        throw new IllegalStateException("getAdUnitId not implemented");
    }

    @Override // c.d.b.a.e.a.t
    public final String r() {
        return null;
    }

    @Override // c.d.b.a.e.a.t
    public final void r2(c.d.b.a.e.a.d dVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final void s3(y yVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final void x2(xm2 xm2Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final y y() {
        throw new IllegalStateException("getIAppEventListener not implemented");
    }

    @Override // c.d.b.a.e.a.t
    public final void y0(o3 o3Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // c.d.b.a.e.a.t
    public final String z() {
        return null;
    }
}
