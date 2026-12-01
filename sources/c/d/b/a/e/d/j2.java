package c.d.b.a.e.d;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile x2<Boolean> f9018a = w2.f9220b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f9019b = new Object();

    public static boolean a(Context context, Uri uri) {
        ProviderInfo providerInfoResolveContentProvider;
        boolean z;
        String authority = uri.getAuthority();
        boolean z2 = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            StringBuilder sb = new StringBuilder(String.valueOf(authority).length() + 91);
            sb.append(authority);
            sb.append(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported.");
            Log.e("PhenotypeClientHelper", sb.toString());
            return false;
        }
        if (!f9018a.b()) {
            synchronized (f9019b) {
                if (f9018a.b()) {
                    return f9018a.c().booleanValue();
                }
                if ("com.google.android.gms".equals(context.getPackageName()) || ((providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", 0)) != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName))) {
                    try {
                        z = (context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0;
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                    if (z) {
                        z2 = true;
                    }
                }
                f9018a = x2.a(Boolean.valueOf(z2));
            }
        }
        return f9018a.c().booleanValue();
    }
}
