package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class d71 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4045a;

    public d71(String str) {
        this.f4045a = str;
    }

    @Override // c.d.b.a.e.a.n81
    public final void c(Bundle bundle) {
        Bundle bundle2 = bundle;
        String str = this.f4045a;
        if (str != null) {
            bundle2.putString("omid_v", str);
        }
    }
}
