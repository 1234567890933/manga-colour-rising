package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class b61 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3644b;

    public b61(String str, boolean z) {
        this.f3643a = str;
        this.f3644b = z;
    }

    @Override // c.d.b.a.e.a.n81
    public final /* bridge */ /* synthetic */ void c(Bundle bundle) {
        Bundle bundle2 = bundle;
        bundle2.putString("gct", this.f3643a);
        if (this.f3644b) {
            bundle2.putString("de", "1");
        }
    }
}
