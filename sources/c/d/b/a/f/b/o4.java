package c.d.b.a.f.b;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w4 f9638a;

    public o4(w4 w4Var) {
        this.f9638a = w4Var;
    }

    public final void a(String str) {
        if (str == null || str.isEmpty()) {
            this.f9638a.l().j.a("Install Referrer Reporter was called with invalid app package name");
            return;
        }
        this.f9638a.n().b();
        if (!b()) {
            this.f9638a.l().l.a("Install Referrer Reporter is not available");
            return;
        }
        n4 n4Var = new n4(this, str);
        this.f9638a.n().b();
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        PackageManager packageManager = this.f9638a.f9794a.getPackageManager();
        if (packageManager == null) {
            this.f9638a.l().j.a("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
            return;
        }
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            this.f9638a.l().l.a("Play Service for fetching Install Referrer is unavailable on device");
            return;
        }
        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
        if (serviceInfo != null) {
            String str2 = serviceInfo.packageName;
            if (serviceInfo.name == null || !"com.android.vending".equals(str2) || !b()) {
                this.f9638a.l().i.a("Play Store version 8.3.73 or higher required for Install Referrer");
                return;
            }
            try {
                this.f9638a.l().n.b("Install Referrer Service is", c.d.b.a.b.j.a.b().a(this.f9638a.f9794a, new Intent(intent), n4Var, 1) ? "available" : "not available");
            } catch (Exception e2) {
                this.f9638a.l().f.b("Exception occurred while binding to Install Referrer Service", e2.getMessage());
            }
        }
    }

    public final boolean b() {
        try {
            c.d.b.a.b.l.a aVarA = c.d.b.a.b.l.b.a(this.f9638a.f9794a);
            if (aVarA != null) {
                return aVarA.f3355a.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300;
            }
            this.f9638a.l().n.a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e2) {
            this.f9638a.l().n.b("Failed to retrieve Play Store version for Install Referrer", e2);
            return false;
        }
    }
}
