package c.d.b.a.e.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ea1 implements n81<JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4289b;

    public ea1(String str, String str2) {
        this.f4288a = str;
        this.f4289b = str2;
    }

    @Override // c.d.b.a.e.a.n81
    public final /* bridge */ /* synthetic */ void c(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectG = c.d.b.a.a.v.b.h0.g(jSONObject, "pii");
            jSONObjectG.put("doritos", this.f4288a);
            jSONObjectG.put("doritos_v2", this.f4289b);
        } catch (JSONException unused) {
            b.v.c.w0("Failed putting doritos string.");
        }
    }
}
