package c.d.b.a.e.a;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class al0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Map<String, JSONObject>> f3515a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f3516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f3517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONObject f3519e;

    public al0(Executor executor) {
        this.f3517c = executor;
    }

    public final synchronized void a() {
        Map<String, JSONObject> map;
        this.f3518d = true;
        wl wlVarP = ((c.d.b.a.a.v.b.y0) c.d.b.a.a.v.u.B.g.e()).p();
        if (wlVarP == null) {
            return;
        }
        JSONObject jSONObject = wlVarP.g;
        if (jSONObject == null) {
            return;
        }
        this.f3516b = ((Boolean) ct2.j.f.a(w2.W1)).booleanValue() ? jSONObject.optJSONObject("common_settings") : null;
        this.f3519e = jSONObject.optJSONObject("ad_unit_patterns");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ad_unit_id_settings");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("ad_unit_id");
                    String strOptString2 = jSONObjectOptJSONObject.optString("format");
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("request_signals");
                    if (strOptString != null && jSONObjectOptJSONObject2 != null && strOptString2 != null) {
                        if (this.f3515a.containsKey(strOptString2)) {
                            map = this.f3515a.get(strOptString2);
                        } else {
                            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                            this.f3515a.put(strOptString2, concurrentHashMap);
                            map = concurrentHashMap;
                        }
                        map.put(strOptString, jSONObjectOptJSONObject2);
                    }
                }
            }
        }
    }
}
