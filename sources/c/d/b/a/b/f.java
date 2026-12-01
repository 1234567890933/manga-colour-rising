package c.d.b.a.b;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f3269a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f3270b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f3271c;

    static {
        new AtomicBoolean();
        f3271c = new AtomicBoolean();
    }

    @RecentlyNullable
    public static Context a(@RecentlyNonNull Context context) {
        try {
            return context.createPackageContext("com.google.android.gms", 3);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static boolean b(@RecentlyNonNull Context context) {
        try {
            if (!f3270b) {
                try {
                    PackageInfo packageInfo = c.d.b.a.b.l.b.a(context).f3355a.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                    g.a(context);
                    if (packageInfo == null || g.d(packageInfo, false) || !g.d(packageInfo, true)) {
                        f3269a = false;
                    } else {
                        f3269a = true;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e2);
                }
                f3270b = true;
            }
            return f3269a || !"user".equals(Build.TYPE);
        } catch (Throwable th) {
            f3270b = true;
            throw th;
        }
    }
}
