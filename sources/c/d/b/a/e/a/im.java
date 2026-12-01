package c.d.b.a.e.a;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class im {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Handler f5220b = new op1(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f5221c = c.d.b.a.a.h.class.getName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f5222d = c.d.b.a.a.w.a.class.getName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f5223e = c.d.b.a.a.s.a.class.getName();
    public static final String f = c.d.b.a.a.s.b.class.getName();
    public static final String g = c.d.b.a.a.b0.a.class.getName();
    public static final String h = c.d.b.a.a.d.class.getName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f5224a = -1.0f;

    public static String b(String str) {
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(str.getBytes());
                return String.format(Locale.US, "%032X", new BigInteger(1, messageDigest.digest()));
            } catch (ArithmeticException unused) {
                return null;
            } catch (NoSuchAlgorithmException unused2) {
            }
        }
        return null;
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(n4.f6190d.d());
    }

    public static final int d(DisplayMetrics displayMetrics, int i) {
        return (int) TypedValue.applyDimension(1, i, displayMetrics);
    }

    public static final boolean e() {
        return Build.DEVICE.startsWith("generic");
    }

    public static final boolean f(Context context, int i) {
        return c.d.b.a.b.d.f3267b.b(context, i) == 0;
    }

    public static final boolean g(Context context) {
        int iB = c.d.b.a.b.d.f3267b.b(context, 12451000);
        return iB == 0 || iB == 2;
    }

    public static final boolean h() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static final int i(DisplayMetrics displayMetrics, int i) {
        return Math.round(i / displayMetrics.density);
    }

    public static final void j(Context context, String str, String str2, Bundle bundle, hm hmVar) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        bundle.putString("os", Build.VERSION.RELEASE);
        bundle.putString("api", String.valueOf(Build.VERSION.SDK_INT));
        bundle.putString("appid", applicationContext.getPackageName());
        if (str == null) {
            int iA = c.d.b.a.b.d.f3267b.a(context);
            StringBuilder sb = new StringBuilder(23);
            sb.append(iA);
            sb.append(".210402000");
            str = sb.toString();
        }
        bundle.putString("js", str);
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("id", "gmob-apps");
        for (String str3 : bundle.keySet()) {
            builderAppendQueryParameter.appendQueryParameter(str3, bundle.getString(str3));
        }
        hmVar.g(builderAppendQueryParameter.toString());
    }

    public static final int k(Context context, int i) {
        return d(context.getResources().getDisplayMetrics(), i);
    }

    public static final String l(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        String string = contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id");
        if (string == null || e()) {
            string = "emulator";
        }
        return b(string);
    }

    public final int a(Context context, int i) {
        if (this.f5224a < 0.0f) {
            synchronized (this) {
                if (this.f5224a < 0.0f) {
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (windowManager == null) {
                        return 0;
                    }
                    Display defaultDisplay = windowManager.getDefaultDisplay();
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    defaultDisplay.getMetrics(displayMetrics);
                    this.f5224a = displayMetrics.density;
                }
            }
        }
        return Math.round(i / this.f5224a);
    }
}
