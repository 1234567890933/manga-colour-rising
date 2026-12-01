package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class sc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<rc> f7244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f7245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<String> f7246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<String> f7247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<String> f7248e;
    public final List<String> f;

    public sc(JSONObject jSONObject) throws JSONException {
        if (b.v.c.A1(2)) {
            String strValueOf = String.valueOf(jSONObject.toString(2));
            b.v.c.w0(strValueOf.length() != 0 ? "Mediation Response JSON: ".concat(strValueOf) : new String("Mediation Response JSON: "));
        }
        JSONArray jSONArray = jSONObject.getJSONArray("ad_networks");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int i = -1;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                rc rcVar = new rc(jSONArray.getJSONObject(i2));
                "banner".equalsIgnoreCase(rcVar.l);
                arrayList.add(rcVar);
                if (i < 0) {
                    Iterator<String> it = rcVar.f7054a.iterator();
                    while (it.hasNext()) {
                        if (it.next().equals("com.google.ads.mediation.admob.AdMobAdapter")) {
                            i = i2;
                            break;
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }
        jSONArray.length();
        this.f7244a = Collections.unmodifiableList(arrayList);
        jSONObject.optString("qdata");
        jSONObject.optInt("fs_model_type", -1);
        jSONObject.optLong("timeout_ms", -1L);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject != null) {
            jSONObjectOptJSONObject.optLong("ad_network_timeout_millis", -1L);
            tc tcVar = c.d.b.a.a.v.u.B.t;
            this.f7245b = tc.a(jSONObjectOptJSONObject, "click_urls");
            this.f7246c = tc.a(jSONObjectOptJSONObject, "imp_urls");
            this.f7247d = tc.a(jSONObjectOptJSONObject, "downloaded_imp_urls");
            this.f7248e = tc.a(jSONObjectOptJSONObject, "nofill_urls");
            this.f = tc.a(jSONObjectOptJSONObject, "remote_ping_urls");
            jSONObjectOptJSONObject.optBoolean("render_in_browser", false);
            jSONObjectOptJSONObject.optLong("refresh", -1L);
            wi.t(jSONObjectOptJSONObject.optJSONArray("rewards"));
            jSONObjectOptJSONObject.optBoolean("use_displayed_impression", false);
            jSONObjectOptJSONObject.optBoolean("allow_pub_rendered_attribution", false);
            jSONObjectOptJSONObject.optBoolean("allow_pub_owned_ad_view", false);
            jSONObjectOptJSONObject.optBoolean("allow_custom_click_gesture", false);
        }
    }
}
