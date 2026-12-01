package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class l71 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f5784a;

    public l71(Bundle bundle) {
        this.f5784a = bundle;
    }

    @Override // c.d.b.a.e.a.n81
    public final /* bridge */ /* synthetic */ void c(Bundle bundle) {
        Bundle bundle2 = bundle;
        Bundle bundle3 = this.f5784a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
    }
}
