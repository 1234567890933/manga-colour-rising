package c.d.b.a.e.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class w91 implements n81<JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f8115a;

    public w91(JSONObject jSONObject) {
        this.f8115a = jSONObject;
    }

    @Override // c.d.b.a.e.a.n81
    public final /* bridge */ /* synthetic */ void c(JSONObject jSONObject) {
        try {
            jSONObject.put("cache_state", this.f8115a);
        } catch (JSONException unused) {
            b.v.c.w0("Unable to get cache_state");
        }
    }
}
