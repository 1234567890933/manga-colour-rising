package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class d51 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f4037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4038b;

    public d51(double d2, boolean z) {
        this.f4037a = d2;
        this.f4038b = z;
    }

    @Override // c.d.b.a.e.a.n81
    public final void c(Bundle bundle) {
        Bundle bundle2 = bundle;
        Bundle bundleJ0 = b.v.c.j0(bundle2, "device");
        bundle2.putBundle("device", bundleJ0);
        Bundle bundle3 = bundleJ0.getBundle("battery");
        if (bundle3 == null) {
            bundle3 = new Bundle();
        }
        bundleJ0.putBundle("battery", bundle3);
        bundle3.putBoolean("is_charging", this.f4038b);
        bundle3.putDouble("battery_level", this.f4037a);
    }
}
