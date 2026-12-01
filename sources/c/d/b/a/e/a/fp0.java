package c.d.b.a.e.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class fp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4620e;

    public fp0(String str, String str2, int i, String str3, int i2) {
        this.f4616a = str;
        this.f4617b = str2;
        this.f4618c = i;
        this.f4619d = str3;
        this.f4620e = i2;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("adapterClassName", this.f4616a);
        jSONObject.put("version", this.f4617b);
        jSONObject.put("status", this.f4618c);
        jSONObject.put("description", this.f4619d);
        jSONObject.put("initializationLatencyMillis", this.f4620e);
        return jSONObject;
    }
}
