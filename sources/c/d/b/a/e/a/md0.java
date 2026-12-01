package c.d.b.a.e.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class md0 implements q92<JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<pe0> f6029a;

    public md0(ld0 ld0Var, w92<pe0> w92Var) {
        this.f6029a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        oe0 oe0Var = (oe0) ((od0) this.f6029a).a();
        JSONObject jSONObject = oe0Var.f6455b;
        if (jSONObject != null) {
            return jSONObject;
        }
        try {
            return new JSONObject(oe0Var.f6653a.y);
        } catch (JSONException unused) {
            return null;
        }
    }
}
