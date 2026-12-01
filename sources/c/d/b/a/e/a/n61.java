package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class n61 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f6204a;

    public n61(Bundle bundle) {
        this.f6204a = bundle;
    }

    @Override // c.d.b.a.e.a.n81
    public final /* bridge */ /* synthetic */ void c(Bundle bundle) {
        Bundle bundle2 = bundle;
        Bundle bundleJ0 = b.v.c.j0(bundle2, "device");
        bundleJ0.putBundle("android_mem_info", this.f6204a);
        bundle2.putBundle("device", bundleJ0);
    }
}
