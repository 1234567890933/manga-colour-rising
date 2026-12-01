package b.i.b;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f1360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f1361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f1362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f1363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f1364e;
    public static final Method f;
    public static final Handler g;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C0023c f1365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f1366c;

        public a(C0023c c0023c, Object obj) {
            this.f1365b = c0023c;
            this.f1366c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1365b.f1369b = this.f1366c;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Application f1367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C0023c f1368c;

        public b(Application application, C0023c c0023c) {
            this.f1367b = application;
            this.f1368c = c0023c;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1367b.unregisterActivityLifecycleCallbacks(this.f1368c);
        }
    }

    /* JADX INFO: renamed from: b.i.b.c$c, reason: collision with other inner class name */
    public static final class C0023c implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f1369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Activity f1370c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1371d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1372e = false;
        public boolean f = false;
        public boolean g = false;

        public C0023c(Activity activity) {
            this.f1370c = activity;
            this.f1371d = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f1370c == activity) {
                this.f1370c = null;
                this.f = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f || this.g || this.f1372e) {
                return;
            }
            Object obj = this.f1369b;
            int i = this.f1371d;
            boolean z = false;
            try {
                Object obj2 = c.f1362c.get(activity);
                if (obj2 == obj && activity.hashCode() == i) {
                    c.g.postAtFrontOfQueue(new d(c.f1361b.get(activity), obj2));
                    z = true;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while fetching field values", th);
            }
            if (z) {
                this.g = true;
                this.f1369b = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f1370c == activity) {
                this.f1372e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> cls;
        Field declaredField;
        Field declaredField2;
        Method declaredMethod;
        Method declaredMethod2;
        Class<?> cls2 = Boolean.TYPE;
        g = new Handler(Looper.getMainLooper());
        Method method = null;
        try {
            cls = Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            cls = null;
        }
        f1360a = cls;
        try {
            declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
        } catch (Throwable unused2) {
            declaredField = null;
        }
        f1361b = declaredField;
        try {
            declaredField2 = Activity.class.getDeclaredField("mToken");
            declaredField2.setAccessible(true);
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        f1362c = declaredField2;
        Class<?> cls3 = f1360a;
        if (cls3 == null) {
            declaredMethod = null;
        } else {
            try {
                declaredMethod = cls3.getDeclaredMethod("performStopActivity", IBinder.class, cls2, String.class);
                declaredMethod.setAccessible(true);
            } catch (Throwable unused4) {
                declaredMethod = null;
            }
        }
        f1363d = declaredMethod;
        Class<?> cls4 = f1360a;
        if (cls4 == null) {
            declaredMethod2 = null;
        } else {
            try {
                declaredMethod2 = cls4.getDeclaredMethod("performStopActivity", IBinder.class, cls2);
                declaredMethod2.setAccessible(true);
            } catch (Throwable unused5) {
                declaredMethod2 = null;
            }
        }
        f1364e = declaredMethod2;
        Class<?> cls5 = f1360a;
        if (a() && cls5 != null) {
            try {
                Method declaredMethod3 = cls5.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod3.setAccessible(true);
                method = declaredMethod3;
            } catch (Throwable unused6) {
            }
        }
        f = method;
    }

    public static boolean a() {
        int i = Build.VERSION.SDK_INT;
        return i == 26 || i == 27;
    }

    public static boolean b(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (a() && f == null) {
            return false;
        }
        if (f1364e == null && f1363d == null) {
            return false;
        }
        try {
            Object obj2 = f1362c.get(activity);
            if (obj2 == null || (obj = f1361b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            C0023c c0023c = new C0023c(activity);
            application.registerActivityLifecycleCallbacks(c0023c);
            g.post(new a(c0023c, obj2));
            try {
                if (a()) {
                    Method method = f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                g.post(new b(application, c0023c));
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
