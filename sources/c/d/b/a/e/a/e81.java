package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class e81 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4280e;
    public final int f;
    public final int g;

    public e81(boolean z, boolean z2, String str, boolean z3, int i, int i2, int i3) {
        this.f4276a = z;
        this.f4277b = z2;
        this.f4278c = str;
        this.f4279d = z3;
        this.f4280e = i;
        this.f = i2;
        this.g = i3;
    }

    @Override // c.d.b.a.e.a.n81
    public final void c(Bundle bundle) {
        Bundle bundle2 = bundle;
        bundle2.putString("js", this.f4278c);
        bundle2.putBoolean("is_nonagon", true);
        bundle2.putString("extra_caps", (String) ct2.j.f.a(w2.I1));
        bundle2.putInt("target_api", this.f4280e);
        bundle2.putInt("dv", this.f);
        bundle2.putInt("lv", this.g);
        Bundle bundle3 = bundle2.getBundle("sdk_env");
        if (bundle3 == null) {
            bundle3 = new Bundle();
        }
        bundle3.putBoolean("mf", h4.f4917a.d().booleanValue());
        bundle3.putBoolean("instant_app", this.f4276a);
        bundle3.putBoolean("lite", this.f4277b);
        bundle3.putBoolean("is_privileged_process", this.f4279d);
        bundle2.putBundle("sdk_env", bundle3);
        Bundle bundle4 = bundle3.getBundle("build_meta");
        if (bundle4 == null) {
            bundle4 = new Bundle();
        }
        bundle4.putString("cl", "366527430");
        bundle4.putString("rapid_rc", "dev");
        bundle4.putString("rapid_rollup", "HEAD");
        bundle3.putBundle("build_meta", bundle4);
    }
}
