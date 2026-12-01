package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class z71 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f8703e;

    public z71(String str, String str2, String str3, String str4, Long l) {
        this.f8699a = str;
        this.f8700b = str2;
        this.f8701c = str3;
        this.f8702d = str4;
        this.f8703e = l;
    }

    @Override // c.d.b.a.e.a.n81
    public final void c(Bundle bundle) {
        Bundle bundle2 = bundle;
        String str = this.f8699a;
        if (str != null) {
            bundle2.putString("gmp_app_id", str);
        }
        String str2 = this.f8700b;
        if (str2 != null) {
            bundle2.putString("fbs_aiid", str2);
        }
        String str3 = this.f8701c;
        if (str3 != null) {
            bundle2.putString("fbs_aeid", str3);
        }
        String str4 = this.f8702d;
        if (str4 != null) {
            bundle2.putString("apm_id_origin", str4);
        }
        Long l = this.f8703e;
        if (l != null) {
            bundle2.putLong("sai_timeout", l.longValue());
        }
    }
}
