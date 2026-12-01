package c.d.b.a.e.a;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e91 implements n81<JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.a.u.a.C0078a f4282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4283b;

    public e91(c.d.b.a.a.u.a.C0078a c0078a, String str) {
        this.f4282a = c0078a;
        this.f4283b = str;
    }

    @Override // c.d.b.a.e.a.n81
    public final void c(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectG = c.d.b.a.a.v.b.h0.g(jSONObject, "pii");
            c.d.b.a.a.u.a.C0078a c0078a = this.f4282a;
            if (c0078a == null || TextUtils.isEmpty(c0078a.f3007a)) {
                jSONObjectG.put("pdid", this.f4283b);
                jSONObjectG.put("pdidtype", "ssaid");
            } else {
                jSONObjectG.put("rdid", this.f4282a.f3007a);
                jSONObjectG.put("is_lat", this.f4282a.f3008b);
                jSONObjectG.put("idtype", "adid");
            }
        } catch (JSONException e2) {
            b.v.c.O0("Failed putting Ad ID.", e2);
        }
    }
}
