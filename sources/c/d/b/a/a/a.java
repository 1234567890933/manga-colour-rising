package c.d.b.a.a;

import androidx.annotation.RecentlyNonNull;
import c.d.b.a.e.a.xr2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f2953d;

    public a(int i, @RecentlyNonNull String str, @RecentlyNonNull String str2) {
        this.f2950a = i;
        this.f2951b = str;
        this.f2952c = str2;
        this.f2953d = null;
    }

    public a(int i, @RecentlyNonNull String str, @RecentlyNonNull String str2, a aVar) {
        this.f2950a = i;
        this.f2951b = str;
        this.f2952c = str2;
        this.f2953d = aVar;
    }

    public final xr2 a() {
        a aVar = this.f2953d;
        return new xr2(this.f2950a, this.f2951b, this.f2952c, aVar == null ? null : new xr2(aVar.f2950a, aVar.f2951b, aVar.f2952c, null, null), null);
    }

    @RecentlyNonNull
    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Code", this.f2950a);
        jSONObject.put("Message", this.f2951b);
        jSONObject.put("Domain", this.f2952c);
        a aVar = this.f2953d;
        jSONObject.put("Cause", aVar == null ? "null" : aVar.b());
        return jSONObject;
    }

    @RecentlyNonNull
    public String toString() {
        try {
            return b().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
