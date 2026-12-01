package c.d.b.a.a;

import androidx.annotation.RecentlyNonNull;
import c.d.b.a.e.a.ms2;
import c.d.b.a.e.a.xr2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ms2 f2971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f2972b;

    public i(ms2 ms2Var) {
        this.f2971a = ms2Var;
        xr2 xr2Var = ms2Var.f6138d;
        this.f2972b = xr2Var == null ? null : xr2Var.t();
    }

    @RecentlyNonNull
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Adapter", this.f2971a.f6136b);
        jSONObject.put("Latency", this.f2971a.f6137c);
        JSONObject jSONObject2 = new JSONObject();
        for (String str : this.f2971a.f6139e.keySet()) {
            jSONObject2.put(str, this.f2971a.f6139e.get(str));
        }
        jSONObject.put("Credentials", jSONObject2);
        a aVar = this.f2972b;
        jSONObject.put("Ad Error", aVar == null ? "null" : aVar.b());
        return jSONObject;
    }

    @RecentlyNonNull
    public String toString() {
        try {
            return a().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
