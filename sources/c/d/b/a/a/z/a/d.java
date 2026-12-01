package c.d.b.a.a.z.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f3210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f3211b;

    public d(a aVar, String str) {
        this.f3211b = aVar;
        this.f3210a = str;
    }

    public final void a(String str) {
        String strValueOf = String.valueOf(str);
        b.v.c.t1(strValueOf.length() != 0 ? "Failed to generate query info for the tagging library, error: ".concat(strValueOf) : new String("Failed to generate query info for the tagging library, error: "));
        this.f3211b.f3202b.evaluateJavascript(String.format("window.postMessage({'paw_id': '%1$s', 'error': '%2$s'}, '*');", this.f3210a, str), null);
    }

    public final void b(c.d.b.a.a.a0.a aVar) {
        String str;
        String str2 = aVar.f2954a.f6387a;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("paw_id", this.f3210a);
            jSONObject.put("signal", str2);
            str = String.format("window.postMessage(%1$s, '*');", jSONObject);
        } catch (JSONException unused) {
            str = String.format("window.postMessage({'paw_id': '%1$s', 'signal': '%2$s'}, '*');", this.f3210a, aVar.f2954a.f6387a);
        }
        this.f3211b.f3202b.evaluateJavascript(str, null);
    }
}
