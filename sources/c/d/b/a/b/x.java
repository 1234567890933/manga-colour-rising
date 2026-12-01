package c.d.b.a.b;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.util.Objects;
import java.util.concurrent.Callable;
import javax.annotation.CheckReturnValue;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f3367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v f3368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile c.d.b.a.b.i.q f3369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f3370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Context f3371e;

    static {
        new p(t.J1("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
        new q(t.J1("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
        f3367a = new r(t.J1("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
        f3368b = new s(t.J1("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
        f3370d = new Object();
    }

    public static void a() {
        c.d.b.a.b.i.q oVar;
        if (f3369c != null) {
            return;
        }
        Objects.requireNonNull(f3371e, "null reference");
        synchronized (f3370d) {
            try {
                if (f3369c == null) {
                    IBinder iBinderC = DynamiteModule.d(f3371e, DynamiteModule.f10654d, "com.google.android.gms.googlecertificates").c("com.google.android.gms.common.GoogleCertificatesImpl");
                    int i = c.d.b.a.b.i.p.f3330b;
                    if (iBinderC == null) {
                        oVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderC.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                        oVar = iInterfaceQueryLocalInterface instanceof c.d.b.a.b.i.q ? (c.d.b.a.b.i.q) iInterfaceQueryLocalInterface : new c.d.b.a.b.i.o(iBinderC);
                    }
                    f3369c = oVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static f0 b(final String str, final t tVar, final boolean z, boolean z2) {
        try {
            a();
            Objects.requireNonNull(f3371e, "null reference");
            try {
                return f3369c.u0(new c0(str, tVar, z, z2), new c.d.b.a.c.b(f3371e.getPackageManager())) ? f0.f3272d : new e0(new Callable(z, str, tVar) { // from class: c.d.b.a.b.o

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final boolean f3358a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final String f3359b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final t f3360c;

                    {
                        this.f3358a = z;
                        this.f3359b = str;
                        this.f3360c = tVar;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        boolean z3 = this.f3358a;
                        String str2 = this.f3359b;
                        t tVar2 = this.f3360c;
                        String str3 = true != (!z3 && x.b(str2, tVar2, true, false).f3273a) ? "not allowed" : "debug cert rejected";
                        MessageDigest messageDigestA = c.d.b.a.b.k.a.a("SHA-1");
                        Objects.requireNonNull(messageDigestA, "null reference");
                        return String.format("%s: pkg=%s, sha1=%s, atk=%s, ver=%s", str3, str2, c.d.b.a.b.k.e.a(messageDigestA.digest(tVar2.h0())), Boolean.valueOf(z3), "12451000.false");
                    }
                });
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return f0.c("module call", e2);
            }
        } catch (DynamiteModule.a e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            String strValueOf = String.valueOf(e3.getMessage());
            return f0.c(strValueOf.length() != 0 ? "module init: ".concat(strValueOf) : new String("module init: "), e3);
        }
    }
}
