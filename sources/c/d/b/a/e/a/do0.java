package c.d.b.a.e.a;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class do0 extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yn0 f4156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ eo0 f4157c;

    public do0(eo0 eo0Var, yn0 yn0Var) {
        this.f4157c = eo0Var;
        this.f4156b = yn0Var;
    }

    @Override // c.d.b.a.e.a.g
    public final void L(int i) {
        this.f4156b.b(this.f4157c.f4383a, i);
    }

    @Override // c.d.b.a.e.a.g
    public final void a() {
        yn0 yn0Var = this.f4156b;
        long j = this.f4157c.f4383a;
        Objects.requireNonNull(yn0Var);
        xn0 xn0Var = new xn0("interstitial");
        xn0Var.f8400a = Long.valueOf(j);
        xn0Var.f8402c = "onAdClosed";
        yn0Var.e(xn0Var);
    }

    @Override // c.d.b.a.e.a.g
    public final void a0(xr2 xr2Var) {
        this.f4156b.b(this.f4157c.f4383a, xr2Var.f8422b);
    }

    @Override // c.d.b.a.e.a.g
    public final void c() {
    }

    @Override // c.d.b.a.e.a.g
    public final void d() {
        yn0 yn0Var = this.f4156b;
        long j = this.f4157c.f4383a;
        Objects.requireNonNull(yn0Var);
        xn0 xn0Var = new xn0("interstitial");
        xn0Var.f8400a = Long.valueOf(j);
        xn0Var.f8402c = "onAdLoaded";
        yn0Var.e(xn0Var);
    }

    @Override // c.d.b.a.e.a.g
    public final void f() {
        yn0 yn0Var = this.f4156b;
        Long lValueOf = Long.valueOf(this.f4157c.f4383a);
        x8 x8Var = yn0Var.f8586a;
        String str = (String) ct2.j.f.a(w2.y5);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("objectId", lValueOf);
            jSONObject.put("eventCategory", "interstitial");
            jSONObject.putOpt("event", "onAdClicked");
            jSONObject.putOpt("errorCode", null);
            jSONObject.putOpt("rewardType", null);
            jSONObject.putOpt("rewardAmount", null);
        } catch (JSONException unused) {
            b.v.c.t1("Could not convert parameters to JSON.");
        }
        String string = jSONObject.toString();
        x8Var.t(c.a.a.a.a.h(new StringBuilder(String.valueOf(str).length() + 16 + String.valueOf(string).length()), str, "(\"h5adsEvent\",", string, ");"));
    }

    @Override // c.d.b.a.e.a.g
    public final void g() {
        yn0 yn0Var = this.f4156b;
        long j = this.f4157c.f4383a;
        Objects.requireNonNull(yn0Var);
        xn0 xn0Var = new xn0("interstitial");
        xn0Var.f8400a = Long.valueOf(j);
        xn0Var.f8402c = "onAdOpened";
        yn0Var.e(xn0Var);
    }

    @Override // c.d.b.a.e.a.g
    public final void i() {
    }
}
