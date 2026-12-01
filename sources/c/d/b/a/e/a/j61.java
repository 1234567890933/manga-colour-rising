package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class j61 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5331a;

    public j61(String str) {
        this.f5331a = str;
    }

    @Override // c.d.b.a.e.a.n81
    public final /* bridge */ /* synthetic */ void c(Bundle bundle) {
        Bundle bundle2 = bundle;
        if (this.f5331a.isEmpty()) {
            return;
        }
        bundle2.putString("inspector_extras", this.f5331a);
    }
}
