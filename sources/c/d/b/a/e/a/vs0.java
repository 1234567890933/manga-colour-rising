package c.d.b.a.e.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class vs0 implements tb<ws0> {
    @Override // c.d.b.a.e.a.tb
    public final JSONObject b(ws0 ws0Var) throws JSONException {
        ws0 ws0Var2 = ws0Var;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject2.put("base_url", ws0Var2.f8232c.f3492b);
        jSONObject2.put("signals", ws0Var2.f8231b);
        jSONObject3.put("body", ws0Var2.f8230a.f3577c);
        jSONObject3.put("headers", c.d.b.a.a.v.u.B.f3184c.C(ws0Var2.f8230a.f3576b));
        jSONObject3.put("response_code", ws0Var2.f8230a.f3575a);
        jSONObject3.put("latency", ws0Var2.f8230a.f3578d);
        jSONObject.put("request", jSONObject2);
        jSONObject.put("response", jSONObject3);
        jSONObject.put("flags", ws0Var2.f8232c.h);
        return jSONObject;
    }
}
