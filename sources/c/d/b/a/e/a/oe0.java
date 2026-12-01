package c.d.b.a.e.a;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class oe0 extends pe0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f6455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6458e;
    public final boolean f;

    public oe0(wf1 wf1Var, JSONObject jSONObject) {
        super(wf1Var);
        this.f6455b = c.d.b.a.a.v.b.h0.h(jSONObject, "tracking_urls_and_actions", "active_view");
        this.f6456c = c.d.b.a.a.v.b.h0.i(false, jSONObject, "allow_pub_owned_ad_view");
        this.f6457d = c.d.b.a.a.v.b.h0.i(false, jSONObject, "attribution", "allow_pub_rendering");
        this.f6458e = c.d.b.a.a.v.b.h0.i(false, jSONObject, "enable_omid");
        this.f = jSONObject.optJSONObject("overlay") != null;
    }

    @Override // c.d.b.a.e.a.pe0
    public final boolean a() {
        return this.f;
    }

    @Override // c.d.b.a.e.a.pe0
    public final boolean b() {
        return this.f6456c;
    }

    @Override // c.d.b.a.e.a.pe0
    public final boolean c() {
        return this.f6458e;
    }

    @Override // c.d.b.a.e.a.pe0
    public final boolean d() {
        return this.f6457d;
    }
}
