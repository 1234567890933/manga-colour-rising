package c.d.b.a.e.a;

import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class m91 implements n81<JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f6007a;

    public m91(JSONObject jSONObject) {
        this.f6007a = jSONObject;
    }

    @Override // c.d.b.a.e.a.n81
    public final /* bridge */ /* synthetic */ void c(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectG = c.d.b.a.a.v.b.h0.g(jSONObject, "content_info");
            JSONObject jSONObject2 = this.f6007a;
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectG.put(next, jSONObject2.get(next));
            }
        } catch (JSONException unused) {
            b.v.c.w0("Failed putting app indexing json.");
        }
    }
}
