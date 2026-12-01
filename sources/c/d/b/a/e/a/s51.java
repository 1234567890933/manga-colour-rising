package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class s51 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f7219c;

    public /* synthetic */ s51(String str, String str2, Bundle bundle) {
        this.f7217a = str;
        this.f7218b = str2;
        this.f7219c = bundle;
    }

    @Override // c.d.b.a.e.a.n81
    public final /* bridge */ /* synthetic */ void c(Bundle bundle) {
        Bundle bundle2 = bundle;
        bundle2.putString("consent_string", this.f7217a);
        bundle2.putString("fc_consent", this.f7218b);
        bundle2.putBundle("iab_consent_info", this.f7219c);
    }
}
