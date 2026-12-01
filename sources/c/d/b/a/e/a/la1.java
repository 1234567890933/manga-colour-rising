package c.d.b.a.e.a;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class la1 implements n81<JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f5800a;

    public la1(Bundle bundle) {
        this.f5800a = bundle;
    }

    @Override // c.d.b.a.e.a.n81
    public final void c(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        if (this.f5800a != null) {
            try {
                c.d.b.a.a.v.b.h0.g(c.d.b.a.a.v.b.h0.g(jSONObject2, "device"), "play_store").put("parental_controls", c.d.b.a.a.v.u.B.f3184c.D(this.f5800a));
            } catch (JSONException unused) {
                b.v.c.w0("Failed putting parental controls bundle.");
            }
        }
    }
}
