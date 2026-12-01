package c.d.b.a.b;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import java.util.Iterator;
import java.util.Objects;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f3266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f3267b;

    static {
        boolean z = f.f3269a;
        f3266a = 12451000;
        f3267b = new d();
    }

    public int a(@RecentlyNonNull Context context) {
        boolean z = f.f3269a;
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x01ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:113:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0193 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x007a  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:78:0x0123  */
    /* JADX WARN: Code duplicated, block: B:79:0x0125  */
    /* JADX WARN: Code duplicated, block: B:82:0x012a  */
    /* JADX WARN: Code duplicated, block: B:84:0x012e  */
    /* JADX WARN: Code duplicated, block: B:85:0x015e  */
    /* JADX WARN: Code duplicated, block: B:93:0x017a  */
    /* JADX WARN: Code duplicated, block: B:94:0x017c  */
    public int b(@RecentlyNonNull Context context, int i) {
        boolean z;
        boolean z2;
        String strValueOf;
        String str;
        PackageInfo packageInfo;
        Iterator<PackageInstaller.SessionInfo> it;
        int i2;
        int i3;
        ApplicationInfo applicationInfo;
        boolean z3 = f.f3269a;
        try {
            context.getResources().getString(R.string.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !f.f3271c.get()) {
            c.d.b.a.b.i.r.a(context);
            int i4 = c.d.b.a.b.i.r.f3334d;
            if (i4 == 0) {
                throw new GooglePlayServicesMissingManifestValueException();
            }
            if (i4 != 12451000) {
                throw new GooglePlayServicesIncorrectManifestValueException(i4);
            }
        }
        PackageManager packageManager = context.getPackageManager();
        if (b.v.c.f2124c == null) {
            b.v.c.f2124c = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        boolean z4 = false;
        if (b.v.c.f2124c.booleanValue()) {
            if (!(Build.VERSION.SDK_INT >= 24) || (b.v.c.y0(context) && !b.v.c.F())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            z2 = false;
        } else {
            if (b.v.c.f == null) {
                b.v.c.f = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
            }
            if (b.v.c.f.booleanValue()) {
                z2 = false;
            } else {
                z2 = true;
            }
        }
        b.v.c.b(i >= 0);
        String packageName = context.getPackageName();
        PackageManager packageManager2 = context.getPackageManager();
        int i5 = 9;
        if (z2) {
            try {
                packageInfo = packageManager2.getPackageInfo("com.android.vending", 8256);
            } catch (PackageManager.NameNotFoundException unused2) {
                strValueOf = String.valueOf(packageName);
                str = " requires the Google Play Store, but it is missing.";
            }
        } else {
            packageInfo = null;
        }
        try {
            PackageInfo packageInfo2 = packageManager2.getPackageInfo("com.google.android.gms", 64);
            g.a(context);
            if (g.d(packageInfo2, true)) {
                if (z2) {
                    Objects.requireNonNull(packageInfo, "null reference");
                    if (!g.d(packageInfo, true)) {
                        strValueOf = String.valueOf(packageName);
                        str = " requires Google Play Store, but its signature is invalid.";
                    } else if (z2 || packageInfo == null || packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                        i2 = packageInfo2.versionCode;
                        if (i2 == -1) {
                            i3 = -1;
                        } else {
                            i3 = i2 / 1000;
                        }
                        if (i3 < (i != -1 ? i / 1000 : -1)) {
                            StringBuilder sb = new StringBuilder(String.valueOf(packageName).length() + 82);
                            sb.append("Google Play services out of date for ");
                            sb.append(packageName);
                            sb.append(".  Requires ");
                            sb.append(i);
                            sb.append(" but found ");
                            sb.append(i2);
                            Log.w("GooglePlayServicesUtil", sb.toString());
                            i5 = 2;
                        } else {
                            applicationInfo = packageInfo2.applicationInfo;
                            if (applicationInfo == null) {
                                try {
                                    applicationInfo = packageManager2.getApplicationInfo("com.google.android.gms", 0);
                                } catch (PackageManager.NameNotFoundException e2) {
                                    Log.wtf("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info."), e2);
                                    i5 = 1;
                                }
                            }
                            if (applicationInfo.enabled) {
                                i5 = 0;
                            } else {
                                i5 = 3;
                            }
                        }
                    } else {
                        strValueOf = String.valueOf(packageName);
                        str = " requires Google Play Store, but its signature doesn't match that of Google Play services.";
                    }
                } else {
                    if (z2) {
                    }
                    i2 = packageInfo2.versionCode;
                    if (i2 == -1) {
                        i3 = -1;
                    } else {
                        i3 = i2 / 1000;
                    }
                    if (i3 < (i != -1 ? i / 1000 : -1)) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(packageName).length() + 82);
                        sb2.append("Google Play services out of date for ");
                        sb2.append(packageName);
                        sb2.append(".  Requires ");
                        sb2.append(i);
                        sb2.append(" but found ");
                        sb2.append(i2);
                        Log.w("GooglePlayServicesUtil", sb2.toString());
                        i5 = 2;
                    } else {
                        applicationInfo = packageInfo2.applicationInfo;
                        if (applicationInfo == null) {
                            applicationInfo = packageManager2.getApplicationInfo("com.google.android.gms", 0);
                        }
                        if (applicationInfo.enabled) {
                            i5 = 3;
                        } else {
                            i5 = 0;
                        }
                    }
                }
                if (i5 != 18) {
                    z4 = true;
                } else if (i5 == 1) {
                    try {
                        it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
                        do {
                            if (it.hasNext()) {
                                z4 = context.getPackageManager().getApplicationInfo("com.google.android.gms", 8192).enabled;
                            }
                        } while (!"com.google.android.gms".equals(it.next().getAppPackageName()));
                        z4 = true;
                    } catch (PackageManager.NameNotFoundException | Exception unused3) {
                    }
                }
                if (z4) {
                    return 18;
                }
                return i5;
            }
            strValueOf = String.valueOf(packageName);
            str = " requires Google Play services, but their signature is invalid.";
            Log.w("GooglePlayServicesUtil", strValueOf.concat(str));
        } catch (PackageManager.NameNotFoundException unused4) {
            Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they are missing."));
        }
        if (i5 != 18) {
            z4 = true;
        } else if (i5 == 1) {
            it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            do {
                if (it.hasNext()) {
                    z4 = context.getPackageManager().getApplicationInfo("com.google.android.gms", 8192).enabled;
                }
            } while (!"com.google.android.gms".equals(it.next().getAppPackageName()));
            z4 = true;
        }
        if (z4) {
            return 18;
        }
        return i5;
    }
}
