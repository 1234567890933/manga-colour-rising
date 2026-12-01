package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class g41 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f4698a;

    @Override // c.d.b.a.e.a.n81
    public final /* bridge */ /* synthetic */ void c(Bundle bundle) {
        Bundle bundle2 = bundle;
        if (this.f4698a.isEmpty()) {
            return;
        }
        bundle2.putBundle("installed_adapter_data", this.f4698a);
    }
}
