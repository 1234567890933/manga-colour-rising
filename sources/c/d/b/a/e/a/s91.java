package c.d.b.a.e.a;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class s91 implements n81<JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7236a;

    public s91(String str) {
        this.f7236a = str;
    }

    @Override // c.d.b.a.e.a.n81
    public final /* bridge */ /* synthetic */ void c(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectG = c.d.b.a.a.v.b.h0.g(jSONObject, "pii");
            if (TextUtils.isEmpty(this.f7236a)) {
                return;
            }
            jSONObjectG.put("attok", this.f7236a);
        } catch (JSONException e2) {
            b.v.c.O0("Failed putting attestation token.", e2);
        }
    }
}
