package c.d.b.a.e.a;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class ih implements kh {
    public static final Object f = new Object();
    public static kh g;
    public static kh h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5186b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final tm f5189e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5185a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakHashMap<Thread, Boolean> f5187c = new WeakHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ExecutorService f5188d = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public ih(Context context, tm tmVar) {
        this.f5186b = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f5189e = tmVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060 A[Catch: all -> 0x006b, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0015, B:10:0x0027, B:12:0x0036, B:13:0x0038, B:16:0x0041, B:20:0x0050, B:21:0x0051, B:22:0x0060, B:23:0x0067, B:14:0x0039, B:15:0x0040), top: B:29:0x0003, inners: #1 }] */
    public static kh c(Context context, tm tmVar) {
        synchronized (f) {
            if (h == null) {
                if (n4.f6191e.d().booleanValue()) {
                    if (((Boolean) ct2.j.f.a(w2.s4)).booleanValue()) {
                        h = new jh();
                    } else {
                        ih ihVar = new ih(context, tmVar);
                        Thread thread = Looper.getMainLooper().getThread();
                        if (thread != null) {
                            synchronized (ihVar.f5185a) {
                                ihVar.f5187c.put(thread, Boolean.TRUE);
                            }
                            thread.setUncaughtExceptionHandler(new hh(ihVar, thread.getUncaughtExceptionHandler()));
                        }
                        Thread.setDefaultUncaughtExceptionHandler(new gh(ihVar, Thread.getDefaultUncaughtExceptionHandler()));
                        h = ihVar;
                    }
                } else {
                    h = new jh();
                }
            }
        }
        return h;
    }

    @Override // c.d.b.a.e.a.kh
    public final void a(Throwable th, String str) {
        b(th, str, 1.0f);
    }

    @Override // c.d.b.a.e.a.kh
    public final void b(Throwable th, String str, float f2) {
        Throwable th2;
        String packageName;
        Handler handler = im.f5220b;
        boolean zC = false;
        if (n4.f.d().booleanValue()) {
            th2 = th;
        } else {
            LinkedList linkedList = new LinkedList();
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                linkedList.push(cause);
            }
            th2 = null;
            while (!linkedList.isEmpty()) {
                Throwable th3 = (Throwable) linkedList.pop();
                StackTraceElement[] stackTrace = th3.getStackTrace();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new StackTraceElement(th3.getClass().getName(), "<filtered>", "<filtered>", 1));
                boolean z = false;
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (im.c(stackTraceElement.getClassName())) {
                        arrayList.add(stackTraceElement);
                        z = true;
                    } else {
                        String className = stackTraceElement.getClassName();
                        if (TextUtils.isEmpty(className) || (!className.startsWith("android.") && !className.startsWith("java."))) {
                            stackTraceElement = new StackTraceElement("<filtered>", "<filtered>", "<filtered>", 1);
                        }
                        arrayList.add(stackTraceElement);
                    }
                }
                if (z) {
                    Throwable th4 = th2 == null ? new Throwable(th3.getMessage()) : new Throwable(th3.getMessage(), th2);
                    th4.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                    th2 = th4;
                }
            }
        }
        if (th2 == null) {
            return;
        }
        String name = th.getClass().getName();
        StringWriter stringWriter = new StringWriter();
        e32.f4247a.c(th, new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        double d2 = f2;
        double dRandom = Math.random();
        int i = f2 > 0.0f ? (int) (1.0f / f2) : 1;
        if (dRandom < d2) {
            ArrayList<String> arrayList2 = new ArrayList();
            try {
                zC = c.d.b.a.b.l.b.a(this.f5186b).c();
            } catch (Throwable th5) {
                b.v.c.p1("Error fetching instant app info", th5);
            }
            try {
                packageName = this.f5186b.getPackageName();
            } catch (Throwable unused) {
                b.v.c.t1("Cannot obtain package name, proceeding.");
                packageName = "unknown";
            }
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("is_aia", Boolean.toString(zC)).appendQueryParameter("id", "gmob-apps-report-exception").appendQueryParameter("os", Build.VERSION.RELEASE).appendQueryParameter("api", String.valueOf(Build.VERSION.SDK_INT));
            String str2 = Build.MANUFACTURER;
            String strG = Build.MODEL;
            if (!strG.startsWith(str2)) {
                strG = c.a.a.a.a.g(new StringBuilder(String.valueOf(str2).length() + 1 + strG.length()), str2, " ", strG);
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("device", strG).appendQueryParameter("js", this.f5189e.f7519b).appendQueryParameter("appid", packageName).appendQueryParameter("exceptiontype", name).appendQueryParameter("stacktrace", string).appendQueryParameter("eids", TextUtils.join(",", w2.b())).appendQueryParameter("exceptionkey", str).appendQueryParameter("cl", "366527430").appendQueryParameter("rc", "dev").appendQueryParameter("sampling_rate", Integer.toString(i)).appendQueryParameter("pb_tm", String.valueOf(n4.f6189c.d()));
            if (((Boolean) ct2.j.f.a(w2.P0)).booleanValue()) {
                builderAppendQueryParameter2.appendQueryParameter("gmscv", String.valueOf(c.d.b.a.b.d.f3267b.a(this.f5186b))).appendQueryParameter("lite", true != this.f5189e.f ? "0" : "1");
            }
            arrayList2.add(builderAppendQueryParameter2.toString());
            for (final String str3 : arrayList2) {
                final sm smVar = new sm(null);
                this.f5188d.execute(new Runnable(smVar, str3) { // from class: c.d.b.a.e.a.fh

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final sm f4555b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final String f4556c;

                    {
                        this.f4555b = smVar;
                        this.f4556c = str3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4555b.g(this.f4556c);
                    }
                });
            }
        }
    }

    public final void d(Thread thread, Throwable th) {
        if (th != null) {
            boolean zC = false;
            boolean zEquals = false;
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                for (StackTraceElement stackTraceElement : cause.getStackTrace()) {
                    zC |= im.c(stackTraceElement.getClassName());
                    zEquals |= ih.class.getName().equals(stackTraceElement.getClassName());
                }
            }
            if (!zC || zEquals) {
                return;
            }
            b(th, "", 1.0f);
        }
    }
}
