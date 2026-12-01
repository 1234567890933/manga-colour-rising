package c.d.b.a.e.a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class v81 implements o81<t81> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f7868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f7869b;

    public v81(dt1 dt1Var, Context context) {
        this.f7868a = dt1Var;
        this.f7869b = context;
    }

    public static ResolveInfo a(PackageManager packageManager, String str) {
        return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536);
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<t81> zza() {
        return this.f7868a.d(new Callable(this) { // from class: c.d.b.a.e.a.u81

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final v81 f7640a;

            {
                this.f7640a = this;
            }

            /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
            /* JADX WARN: Code duplicated, block: B:46:0x012f  */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String string;
                String string2;
                boolean zEquals;
                ActivityInfo activityInfo;
                v81 v81Var = this.f7640a;
                PackageManager packageManager = v81Var.f7869b.getPackageManager();
                Locale locale = Locale.getDefault();
                boolean z = v81.a(packageManager, "geo:0,0?q=donuts") != null;
                boolean z2 = v81.a(packageManager, "http://www.google.com") != null;
                String country = locale.getCountry();
                boolean zStartsWith = Build.DEVICE.startsWith("generic");
                boolean zK = b.v.c.K(v81Var.f7869b);
                boolean zY0 = b.v.c.y0(v81Var.f7869b);
                String language = locale.getLanguage();
                ArrayList arrayList = new ArrayList();
                if (Build.VERSION.SDK_INT >= 24) {
                    LocaleList localeList = LocaleList.getDefault();
                    for (int i = 0; i < localeList.size(); i++) {
                        arrayList.add(localeList.get(i).getLanguage());
                    }
                }
                Context context = v81Var.f7869b;
                ResolveInfo resolveInfoA = v81.a(packageManager, "market://details?id=com.google.android.gms.ads");
                if (resolveInfoA == null || (activityInfo = resolveInfoA.activityInfo) == null) {
                    string = null;
                } else {
                    try {
                        PackageInfo packageInfoB = c.d.b.a.b.l.b.a(context).b(activityInfo.packageName, 0);
                        if (packageInfoB != null) {
                            int i2 = packageInfoB.versionCode;
                            String str = activityInfo.packageName;
                            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
                            sb.append(i2);
                            sb.append(".");
                            sb.append(str);
                            string = sb.toString();
                        } else {
                            string = null;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                try {
                    PackageInfo packageInfo = c.d.b.a.b.l.b.a(v81Var.f7869b).f3355a.getPackageManager().getPackageInfo("com.android.vending", 128);
                    if (packageInfo != null) {
                        int i3 = packageInfo.versionCode;
                        String str2 = packageInfo.packageName;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 12);
                        sb2.append(i3);
                        sb2.append(".");
                        sb2.append(str2);
                        string2 = sb2.toString();
                    } else {
                        string2 = null;
                    }
                } catch (Exception unused2) {
                }
                String str3 = Build.FINGERPRINT;
                Context context2 = v81Var.f7869b;
                if (packageManager == null) {
                    zEquals = false;
                } else {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
                    ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
                    List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
                    if (listQueryIntentActivities == null || resolveInfoResolveActivity == null) {
                        zEquals = false;
                    } else {
                        for (int i4 = 0; i4 < listQueryIntentActivities.size(); i4++) {
                            if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i4).activityInfo.name)) {
                                zEquals = resolveInfoResolveActivity.activityInfo.packageName.equals(wh1.B(context2));
                            }
                        }
                        zEquals = false;
                    }
                }
                return new t81(z, z2, country, zStartsWith, zK, zY0, language, arrayList, string, string2, str3, zEquals, Build.MODEL, c.d.b.a.a.v.u.B.f3186e.i());
            }
        });
    }
}
