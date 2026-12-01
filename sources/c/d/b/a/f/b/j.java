package c.d.b.a.f.b;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.content.pm.PackageManager;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class j extends t5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f9495e;
    public AccountManager f;
    public Boolean g;
    public long h;

    public j(w4 w4Var) {
        super(w4Var);
    }

    @Override // c.d.b.a.f.b.t5
    public final boolean r() {
        Calendar calendar = Calendar.getInstance();
        this.f9493c = TimeUnit.MINUTES.convert(calendar.get(16) + calendar.get(15), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        StringBuilder sb = new StringBuilder(String.valueOf(lowerCase2).length() + String.valueOf(lowerCase).length() + 1);
        sb.append(lowerCase);
        sb.append("-");
        sb.append(lowerCase2);
        this.f9494d = sb.toString();
        return false;
    }

    public final boolean s(Context context) {
        if (this.f9495e == null) {
            this.f9495e = Boolean.FALSE;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    packageManager.getPackageInfo("com.google.android.gms", 128);
                    this.f9495e = Boolean.TRUE;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return this.f9495e.booleanValue();
    }

    public final long t() {
        j();
        return this.f9493c;
    }

    public final String u() {
        j();
        return this.f9494d;
    }

    public final long v() {
        b();
        return this.h;
    }

    public final boolean w() {
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        b();
        long jA = this.f9757a.n.a();
        if (jA - this.h > 86400000) {
            this.g = null;
        }
        Boolean bool3 = this.g;
        if (bool3 != null) {
            return bool3.booleanValue();
        }
        if (b.i.c.a.a(this.f9757a.f9794a, "android.permission.GET_ACCOUNTS") != 0) {
            l().j.a("Permission error checking for dasher/unicorn accounts");
        } else {
            if (this.f == null) {
                this.f = AccountManager.get(this.f9757a.f9794a);
            }
            try {
                Account[] result = this.f.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
                if (result != null && result.length > 0) {
                    this.g = bool;
                    this.h = jA;
                    return true;
                }
                Account[] result2 = this.f.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
                if (result2 != null && result2.length > 0) {
                    this.g = bool;
                    this.h = jA;
                    return true;
                }
            } catch (AuthenticatorException | OperationCanceledException | IOException e2) {
                l().g.b("Exception checking account types", e2);
            }
        }
        this.h = jA;
        this.g = bool2;
        return false;
    }
}
