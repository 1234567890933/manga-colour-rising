package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class wl {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f8182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8183e;
    public long f;
    public JSONObject g;
    public boolean h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f8179a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f8180b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, sc> f8181c = new HashMap();
    public final List<String> i = new ArrayList();

    public wl(String str, long j) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2;
        this.h = false;
        this.f8183e = str;
        this.f = j;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.g = jSONObject;
            if (jSONObject.optInt("status", -1) != 1) {
                this.h = false;
                b.v.c.t1("App settings could not be fetched successfully.");
                return;
            }
            this.h = true;
            this.f8182d = this.g.optString("app_id");
            JSONArray jSONArrayOptJSONArray2 = this.g.optJSONArray("ad_unit_id_settings");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i);
                    String strOptString = jSONObject2.optString("format");
                    String strOptString2 = jSONObject2.optString("ad_unit_id");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        if ("interstitial".equalsIgnoreCase(strOptString)) {
                            this.f8180b.add(strOptString2);
                        } else if (("rewarded".equalsIgnoreCase(strOptString) || "rewarded_interstitial".equals(strOptString)) && (jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("mediation_config")) != null) {
                            this.f8181c.put(strOptString2, new sc(jSONObjectOptJSONObject2));
                        }
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray3 = this.g.optJSONArray("persistable_banner_ad_unit_ids");
            if (jSONArrayOptJSONArray3 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray3.length(); i2++) {
                    this.f8179a.add(jSONArrayOptJSONArray3.optString(i2));
                }
            }
            if (!((Boolean) ct2.j.f.a(w2.m4)).booleanValue() || (jSONObjectOptJSONObject = this.g.optJSONObject("common_settings")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("loeid")) == null) {
                return;
            }
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                this.i.add(jSONArrayOptJSONArray.get(i3).toString());
            }
        } catch (JSONException e2) {
            b.v.c.w1("Exception occurred while processing app setting json", e2);
            am amVar = c.d.b.a.a.v.u.B.g;
            ih.c(amVar.f3527e, amVar.f).a(e2, "AppSettings.parseAppSettingsJson");
        }
    }
}
