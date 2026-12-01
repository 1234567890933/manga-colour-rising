package c.d.b.a.a.u;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import c.d.b.a.b.d;
import c.d.b.a.b.e;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    public c.d.b.a.b.a f3002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public c.d.b.a.e.b.b f3003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public boolean f3004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3005d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("mAutoDisconnectTaskLock")
    public b f3006e;

    @GuardedBy("this")
    public final Context f;
    public final boolean g;
    public final long h;

    /* JADX INFO: renamed from: c.d.b.a.a.u.a$a, reason: collision with other inner class name */
    public static final class C0078a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3008b;

        public C0078a(String str, boolean z) {
            this.f3007a = str;
            this.f3008b = z;
        }

        public final String toString() {
            String str = this.f3007a;
            boolean z = this.f3008b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(z);
            return sb.toString();
        }
    }

    public static class b extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference<a> f3009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f3010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CountDownLatch f3011d = new CountDownLatch(1);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f3012e = false;

        public b(a aVar, long j) {
            this.f3009b = new WeakReference<>(aVar);
            this.f3010c = j;
            start();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            a aVar;
            try {
                if (this.f3011d.await(this.f3010c, TimeUnit.MILLISECONDS) || (aVar = this.f3009b.get()) == null) {
                    return;
                }
                aVar.a();
                this.f3012e = true;
            } catch (InterruptedException unused) {
                a aVar2 = this.f3009b.get();
                if (aVar2 != null) {
                    aVar2.a();
                    this.f3012e = true;
                }
            }
        }
    }

    public a(Context context, long j, boolean z, boolean z2) {
        Context applicationContext;
        Objects.requireNonNull(context, "null reference");
        if (z && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f = context;
        this.f3004c = false;
        this.h = j;
        this.g = z2;
    }

    public static C0078a b(Context context) {
        float f;
        String string;
        c cVar = new c(context);
        boolean zA = cVar.a("gads:ad_id_app_context:enabled");
        try {
            SharedPreferences sharedPreferences = cVar.f3014a;
            f = sharedPreferences == null ? 0.0f : sharedPreferences.getFloat("gads:ad_id_app_context:ping_ratio", 0.0f);
        } catch (Throwable th) {
            Log.w("GmscoreFlag", "Error while reading from SharedPreferences ", th);
        }
        try {
            SharedPreferences sharedPreferences2 = cVar.f3014a;
            string = sharedPreferences2 == null ? "" : sharedPreferences2.getString("gads:ad_id_use_shared_preference:experiment_id", "");
        } catch (Throwable th2) {
            Log.w("GmscoreFlag", "Error while reading from SharedPreferences ", th2);
        }
        a aVar = new a(context, -1L, zA, cVar.a("gads:ad_id_use_persistent_service:enabled"));
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aVar.h(false);
            C0078a c0078aC = aVar.c();
            aVar.i(c0078aC, zA, f, SystemClock.elapsedRealtime() - jElapsedRealtime, string, null);
            aVar.a();
            return c0078aC;
        } catch (Throwable th3) {
            try {
                aVar.i(null, zA, f, -1L, string, th3);
                throw th3;
            } catch (Throwable th4) {
                aVar.a();
                throw th4;
            }
        }
    }

    public static boolean d(Context context) {
        c cVar = new c(context);
        a aVar = new a(context, -1L, cVar.a("gads:ad_id_app_context:enabled"), cVar.a("com.google.android.gms.ads.identifier.service.PERSISTENT_START"));
        try {
            aVar.h(false);
            return aVar.j();
        } finally {
            aVar.a();
        }
    }

    public static c.d.b.a.b.a e(Context context, boolean z) throws e, IOException {
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            int iB = d.f3267b.b(context, 12451000);
            if (iB != 0 && iB != 2) {
                throw new IOException("Google Play services not available");
            }
            String str = z ? "com.google.android.gms.ads.identifier.service.PERSISTENT_START" : "com.google.android.gms.ads.identifier.service.START";
            c.d.b.a.b.a aVar = new c.d.b.a.b.a();
            Intent intent = new Intent(str);
            intent.setPackage("com.google.android.gms");
            try {
                if (c.d.b.a.b.j.a.b().a(context, intent, aVar, 1)) {
                    return aVar;
                }
                throw new IOException("Connection failure");
            } catch (Throwable th) {
                throw new IOException(th);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            throw new e(9);
        }
    }

    public static c.d.b.a.e.b.b f(c.d.b.a.b.a aVar) throws IOException {
        try {
            IBinder iBinderA = aVar.a(10000L, TimeUnit.MILLISECONDS);
            int i = c.d.b.a.e.b.c.f8875b;
            IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            return iInterfaceQueryLocalInterface instanceof c.d.b.a.e.b.b ? (c.d.b.a.e.b.b) iInterfaceQueryLocalInterface : new c.d.b.a.e.b.d(iBinderA);
        } catch (InterruptedException unused) {
            throw new IOException("Interrupted exception");
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    public final void a() {
        b.v.c.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f == null || this.f3002a == null) {
                return;
            }
            try {
                if (this.f3004c) {
                    c.d.b.a.b.j.a.b().c(this.f, this.f3002a);
                }
            } catch (Throwable th) {
                Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
            }
            this.f3004c = false;
            this.f3003b = null;
            this.f3002a = null;
        }
    }

    public C0078a c() {
        C0078a c0078a;
        b.v.c.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f3004c) {
                Objects.requireNonNull(this.f3002a, "null reference");
                Objects.requireNonNull(this.f3003b, "null reference");
                c0078a = new C0078a(this.f3003b.Y(), this.f3003b.z2(true));
            } else {
                synchronized (this.f3005d) {
                    b bVar = this.f3006e;
                    if (bVar == null || !bVar.f3012e) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    h(false);
                    if (!this.f3004c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                    Objects.requireNonNull(this.f3002a, "null reference");
                    Objects.requireNonNull(this.f3003b, "null reference");
                    try {
                        c0078a = new C0078a(this.f3003b.Y(), this.f3003b.z2(true));
                    } catch (RemoteException e2) {
                        Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                        throw new IOException("Remote exception");
                    }
                } catch (Exception e3) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e3);
                }
            }
            throw th;
        }
        g();
        return c0078a;
    }

    public void finalize() throws Throwable {
        a();
        super.finalize();
    }

    public final void g() {
        synchronized (this.f3005d) {
            b bVar = this.f3006e;
            if (bVar != null) {
                bVar.f3011d.countDown();
                try {
                    this.f3006e.join();
                } catch (InterruptedException unused) {
                }
            }
            if (this.h > 0) {
                this.f3006e = new b(this, this.h);
            }
        }
    }

    public final void h(boolean z) {
        b.v.c.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f3004c) {
                a();
            }
            c.d.b.a.b.a aVarE = e(this.f, this.g);
            this.f3002a = aVarE;
            this.f3003b = f(aVarE);
            this.f3004c = true;
            if (z) {
                g();
            }
        }
    }

    public final boolean i(C0078a c0078a, boolean z, float f, long j, String str, Throwable th) {
        String str2;
        if (Math.random() > f) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("app_context", z ? "1" : "0");
        if (c0078a != null) {
            map.put("limit_ad_tracking", c0078a.f3008b ? "1" : "0");
        }
        if (c0078a != null && (str2 = c0078a.f3007a) != null) {
            map.put("ad_id_size", Integer.toString(str2.length()));
        }
        if (th != null) {
            map.put("error", th.getClass().getName());
        }
        if (str != null && !str.isEmpty()) {
            map.put("experiment_id", str);
        }
        map.put("tag", "AdvertisingIdClient");
        map.put("time_spent", Long.toString(j));
        new c.d.b.a.a.u.b(map).start();
        return true;
    }

    public final boolean j() {
        boolean zB;
        b.v.c.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f3004c) {
                Objects.requireNonNull(this.f3002a, "null reference");
                Objects.requireNonNull(this.f3003b, "null reference");
                zB = this.f3003b.b();
            } else {
                synchronized (this.f3005d) {
                    b bVar = this.f3006e;
                    if (bVar == null || !bVar.f3012e) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    h(false);
                    if (!this.f3004c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                    Objects.requireNonNull(this.f3002a, "null reference");
                    Objects.requireNonNull(this.f3003b, "null reference");
                    try {
                        zB = this.f3003b.b();
                    } catch (RemoteException e2) {
                        Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                        throw new IOException("Remote exception");
                    }
                } catch (Exception e3) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e3);
                }
            }
            throw th;
        }
        g();
        return zB;
    }
}
