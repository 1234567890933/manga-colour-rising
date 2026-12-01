package c.d.b.a.e.d;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import c.d.b.a.e.a.wh1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public static volatile g i;
    public static Boolean j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.b.k.b f8961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f8962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.d.b.a.f.a.a f8963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8964e;
    public boolean f;
    public String g;
    public volatile gc h;

    public abstract class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f8965b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f8966c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f8967d;

        public a(boolean z) {
            this.f8965b = g.this.f8961b.a();
            this.f8966c = g.this.f8961b.c();
            this.f8967d = z;
        }

        public abstract void a();

        public void b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.f) {
                b();
                return;
            }
            try {
                a();
            } catch (Exception e2) {
                g.this.d(e2, false, this.f8967d);
                b();
            }
        }
    }

    public class b implements Application.ActivityLifecycleCallbacks {
        public b() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            g gVar = g.this;
            gVar.f8962c.execute(new e0(this, bundle, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            g gVar = g.this;
            gVar.f8962c.execute(new j0(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            g gVar = g.this;
            gVar.f8962c.execute(new f0(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            g gVar = g.this;
            gVar.f8962c.execute(new g0(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            ec ecVar = new ec();
            g gVar = g.this;
            gVar.f8962c.execute(new h0(this, activity, ecVar));
            Bundle bundleP1 = ecVar.P1(50L);
            if (bundleP1 != null) {
                bundle.putAll(bundleP1);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            g gVar = g.this;
            gVar.f8962c.execute(new d0(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            g gVar = g.this;
            gVar.f8962c.execute(new i0(this, activity));
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    public g(Context context, String str, String str2, String str3, Bundle bundle) {
        boolean z;
        boolean z2;
        boolean z3;
        this.f8960a = (str == null || !h(str2, str3)) ? "FA" : str;
        this.f8961b = c.d.b.a.b.k.d.f3350a;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new o());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f8962c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f8963d = new c.d.b.a.f.a.a(this);
        new ArrayList();
        try {
            z = wh1.C(context, "google_app_id") != null;
        } catch (IllegalStateException unused) {
        }
        if (z) {
            try {
                Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
                z2 = true;
            } catch (ClassNotFoundException unused2) {
                z2 = false;
            }
            if (z2) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = true;
        }
        if (!z3) {
            this.g = null;
            this.f = true;
            Log.w(this.f8960a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
            return;
        }
        if (h(str2, str3)) {
            this.g = str2;
        } else {
            this.g = "fa";
            if (str2 == null || str3 == null) {
                if ((str2 == null) ^ (str3 == null)) {
                    Log.w(this.f8960a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.f8960a, "Deferring to Google Analytics for Firebase for event data collection. https://goo.gl/J1sWQy");
            }
        }
        this.f8962c.execute(new j(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f8960a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new b());
        }
    }

    public static g b(Context context, String str, String str2, String str3, Bundle bundle) {
        Objects.requireNonNull(context, "null reference");
        if (i == null) {
            synchronized (g.class) {
                if (i == null) {
                    i = new g(context, str, str2, str3, bundle);
                }
            }
        }
        return i;
    }

    public static void g(Context context) {
        boolean z;
        Bundle bundle;
        Boolean bool = Boolean.TRUE;
        synchronized (g.class) {
            try {
                if (j == null) {
                    b.v.c.f("app_measurement_internal_disable_startup_flags");
                    try {
                        ApplicationInfo applicationInfoA = c.d.b.a.b.l.b.a(context).a(context.getPackageName(), 128);
                        z = (applicationInfoA == null || (bundle = applicationInfoA.metaData) == null) ? false : bundle.getBoolean("app_measurement_internal_disable_startup_flags");
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                    if (z) {
                        j = bool;
                    } else {
                        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
                        j = Boolean.valueOf(sharedPreferences.getBoolean("allow_remote_dynamite", true));
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.remove("allow_remote_dynamite");
                        editorEdit.apply();
                    }
                }
            } catch (Exception e2) {
                Log.e("FA", "Exception reading flag from SharedPreferences.", e2);
                j = bool;
            }
        }
    }

    public static boolean h(String str, String str2) {
        boolean z;
        if (str2 != null && str != null) {
            try {
                Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
                z = true;
            } catch (ClassNotFoundException unused) {
                z = false;
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }

    public final Bundle a(Bundle bundle, boolean z) {
        ec ecVar = new ec();
        this.f8962c.execute(new y(this, bundle, ecVar));
        if (z) {
            return ecVar.P1(5000L);
        }
        return null;
    }

    public final Map<String, Object> c(String str, String str2, boolean z) {
        ec ecVar = new ec();
        this.f8962c.execute(new w(this, str, str2, z, ecVar));
        Bundle bundleP1 = ecVar.P1(5000L);
        if (bundleP1 == null || bundleP1.size() == 0) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap(bundleP1.size());
        for (String str3 : bundleP1.keySet()) {
            Object obj = bundleP1.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    public final void d(Exception exc, boolean z, boolean z2) {
        this.f |= z;
        if (z) {
            Log.w(this.f8960a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            this.f8962c.execute(new z(this, "Error with data collection. Data lost.", exc));
        }
        Log.w(this.f8960a, "Error with data collection. Data lost.", exc);
    }

    public final void e(String str, String str2, Bundle bundle) {
        this.f8962c.execute(new c0(this, null, str, str2, bundle, true, true));
    }

    public final List<Bundle> f(String str, String str2) {
        ec ecVar = new ec();
        this.f8962c.execute(new k(this, str, str2, ecVar));
        List<Bundle> list = (List) ec.h0(ecVar.P1(5000L), List.class);
        return list == null ? Collections.emptyList() : list;
    }

    public final int i(String str) {
        ec ecVar = new ec();
        this.f8962c.execute(new a0(this, str, ecVar));
        Integer num = (Integer) ec.h0(ecVar.P1(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final long j() {
        ec ecVar = new ec();
        this.f8962c.execute(new u(this, ecVar));
        Long l = (Long) ec.h0(ecVar.P1(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.f8961b.a()).nextLong();
        int i2 = this.f8964e + 1;
        this.f8964e = i2;
        return jNextLong + ((long) i2);
    }
}
