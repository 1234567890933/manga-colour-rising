package c.d.b.a.e.a;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class va1 implements n81<JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f7883a;

    public va1(Map<String, Object> map) {
        this.f7883a = map;
    }

    @Override // c.d.b.a.e.a.n81
    public final void c(JSONObject jSONObject) {
        try {
            jSONObject.put("video_decoders", c.d.b.a.a.v.u.B.f3184c.C(this.f7883a));
        } catch (JSONException e2) {
            String strValueOf = String.valueOf(e2.getMessage());
            b.v.c.w0(strValueOf.length() != 0 ? "Could not encode video decoder properties: ".concat(strValueOf) : new String("Could not encode video decoder properties: "));
        }
    }
}
