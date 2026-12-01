package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class bi {
    public int A;
    public final String B;
    public boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3724e;
    public int f;
    public String g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public int l;
    public double m;
    public boolean n;
    public String o;
    public String p;
    public final boolean q;
    public final boolean r;
    public final String s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final String w;
    public final String x;
    public float y;
    public int z;

    /* JADX WARN: Code duplicated, block: B:20:0x008f  */
    public bi(Context context) {
        String string;
        DisplayMetrics displayMetrics;
        ActivityInfo activityInfo;
        PackageManager packageManager = context.getPackageManager();
        b(context);
        c(context);
        d(context);
        Locale locale = Locale.getDefault();
        this.q = e(packageManager, "geo:0,0?q=donuts") != null;
        this.r = e(packageManager, "http://www.google.com") != null;
        this.s = locale.getCountry();
        im imVar = ct2.j.f3976a;
        this.t = im.e();
        this.u = b.v.c.K(context);
        this.v = b.v.c.y0(context);
        this.w = locale.getLanguage();
        ResolveInfo resolveInfoE = e(packageManager, "market://details?id=com.google.android.gms.ads");
        String string2 = null;
        if (resolveInfoE == null || (activityInfo = resolveInfoE.activityInfo) == null) {
            string = null;
        } else {
            try {
                PackageInfo packageInfoB = c.d.b.a.b.l.b.a(context).b(activityInfo.packageName, 0);
                if (packageInfoB != null) {
                    int i = packageInfoB.versionCode;
                    String str = activityInfo.packageName;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
                    sb.append(i);
                    sb.append(".");
                    sb.append(str);
                    string = sb.toString();
                } else {
                    string = null;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        this.x = string;
        try {
            PackageInfo packageInfo = c.d.b.a.b.l.b.a(context).f3355a.getPackageManager().getPackageInfo("com.android.vending", 128);
            if (packageInfo != null) {
                int i2 = packageInfo.versionCode;
                String str2 = packageInfo.packageName;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 12);
                sb2.append(i2);
                sb2.append(".");
                sb2.append(str2);
                string2 = sb2.toString();
            }
        } catch (Exception unused2) {
        }
        this.B = string2;
        Resources resources = context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return;
        }
        this.y = displayMetrics.density;
        this.z = displayMetrics.widthPixels;
        this.A = displayMetrics.heightPixels;
    }

    public bi(Context context, ci ciVar) {
        b(context);
        c(context);
        d(context);
        this.o = Build.FINGERPRINT;
        this.p = Build.DEVICE;
        this.C = q3.a(context);
        this.q = ciVar.f3892a;
        this.r = ciVar.f3893b;
        this.s = ciVar.f3894c;
        this.t = ciVar.f3895d;
        this.u = ciVar.f3896e;
        this.v = ciVar.f;
        this.w = ciVar.g;
        this.x = ciVar.h;
        this.B = ciVar.i;
        this.y = ciVar.l;
        this.z = ciVar.m;
        this.A = ciVar.n;
    }

    public static ResolveInfo e(PackageManager packageManager, String str) {
        try {
            return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536);
        } catch (Throwable th) {
            am amVar = c.d.b.a.a.v.u.B.g;
            ih.c(amVar.f3527e, amVar.f).a(th, "DeviceInfo.getResolveInfo");
            return null;
        }
    }

    public final ci a() {
        return new ci(this.q, this.r, this.g, this.s, this.t, this.u, this.v, this.w, this.x, this.B, this.h, this.i, this.y, this.z, this.A, this.o, this.p);
    }

    public final void b(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null) {
            try {
                this.f3720a = audioManager.getMode();
                this.f3721b = audioManager.isMusicActive();
                this.f3722c = audioManager.isSpeakerphoneOn();
                this.f3723d = audioManager.getStreamVolume(3);
                this.f3724e = audioManager.getRingerMode();
                this.f = audioManager.getStreamVolume(2);
                return;
            } catch (Throwable th) {
                am amVar = c.d.b.a.a.v.u.B.g;
                ih.c(amVar.f3527e, amVar.f).a(th, "DeviceInfo.gatherAudioInfo");
            }
        }
        this.f3720a = -2;
        this.f3721b = false;
        this.f3722c = false;
        this.f3723d = 0;
        this.f3724e = 2;
        this.f = 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0031  */
    @TargetApi(16)
    public final void c(Context context) {
        int networkType;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.g = telephonyManager.getNetworkOperator();
        if (b.v.c.G()) {
            if (((Boolean) ct2.j.f.a(w2.U4)).booleanValue()) {
                networkType = 0;
            } else {
                networkType = telephonyManager.getNetworkType();
            }
        } else {
            networkType = telephonyManager.getNetworkType();
        }
        this.i = networkType;
        this.j = telephonyManager.getPhoneType();
        this.h = -2;
        this.k = false;
        this.l = -1;
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        if (c.d.b.a.a.v.b.g1.c(context, "android.permission.ACCESS_NETWORK_STATE")) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                this.h = activeNetworkInfo.getType();
                this.l = activeNetworkInfo.getDetailedState().ordinal();
            } else {
                this.h = -1;
            }
            this.k = connectivityManager.isActiveNetworkMetered();
        }
    }

    public final void d(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            this.m = -1.0d;
            this.n = false;
        } else {
            int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
            this.m = intentRegisterReceiver.getIntExtra("level", -1) / intentRegisterReceiver.getIntExtra("scale", -1);
            this.n = intExtra == 2 || intExtra == 5;
        }
    }
}
