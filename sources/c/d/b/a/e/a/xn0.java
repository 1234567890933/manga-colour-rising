package c.d.b.a.e.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class xn0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f8400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f8403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8404e;
    public Integer f;

    public /* synthetic */ xn0(String str) {
        this.f8401b = str;
    }

    public static String a(xn0 xn0Var) {
        String str = (String) ct2.j.f.a(w2.y5);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("objectId", xn0Var.f8400a);
            jSONObject.put("eventCategory", xn0Var.f8401b);
            jSONObject.putOpt("event", xn0Var.f8402c);
            jSONObject.putOpt("errorCode", xn0Var.f8403d);
            jSONObject.putOpt("rewardType", xn0Var.f8404e);
            jSONObject.putOpt("rewardAmount", xn0Var.f);
        } catch (JSONException unused) {
            b.v.c.t1("Could not convert parameters to JSON.");
        }
        String string = jSONObject.toString();
        return c.a.a.a.a.h(new StringBuilder(String.valueOf(str).length() + 16 + String.valueOf(string).length()), str, "(\"h5adsEvent\",", string, ");");
    }
}
