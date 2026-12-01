package c.d.b.a.b;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.Objects;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static g f3276c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f3278b;

    public g(@RecentlyNonNull Context context) {
        this.f3277a = context.getApplicationContext();
    }

    @RecentlyNonNull
    public static g a(@RecentlyNonNull Context context) {
        Objects.requireNonNull(context, "null reference");
        synchronized (g.class) {
            if (f3276c == null) {
                v vVar = x.f3367a;
                synchronized (x.class) {
                    if (x.f3371e == null) {
                        x.f3371e = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                f3276c = new g(context);
            }
        }
        return f3276c;
    }

    @Nullable
    public static final t c(PackageInfo packageInfo, t... tVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null) {
            return null;
        }
        if (signatureArr.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        u uVar = new u(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < tVarArr.length; i++) {
            if (tVarArr[i].equals(uVar)) {
                return tVarArr[i];
            }
        }
        return null;
    }

    public static final boolean d(@RecentlyNonNull PackageInfo packageInfo, boolean z) {
        if (packageInfo != null && packageInfo.signatures != null) {
            if ((z ? c(packageInfo, w.f3366a) : c(packageInfo, w.f3366a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x014f  */
    public boolean b(int i) {
        f0 f0VarB;
        int length;
        boolean zG;
        String str;
        f0 f0VarB2;
        ApplicationInfo applicationInfo;
        Throwable e2;
        String str2;
        String[] packagesForUid = this.f3277a.getPackageManager().getPackagesForUid(i);
        if (packagesForUid != null && (length = packagesForUid.length) != 0) {
            f0VarB = null;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    Objects.requireNonNull(f0VarB, "null reference");
                    break;
                }
                String str3 = packagesForUid[i2];
                f0 f0VarB3 = f0.f3272d;
                if (str3 == null) {
                    f0VarB = f0.b("null pkg");
                } else if (str3.equals(this.f3278b)) {
                    f0VarB = f0VarB3;
                } else {
                    v vVar = x.f3367a;
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            x.a();
                            zG = x.f3369c.g();
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th;
                        }
                    } catch (RemoteException | DynamiteModule.a e3) {
                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        zG = false;
                    }
                    if (zG) {
                        boolean zB = f.b(this.f3277a);
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                        try {
                            Objects.requireNonNull(x.f3371e, "null reference");
                            try {
                                x.a();
                                try {
                                    a0 a0VarC3 = x.f3369c.c3(new y(str3, zB, false, new c.d.b.a.c.b(x.f3371e), false));
                                    if (!a0VarC3.f3252b) {
                                        str2 = a0VarC3.f3253c;
                                        if (str2 == null) {
                                            str2 = "error checking package certificate";
                                        }
                                        if (b.v.c.B0(a0VarC3.f3254d) == 4) {
                                            e2 = new PackageManager.NameNotFoundException();
                                            f0VarB3 = f0.c(str2, e2);
                                        } else {
                                            f0VarB3 = f0.b(str2);
                                        }
                                    }
                                } catch (RemoteException e4) {
                                    e2 = e4;
                                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                                    str2 = "module call";
                                }
                            } catch (DynamiteModule.a e5) {
                                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e5);
                                String strValueOf = String.valueOf(e5.getMessage());
                                if (strValueOf.length() != 0) {
                                    str2 = "module init: ".concat(strValueOf);
                                    e2 = e5;
                                } else {
                                    e2 = e5;
                                    str2 = new String("module init: ");
                                }
                            }
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                        } catch (Throwable th2) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                            throw th2;
                        }
                    } else {
                        try {
                            PackageInfo packageInfo = this.f3277a.getPackageManager().getPackageInfo(str3, 64);
                            boolean zB2 = f.b(this.f3277a);
                            if (packageInfo == null) {
                                f0VarB3 = f0.b("null pkg");
                            } else {
                                Signature[] signatureArr = packageInfo.signatures;
                                if (signatureArr != null && signatureArr.length == 1) {
                                    u uVar = new u(packageInfo.signatures[0].toByteArray());
                                    String str4 = packageInfo.packageName;
                                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads3 = StrictMode.allowThreadDiskReads();
                                    try {
                                        f0VarB2 = x.b(str4, uVar, zB2, false);
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                        if (f0VarB2.f3273a && (applicationInfo = packageInfo.applicationInfo) != null && (applicationInfo.flags & 2) != 0) {
                                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads4 = StrictMode.allowThreadDiskReads();
                                            try {
                                                f0 f0VarB4 = x.b(str4, uVar, false, true);
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                str = f0VarB4.f3273a ? "debuggable release cert app rejected" : "single cert required";
                                            } catch (Throwable th3) {
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                throw th3;
                                            }
                                        }
                                        if (f0VarB2.f3273a) {
                                            this.f3278b = str3;
                                        }
                                        f0VarB = f0VarB2;
                                    } catch (Throwable th4) {
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                        throw th4;
                                    }
                                }
                                f0VarB3 = f0.b(str);
                            }
                        } catch (PackageManager.NameNotFoundException e6) {
                            f0VarB = f0.c(str3.length() != 0 ? "no pkg ".concat(str3) : new String("no pkg "), e6);
                        }
                    }
                    f0VarB2 = f0VarB3;
                    if (f0VarB2.f3273a) {
                        this.f3278b = str3;
                    }
                    f0VarB = f0VarB2;
                }
                if (f0VarB.f3273a) {
                    break;
                }
                i2++;
            }
        } else {
            f0VarB = f0.b("no pkgs");
        }
        if (!f0VarB.f3273a && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            if (f0VarB.f3275c != null) {
                Log.d("GoogleCertificatesRslt", f0VarB.a(), f0VarB.f3275c);
            } else {
                Log.d("GoogleCertificatesRslt", f0VarB.a());
            }
        }
        return f0VarB.f3273a;
    }
}
