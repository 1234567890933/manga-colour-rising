package c.d.b.a.e.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class j91 implements n81<JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5344a;

    public j91(String str) {
        this.f5344a = str;
    }

    @Override // c.d.b.a.e.a.n81
    public final /* bridge */ /* synthetic */ void c(JSONObject jSONObject) {
        try {
            jSONObject.put("ms", this.f5344a);
        } catch (JSONException e2) {
            b.v.c.O0("Failed putting Ad ID.", e2);
        }
    }
}
