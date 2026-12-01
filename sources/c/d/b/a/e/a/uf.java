package c.d.b.a.e.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class uf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ir f7673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7674b;

    public uf(ir irVar, String str) {
        this.f7673a = irVar;
        this.f7674b = str;
    }

    public final void b(String str) {
        try {
            JSONObject jSONObjectPut = new JSONObject().put("message", str).put("action", this.f7674b);
            ir irVar = this.f7673a;
            if (irVar != null) {
                irVar.h0("onError", jSONObjectPut);
            }
        } catch (JSONException e2) {
            b.v.c.p1("Error occurred while dispatching error event.", e2);
        }
    }

    public final void c(int i, int i2, int i3, int i4) {
        try {
            this.f7673a.h0("onSizeChanged", new JSONObject().put("x", i).put("y", i2).put("width", i3).put("height", i4));
        } catch (JSONException e2) {
            b.v.c.p1("Error occurred while dispatching size change.", e2);
        }
    }

    public final void d(String str) {
        try {
            this.f7673a.h0("onStateChanged", new JSONObject().put("state", str));
        } catch (JSONException e2) {
            b.v.c.p1("Error occurred while dispatching state change.", e2);
        }
    }

    public final void e(int i, int i2, int i3, int i4, float f, int i5) {
        try {
            this.f7673a.h0("onScreenInfoChanged", new JSONObject().put("width", i).put("height", i2).put("maxSizeWidth", i3).put("maxSizeHeight", i4).put("density", f).put("rotation", i5));
        } catch (JSONException e2) {
            b.v.c.p1("Error occurred while obtaining screen information.", e2);
        }
    }
}
