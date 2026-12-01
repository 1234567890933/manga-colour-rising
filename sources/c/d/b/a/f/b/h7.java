package c.d.b.a.f.b;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class h7 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final URL f9455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z4 f9456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f7 f9458e;

    public h7(f7 f7Var, String str, URL url, z4 z4Var) {
        this.f9458e = f7Var;
        b.v.c.f(str);
        Objects.requireNonNull(url, "null reference");
        this.f9455b = url;
        this.f9456c = z4Var;
        this.f9457d = str;
    }

    public final void a(final int i, final Exception exc, final byte[] bArr, final Map<String, List<String>> map) {
        this.f9458e.n().v(new Runnable(this, i, exc, bArr, map) { // from class: c.d.b.a.f.b.g7

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final h7 f9429b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f9430c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final Exception f9431d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final byte[] f9432e;
            public final Map f;

            {
                this.f9429b = this;
                this.f9430c = i;
                this.f9431d = exc;
                this.f9432e = bArr;
                this.f = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                List<ResolveInfo> listQueryIntentActivities;
                h7 h7Var = this.f9429b;
                int i2 = this.f9430c;
                Exception exc2 = this.f9431d;
                byte[] bArr2 = this.f9432e;
                w4 w4Var = h7Var.f9456c.f9859a;
                boolean z = true;
                if (!((i2 == 200 || i2 == 204 || i2 == 304) && exc2 == null)) {
                    w4Var.l().i.c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i2), exc2);
                    return;
                }
                w4Var.j().x.a(true);
                if (bArr2.length == 0) {
                    w4Var.l().m.a("Deferred Deep Link response empty.");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr2));
                    String strOptString = jSONObject.optString("deeplink", "");
                    String strOptString2 = jSONObject.optString("gclid", "");
                    double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                    if (TextUtils.isEmpty(strOptString)) {
                        w4Var.l().m.a("Deferred Deep Link is empty.");
                        return;
                    }
                    w9 w9VarT = w4Var.t();
                    if (TextUtils.isEmpty(strOptString) || (listQueryIntentActivities = w9VarT.f9757a.f9794a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0)) == null || listQueryIntentActivities.isEmpty()) {
                        z = false;
                    }
                    if (!z) {
                        w4Var.l().i.c("Deferred Deep Link validation failed. gclid, deep link", strOptString2, strOptString);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("gclid", strOptString2);
                    bundle.putString("_cis", "ddp");
                    w4Var.p.H("auto", "_cmp", bundle);
                    w9 w9VarT2 = w4Var.t();
                    if (TextUtils.isEmpty(strOptString) || !w9VarT2.Y(strOptString, dOptDouble)) {
                        return;
                    }
                    w9VarT2.f9757a.f9794a.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                } catch (JSONException e2) {
                    w4Var.l().f.b("Failed to parse the Deferred Deep Link response. exception", e2);
                }
            }
        });
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnectionS;
        Map<String, List<String>> headerFields;
        this.f9458e.a();
        int responseCode = 0;
        try {
            httpURLConnectionS = this.f9458e.s(this.f9455b);
            try {
                responseCode = httpURLConnectionS.getResponseCode();
                headerFields = httpURLConnectionS.getHeaderFields();
                try {
                    byte[] bArrT = f7.t(httpURLConnectionS);
                    httpURLConnectionS.disconnect();
                    a(responseCode, null, bArrT, headerFields);
                } catch (IOException e2) {
                    e = e2;
                    if (httpURLConnectionS != null) {
                        httpURLConnectionS.disconnect();
                    }
                    a(responseCode, e, null, headerFields);
                } catch (Throwable th) {
                    th = th;
                    if (httpURLConnectionS != null) {
                        httpURLConnectionS.disconnect();
                    }
                    a(responseCode, null, null, headerFields);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
                headerFields = null;
            } catch (Throwable th2) {
                th = th2;
                headerFields = null;
            }
        } catch (IOException e4) {
            e = e4;
            httpURLConnectionS = null;
            headerFields = null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnectionS = null;
            headerFields = null;
        }
    }
}
