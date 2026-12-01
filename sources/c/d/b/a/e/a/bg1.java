package c.d.b.a.e.a;

import android.util.JsonReader;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class bg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f3708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f3709d;

    public bg1(JsonReader jsonReader) {
        JSONObject jSONObjectC = c.d.b.a.a.v.b.h0.c(jsonReader);
        this.f3709d = jSONObjectC;
        this.f3706a = jSONObjectC.optString("ad_html", null);
        this.f3707b = jSONObjectC.optString("ad_base_url", null);
        this.f3708c = jSONObjectC.optJSONObject("ad_json");
    }
}
