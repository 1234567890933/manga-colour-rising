package c.d.b.a.e.a;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class x81 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8326e;
    public final int f;

    public x81(String str, int i, int i2, int i3, boolean z, int i4) {
        this.f8322a = str;
        this.f8323b = i;
        this.f8324c = i2;
        this.f8325d = i3;
        this.f8326e = z;
        this.f = i4;
    }

    @Override // c.d.b.a.e.a.n81
    public final void c(Bundle bundle) {
        Bundle bundle2 = bundle;
        String str = this.f8322a;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putString("carrier", str);
        }
        b.v.c.W0(bundle2, "cnt", Integer.valueOf(this.f8323b), this.f8323b != -2);
        bundle2.putInt("gnt", this.f8324c);
        bundle2.putInt("pt", this.f8325d);
        Bundle bundle3 = bundle2.getBundle("device");
        if (bundle3 == null) {
            bundle3 = new Bundle();
        }
        bundle2.putBundle("device", bundle3);
        Bundle bundle4 = bundle3.getBundle("network");
        if (bundle4 == null) {
            bundle4 = new Bundle();
        }
        bundle3.putBundle("network", bundle4);
        bundle4.putInt("active_network_state", this.f);
        bundle4.putBoolean("active_network_metered", this.f8326e);
    }
}
