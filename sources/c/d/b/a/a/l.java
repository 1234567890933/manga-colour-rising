package c.d.b.a.a;

import androidx.annotation.RecentlyNonNull;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.w2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class l extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f2974e;

    public l(int i, @RecentlyNonNull String str, @RecentlyNonNull String str2, a aVar, p pVar) {
        super(i, str, str2, aVar);
        this.f2974e = pVar;
    }

    @Override // c.d.b.a.a.a
    @RecentlyNonNull
    public final JSONObject b() throws JSONException {
        JSONObject jSONObjectB = super.b();
        p pVar = ((Boolean) ct2.j.f.a(w2.O4)).booleanValue() ? this.f2974e : null;
        jSONObjectB.put("Response Info", pVar == null ? "null" : pVar.a());
        return jSONObjectB;
    }

    @Override // c.d.b.a.a.a
    @RecentlyNonNull
    public String toString() {
        try {
            return b().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
