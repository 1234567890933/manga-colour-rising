package c.d.b.a.e.a;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class h71 implements o81, n81 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ApplicationInfo f4934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PackageInfo f4935b;

    public h71(ApplicationInfo applicationInfo, PackageInfo packageInfo) {
        this.f4934a = applicationInfo;
        this.f4935b = packageInfo;
    }

    @Override // c.d.b.a.e.a.n81
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        Bundle bundle = (Bundle) obj;
        String str = this.f4934a.packageName;
        PackageInfo packageInfo = this.f4935b;
        Integer numValueOf = packageInfo == null ? null : Integer.valueOf(packageInfo.versionCode);
        bundle.putString("pn", str);
        if (numValueOf != null) {
            bundle.putInt("vc", numValueOf.intValue());
        }
        PackageInfo packageInfo2 = this.f4935b;
        String str2 = packageInfo2 != null ? packageInfo2.versionName : null;
        if (str2 != null) {
            bundle.putString("vnm", str2);
        }
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<n81<Bundle>> zza() {
        return hu0.a(this);
    }
}
