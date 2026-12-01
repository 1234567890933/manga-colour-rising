package c.d.b.a.e.a;

import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f3491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3495e;
    public final String f;
    public final int g;
    public final JSONObject h;
    public final String i;

    public ai(JSONObject jSONObject) {
        this.f = jSONObject.optString("url");
        this.f3492b = jSONObject.optString("base_uri");
        this.f3493c = jSONObject.optString("post_parameters");
        this.f3494d = a(jSONObject.optString("drt_include"));
        this.f3495e = a(jSONObject.optString("cookies_include", "true"));
        jSONObject.optString("request_id");
        jSONObject.optString("type");
        String strOptString = jSONObject.optString("errors");
        this.f3491a = strOptString == null ? null : Arrays.asList(strOptString.split(","));
        this.g = jSONObject.optInt("valid", 0) == 1 ? -2 : 1;
        jSONObject.optString("fetched_ad");
        jSONObject.optBoolean("render_test_ad_label");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("preprocessor_flags");
        this.h = jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        jSONObject.optString("analytics_query_ad_event_id");
        jSONObject.optBoolean("is_analytics_logging_enabled");
        this.i = jSONObject.optString("pool_key");
    }

    public static boolean a(String str) {
        return str != null && (str.equals("1") || str.equals("true"));
    }
}
