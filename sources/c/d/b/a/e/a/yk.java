package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.reflect.Method;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class yk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<ExecutorService> f8569a = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8570b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("gmpAppIdLock")
    public String f8571c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("gmpAppIdLock")
    public String f8572d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f8573e = new AtomicBoolean(false);
    public final AtomicInteger f = new AtomicInteger(-1);
    public final AtomicReference<Object> g = new AtomicReference<>(null);
    public final AtomicReference<Object> h = new AtomicReference<>(null);
    public final ConcurrentMap<String, Method> i = new ConcurrentHashMap(9);
    public final AtomicReference<ys> j = new AtomicReference<>(null);

    @GuardedBy("proxyReference")
    public final BlockingQueue<FutureTask<?>> k = new ArrayBlockingQueue(20);
    public final Object l = new Object();

    public static final boolean m(Context context) {
        o2<Boolean> o2Var = w2.Z;
        ct2 ct2Var = ct2.j;
        if (!((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            return false;
        }
        if (DynamiteModule.a(context, ModuleDescriptor.MODULE_ID) < ((Integer) ct2Var.f.a(w2.a0)).intValue()) {
            return false;
        }
        if (((Boolean) ct2Var.f.a(w2.b0)).booleanValue()) {
            try {
                context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                return false;
            } catch (ClassNotFoundException unused) {
            }
        }
        return true;
    }

    public final void a(String str, boolean z) {
        if (this.f8573e.get()) {
            return;
        }
        StringBuilder sb = new StringBuilder(str.length() + 30);
        sb.append("Invoke Firebase method ");
        sb.append(str);
        sb.append(" error.");
        b.v.c.t1(sb.toString());
        if (z) {
            b.v.c.t1("The Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires the latest Firebase SDK jar, but Firebase SDK is either missing or out of date");
            this.f8573e.set(true);
        }
    }

    public final ExecutorService b() {
        if (this.f8569a.get() == null) {
            o2<Integer> o2Var = w2.Y;
            ct2 ct2Var = ct2.j;
            this.f8569a.compareAndSet(null, new ThreadPoolExecutor(((Integer) ct2Var.f.a(o2Var)).intValue(), ((Integer) ct2Var.f.a(o2Var)).intValue(), 1L, TimeUnit.MINUTES, new LinkedBlockingQueue(), new vk(this)));
        }
        return this.f8569a.get();
    }

    public final boolean c(Context context, String str, AtomicReference<Object> atomicReference, boolean z) {
        if (atomicReference.get() == null) {
            try {
                atomicReference.compareAndSet(null, context.getClassLoader().loadClass(str).getDeclaredMethod("getInstance", Context.class).invoke(null, context));
            } catch (Exception unused) {
                a("getInstance", z);
                return false;
            }
        }
        return true;
    }

    public final void d(final String str, final xk xkVar) {
        synchronized (this.j) {
            FutureTask<?> futureTask = new FutureTask<>(new Runnable(this, xkVar, str) { // from class: c.d.b.a.e.a.lk

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final yk f5874b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final xk f5875c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final String f5876d;

                {
                    this.f5874b = this;
                    this.f5875c = xkVar;
                    this.f5876d = str;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    yk ykVar = this.f5874b;
                    xk xkVar2 = this.f5875c;
                    String str2 = this.f5876d;
                    if (ykVar.j.get() != null) {
                        try {
                            xkVar2.a(ykVar.j.get());
                        } catch (Exception unused) {
                            ykVar.a(str2, false);
                        }
                    }
                }
            }, null);
            if (this.j.get() != null) {
                futureTask.run();
            } else {
                this.k.offer(futureTask);
            }
        }
    }

    public final <T> T e(String str, T t, wk<T> wkVar) {
        synchronized (this.j) {
            if (this.j.get() != null) {
                try {
                    return wkVar.a(this.j.get());
                } catch (Exception unused) {
                    a(str, false);
                }
            }
            return t;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0055  */
    public final boolean f(Context context) {
        o2<Boolean> o2Var = w2.S;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue() && !this.f8573e.get()) {
            if (((Boolean) ct2Var.f.a(w2.c0)).booleanValue()) {
                return true;
            }
            if (this.f.get() == -1) {
                im imVar = ct2Var.f3976a;
                if (im.f(context, 12451000)) {
                    this.f.set(1);
                } else {
                    im imVar2 = ct2Var.f3976a;
                    if (im.g(context)) {
                        b.v.c.t1("Google Play Service is out of date, the Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires updated Google Play Service.");
                        this.f.set(0);
                    } else {
                        this.f.set(1);
                    }
                }
            }
            if (this.f.get() == 1) {
                return true;
            }
        }
        return false;
    }

    public final String g(Context context) {
        if (!f(context)) {
            return null;
        }
        synchronized (this.f8570b) {
            String str = this.f8571c;
            if (str != null) {
                return str;
            }
            this.f8571c = m(context) ? (String) e("getGmpAppId", this.f8571c, rk.f7110a) : (String) q("getGmpAppId", context);
            return this.f8571c;
        }
    }

    public final String h(final Context context) {
        if (!f(context)) {
            return null;
        }
        long jLongValue = ((Long) ct2.j.f.a(w2.X)).longValue();
        if (m(context)) {
            try {
                return jLongValue < 0 ? (String) e("getAppInstanceId", null, sk.f7307a) : (String) b().submit(new Callable(this) { // from class: c.d.b.a.e.a.tk

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final yk f7507a;

                    {
                        this.f7507a = this;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return (String) this.f7507a.e("getAppInstanceId", null, mk.f6078a);
                    }
                }).get(jLongValue, TimeUnit.MILLISECONDS);
            } catch (TimeoutException unused) {
                return "TIME_OUT";
            } catch (Exception unused2) {
                return null;
            }
        }
        if (jLongValue < 0) {
            return (String) q("getAppInstanceId", context);
        }
        try {
            return (String) b().submit(new Callable(this, context) { // from class: c.d.b.a.e.a.uk

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final yk f7717a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final Context f7718b;

                {
                    this.f7717a = this;
                    this.f7718b = context;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return (String) this.f7717a.q("getAppInstanceId", this.f7718b);
                }
            }).get(jLongValue, TimeUnit.MILLISECONDS);
        } catch (TimeoutException unused3) {
            return "TIME_OUT";
        } catch (Exception unused4) {
            return null;
        }
    }

    public final String i(Context context) {
        if (!f(context)) {
            return null;
        }
        if (m(context)) {
            Long l = (Long) e("getAdEventId", null, ik.f5207a);
            if (l != null) {
                return Long.toString(l.longValue());
            }
            return null;
        }
        Object objQ = q("generateEventId", context);
        if (objQ != null) {
            return objQ.toString();
        }
        return null;
    }

    public final void j(Context context, String str) {
        n(context, "_ac", str, null);
    }

    public final void k(Context context, String str) {
        n(context, "_ai", str, null);
    }

    public final void l(Context context, String str, String str2, String str3, int i) {
        if (f(context)) {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str2);
            bundle.putString("reward_type", str3);
            bundle.putInt("reward_value", i);
            n(context, "_ar", str, bundle);
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 75);
            sb.append("Log a Firebase reward video event, reward type: ");
            sb.append(str3);
            sb.append(", reward value: ");
            sb.append(i);
            b.v.c.w0(sb.toString());
        }
    }

    public final void n(Context context, final String str, String str2, Bundle bundle) {
        if (f(context)) {
            final Bundle bundle2 = new Bundle();
            try {
                bundle2.putLong("_aeid", Long.parseLong(str2));
            } catch (NullPointerException | NumberFormatException e2) {
                String strValueOf = String.valueOf(str2);
                b.v.c.p1(strValueOf.length() != 0 ? "Invalid event ID: ".concat(strValueOf) : new String("Invalid event ID: "), e2);
            }
            if ("_ac".equals(str)) {
                bundle2.putInt("_r", 1);
            }
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            if (m(context)) {
                d("logEventInternal", new xk(str, bundle2) { // from class: c.d.b.a.e.a.kk

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final String f5659a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final Bundle f5660b;

                    {
                        this.f5659a = str;
                        this.f5660b = bundle2;
                    }

                    @Override // c.d.b.a.e.a.xk
                    public final void a(ys ysVar) {
                        ysVar.S("am", this.f5659a, this.f5660b);
                    }
                });
                return;
            }
            if (c(context, "com.google.android.gms.measurement.AppMeasurement", this.g, true)) {
                Method declaredMethod = this.i.get("logEventInternal");
                if (declaredMethod == null) {
                    try {
                        declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod("logEventInternal", String.class, String.class, Bundle.class);
                        this.i.put("logEventInternal", declaredMethod);
                    } catch (Exception unused) {
                        a("logEventInternal", true);
                        declaredMethod = null;
                    }
                }
                try {
                    declaredMethod.invoke(this.g.get(), "am", str, bundle2);
                } catch (Exception unused2) {
                    a("logEventInternal", true);
                }
            }
        }
    }

    public final Method o(Context context, String str) {
        Method method = this.i.get(str);
        if (method != null) {
            return method;
        }
        try {
            Method declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str, new Class[0]);
            this.i.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception unused) {
            a(str, false);
            return null;
        }
    }

    public final void p(Context context, String str, String str2) {
        if (c(context, "com.google.android.gms.measurement.AppMeasurement", this.g, true)) {
            Method declaredMethod = this.i.get(str2);
            if (declaredMethod == null) {
                try {
                    declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str2, String.class);
                    this.i.put(str2, declaredMethod);
                } catch (Exception unused) {
                    a(str2, false);
                    declaredMethod = null;
                }
            }
            try {
                declaredMethod.invoke(this.g.get(), str);
                StringBuilder sb = new StringBuilder(str2.length() + 37 + String.valueOf(str).length());
                sb.append("Invoke Firebase method ");
                sb.append(str2);
                sb.append(", Ad Unit Id: ");
                sb.append(str);
                b.v.c.w0(sb.toString());
            } catch (Exception unused2) {
                a(str2, false);
            }
        }
    }

    public final Object q(String str, Context context) {
        if (!c(context, "com.google.android.gms.measurement.AppMeasurement", this.g, true)) {
            return null;
        }
        try {
            return o(context, str).invoke(this.g.get(), new Object[0]);
        } catch (Exception unused) {
            a(str, true);
            return null;
        }
    }
}
