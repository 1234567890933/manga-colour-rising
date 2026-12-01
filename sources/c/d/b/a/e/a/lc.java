package c.d.b.a.e.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class lc implements r8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dn f5810a;

    public lc(mc mcVar, dn dnVar) {
        this.f5810a = dnVar;
    }

    @Override // c.d.b.a.e.a.r8
    public final void t(String str) {
        try {
            if (str == null) {
                this.f5810a.b(new qb());
            } else {
                this.f5810a.b(new qb(str));
            }
        } catch (IllegalStateException unused) {
        }
    }

    @Override // c.d.b.a.e.a.r8
    public final void u(JSONObject jSONObject) {
        try {
            this.f5810a.a(jSONObject);
        } catch (IllegalStateException unused) {
        } catch (JSONException e2) {
            this.f5810a.b(e2);
        }
    }
}
