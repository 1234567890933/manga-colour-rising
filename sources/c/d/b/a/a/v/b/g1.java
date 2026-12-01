package c.d.b.a.a.v.b;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import c.d.b.a.e.a.am;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.ih;
import c.d.b.a.e.a.im;
import c.d.b.a.e.a.li;
import c.d.b.a.e.a.o2;
import c.d.b.a.e.a.op1;
import c.d.b.a.e.a.pm;
import c.d.b.a.e.a.q3;
import c.d.b.a.e.a.w2;
import c.d.b.a.e.a.wh1;
import c.d.b.a.e.a.x92;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public final class g1 {
    public static final op1 i = new u0(Looper.getMainLooper());

    @GuardedBy("AdUtil.class")
    public static boolean j = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("userAgentLock")
    public String f3067e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<Pattern> f3063a = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<Pattern> f3064b = new AtomicReference<>(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3065c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3066d = new Object();
    public boolean f = false;
    public boolean g = false;
    public final Executor h = Executors.newSingleThreadExecutor();

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    public static final boolean F(View view) {
        Activity activity;
        View rootView = view.getRootView();
        if (rootView == null) {
            activity = null;
        } else {
            Context context = rootView.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
        }
        if (activity == null) {
            return false;
        }
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        return (attributes == null || (attributes.flags & 524288) == 0) ? false : true;
    }

    @TargetApi(18)
    public static final void G(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Bundle extras = intent.getExtras() != null ? intent.getExtras() : new Bundle();
        extras.putBinder("android.support.customtabs.extra.SESSION", null);
        extras.putString("com.android.browser.application_id", context.getPackageName());
        intent.putExtras(extras);
    }

    public static final String H(Context context) {
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        return y(z(context));
    }

    public static final String I() {
        StringBuilder sb = new StringBuilder(256);
        sb.append("Mozilla/5.0 (Linux; U; Android");
        String str = Build.VERSION.RELEASE;
        if (str != null) {
            sb.append(" ");
            sb.append(str);
        }
        sb.append("; ");
        sb.append(Locale.getDefault());
        String str2 = Build.DEVICE;
        if (str2 != null) {
            sb.append("; ");
            sb.append(str2);
            String str3 = Build.DISPLAY;
            if (str3 != null) {
                sb.append(" Build/");
                sb.append(str3);
            }
        }
        sb.append(") AppleWebKit/533 Version/4.0 Safari/533");
        return sb.toString();
    }

    public static final String J() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (str2.startsWith(str)) {
            return str2;
        }
        return c.a.a.a.a.g(new StringBuilder(String.valueOf(str).length() + 1 + str2.length()), str, " ", str2);
    }

    public static final DisplayMetrics K(WindowManager windowManager) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static final String a() {
        Resources resourcesC = c.d.b.a.a.v.u.B.g.c();
        return resourcesC != null ? resourcesC.getString(R.string.s7) : "Test Ad";
    }

    public static final g0 b(Context context) {
        try {
            Object objNewInstance = context.getClassLoader().loadClass("com.google.android.gms.ads.internal.util.WorkManagerUtil").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            if (!(objNewInstance instanceof IBinder)) {
                b.v.c.n1("Instantiated WorkManagerUtil not instance of IBinder.");
                return null;
            }
            IBinder iBinder = (IBinder) objNewInstance;
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
            return iInterfaceQueryLocalInterface instanceof g0 ? (g0) iInterfaceQueryLocalInterface : new e0(iBinder);
        } catch (Exception e2) {
            am amVar = c.d.b.a.a.v.u.B.g;
            ih.c(amVar.f3527e, amVar.f).a(e2, "Failed to instantiate WorkManagerUtil");
            return null;
        }
    }

    public static final boolean c(Context context, String str) {
        Context contextA = li.a(context);
        return c.d.b.a.b.l.b.a(contextA).f3355a.getPackageManager().checkPermission(str, contextA.getPackageName()) == 0;
    }

    public static final boolean d(String str) {
        if (!pm.d()) {
            return false;
        }
        o2<Boolean> o2Var = w2.K2;
        ct2 ct2Var = ct2.j;
        if (!((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            return false;
        }
        String str2 = (String) ct2Var.f.a(w2.M2);
        if (!str2.isEmpty()) {
            for (String str3 : str2.split(";")) {
                if (str3.equals(str)) {
                    return false;
                }
            }
        }
        String str4 = (String) ct2.j.f.a(w2.L2);
        if (str4.isEmpty()) {
            return true;
        }
        for (String str5 : str4.split(";")) {
            if (str5.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean e(Context context) {
        try {
            context.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi");
            return false;
        } catch (ClassNotFoundException unused) {
            return true;
        } catch (Throwable th) {
            b.v.c.p1("Error loading class.", th);
            am amVar = c.d.b.a.a.v.u.B.g;
            ih.c(amVar.f3527e, amVar.f).a(th, "AdUtil.isLiteSdk");
            return false;
        }
    }

    public static final boolean f(Context context) {
        boolean z;
        if (b.v.c.F()) {
            if (((Boolean) ct2.j.f.a(w2.S4)).booleanValue()) {
                synchronized (g1.class) {
                    z = j;
                }
                return z;
            }
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public static final boolean g(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (activityManager == null || keyguardManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (Process.myPid() == runningAppProcessInfo.pid) {
                    return runningAppProcessInfo.importance != 100 || keyguardManager.inKeyguardRestrictedInputMode() || (powerManager = (PowerManager) context.getSystemService("power")) == null || !powerManager.isScreenOn();
                }
            }
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    public static final boolean h(Context context) {
        Bundle bundleZ = z(context);
        return TextUtils.isEmpty(y(bundleZ)) && !TextUtils.isEmpty(bundleZ.getString("com.google.android.gms.ads.INTEGRATION_MANAGER"));
    }

    public static final boolean i(Context context) {
        Window window;
        if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null && window.getDecorView() != null) {
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            window.getDecorView().getGlobalVisibleRect(rect, null);
            window.getDecorView().getWindowVisibleDisplayFrame(rect2);
            if (rect.bottom != 0 && rect2.bottom != 0 && rect.top == rect2.top) {
                return true;
            }
        }
        return false;
    }

    public static final void j(Context context, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            new k0(context, str, (String) it.next()).b();
        }
    }

    public static final void k(Context context, Intent intent) {
        try {
            context.startActivity(intent);
        } catch (Throwable unused) {
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
    }

    public static final int l(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e2) {
            String strValueOf = String.valueOf(e2);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 22);
            sb.append("Could not parse value:");
            sb.append(strValueOf);
            b.v.c.t1(sb.toString());
            return 0;
        }
    }

    public static final Map<String, String> m(Uri uri) {
        if (uri == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            if (!TextUtils.isEmpty(str)) {
                map.put(str, uri.getQueryParameter(str));
            }
        }
        return map;
    }

    public static final WebResourceResponse n(HttpURLConnection httpURLConnection) {
        g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        String contentType = httpURLConnection.getContentType();
        String strTrim = "";
        String strTrim2 = TextUtils.isEmpty(contentType) ? "" : contentType.split(";")[0].trim();
        String contentType2 = httpURLConnection.getContentType();
        if (!TextUtils.isEmpty(contentType2)) {
            String[] strArrSplit = contentType2.split(";");
            if (strArrSplit.length != 1) {
                for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                    if (strArrSplit[i2].trim().startsWith("charset")) {
                        String[] strArrSplit2 = strArrSplit[i2].trim().split("=");
                        if (strArrSplit2.length > 1) {
                            strTrim = strArrSplit2[1].trim();
                            break;
                        }
                    }
                }
            }
        }
        String str = strTrim;
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        HashMap map = new HashMap(headerFields.size());
        for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null && entry.getValue().size() > 0) {
                map.put(entry.getKey(), entry.getValue().get(0));
            }
        }
        return c.d.b.a.a.v.u.B.f3186e.n(strTrim2, str, httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage(), map, httpURLConnection.getInputStream());
    }

    public static final int[] o(Activity activity) {
        View viewFindViewById;
        Window window = activity.getWindow();
        return (window == null || (viewFindViewById = window.findViewById(android.R.id.content)) == null) ? new int[]{0, 0} : new int[]{viewFindViewById.getWidth(), viewFindViewById.getHeight()};
    }

    public static final int[] p(Activity activity) {
        View viewFindViewById;
        Window window = activity.getWindow();
        int[] iArr = (window == null || (viewFindViewById = window.findViewById(android.R.id.content)) == null) ? new int[]{0, 0} : new int[]{viewFindViewById.getTop(), viewFindViewById.getBottom()};
        ct2 ct2Var = ct2.j;
        return new int[]{ct2Var.f3976a.a(activity, iArr[0]), ct2Var.f3976a.a(activity, iArr[1])};
    }

    public static final boolean q(View view, PowerManager powerManager, KeyguardManager keyguardManager) {
        boolean z = c.d.b.a.a.v.u.B.f3184c.f3065c || keyguardManager == null || !keyguardManager.inKeyguardRestrictedInputMode() || F(view);
        if (view.getVisibility() != 0 || !view.isShown()) {
            return false;
        }
        if ((powerManager != null && !powerManager.isScreenOn()) || !z) {
            return false;
        }
        if (!((Boolean) ct2.j.f.a(w2.K0)).booleanValue() || view.getLocalVisibleRect(new Rect())) {
            return true;
        }
        return view.getGlobalVisibleRect(new Rect());
    }

    @TargetApi(18)
    public static final void r(Context context, Uri uri) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            Bundle bundle = new Bundle();
            intent.putExtras(bundle);
            G(context, intent);
            bundle.putString("com.android.browser.application_id", context.getPackageName());
            context.startActivity(intent);
            String string = uri.toString();
            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 26);
            sb.append("Opening ");
            sb.append(string);
            sb.append(" in a new browser.");
            b.v.c.h1(sb.toString());
        } catch (ActivityNotFoundException e2) {
            b.v.c.p1("No browser is found.", e2);
        }
    }

    public static final int[] s(Activity activity) {
        int[] iArrO = o(activity);
        ct2 ct2Var = ct2.j;
        return new int[]{ct2Var.f3976a.a(activity, iArrO[0]), ct2Var.f3976a.a(activity, iArrO[1])};
    }

    public static int v(int i2) {
        if (i2 >= 5000) {
            return i2;
        }
        if (i2 <= 0) {
            return 60000;
        }
        StringBuilder sb = new StringBuilder(97);
        sb.append("HTTP timeout too low: ");
        sb.append(i2);
        sb.append(" milliseconds. Reverting to default timeout: 60000 milliseconds.");
        b.v.c.t1(sb.toString());
        return 60000;
    }

    public static boolean x(String str, AtomicReference<Pattern> atomicReference, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Pattern patternCompile = atomicReference.get();
            if (patternCompile == null || !str2.equals(patternCompile.pattern())) {
                patternCompile = Pattern.compile(str2);
                atomicReference.set(patternCompile);
            }
            return patternCompile.matcher(str).matches();
        } catch (PatternSyntaxException unused) {
            return false;
        }
    }

    public static String y(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        String string = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        return (string.matches("^ca-app-pub-[0-9]{16}~[0-9]{10}$") || string.matches("^/\\d+~.+$")) ? string : "";
    }

    public static Bundle z(Context context) {
        try {
            return c.d.b.a.b.l.b.a(context).a(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e2) {
            b.v.c.O0("Error getting metadata", e2);
            return null;
        }
    }

    public final void A(Context context, String str, boolean z, HttpURLConnection httpURLConnection, boolean z2, int i2) {
        int iV = v(i2);
        StringBuilder sb = new StringBuilder(39);
        sb.append("HTTP timeout: ");
        sb.append(iV);
        sb.append(" milliseconds.");
        b.v.c.s1(sb.toString());
        httpURLConnection.setConnectTimeout(iV);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setReadTimeout(iV);
        httpURLConnection.setRequestProperty("User-Agent", B(context, str));
        httpURLConnection.setUseCaches(false);
    }

    public final String B(Context context, String str) {
        String strI;
        synchronized (this.f3066d) {
            try {
                String str2 = this.f3067e;
                if (str2 != null) {
                    return str2;
                }
                if (str == null) {
                    return I();
                }
                try {
                    this.f3067e = c.d.b.a.a.v.u.B.f3186e.b(context);
                } catch (Exception unused) {
                }
                if (TextUtils.isEmpty(this.f3067e)) {
                    im imVar = ct2.j.f3976a;
                    if (im.h()) {
                        try {
                            strI = new WebView(context).getSettings().getUserAgentString();
                        } catch (Throwable unused2) {
                            strI = I();
                        }
                        this.f3067e = strI;
                    } else {
                        this.f3067e = null;
                        i.post(new b1(this, context));
                        while (this.f3067e == null) {
                            try {
                                this.f3066d.wait();
                            } catch (InterruptedException unused3) {
                                String strI2 = I();
                                this.f3067e = strI2;
                                String strValueOf = String.valueOf(strI2);
                                b.v.c.t1(strValueOf.length() != 0 ? "Interrupted, use default user agent: ".concat(strValueOf) : new String("Interrupted, use default user agent: "));
                            }
                        }
                    }
                }
                String strValueOf2 = String.valueOf(this.f3067e);
                StringBuilder sb = new StringBuilder(strValueOf2.length() + 10 + str.length());
                sb.append(strValueOf2);
                sb.append(" (Mobile; ");
                sb.append(str);
                this.f3067e = sb.toString();
                try {
                    if (c.d.b.a.b.l.b.a(context).c()) {
                        this.f3067e = String.valueOf(this.f3067e).concat(";aia");
                    }
                } catch (Exception e2) {
                    am amVar = c.d.b.a.a.v.u.B.g;
                    ih.c(amVar.f3527e, amVar.f).a(e2, "AdUtil.getUserAgent");
                }
                String strConcat = String.valueOf(this.f3067e).concat(")");
                this.f3067e = strConcat;
                return strConcat;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final JSONObject C(Map<String, ?> map) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                w(jSONObject, str, map.get(str));
            }
            return jSONObject;
        } catch (ClassCastException e2) {
            String strValueOf = String.valueOf(e2.getMessage());
            throw new JSONException(strValueOf.length() != 0 ? "Could not convert map to JSON: ".concat(strValueOf) : new String("Could not convert map to JSON: "));
        }
    }

    public final JSONObject D(Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            w(jSONObject, str, bundle.get(str));
        }
        return jSONObject;
    }

    @TargetApi(18)
    public final int E(Context context, Uri uri) {
        int i2;
        String strB;
        if (context == null) {
            b.v.c.w0("Trying to open chrome custom tab on a null context");
            i2 = 3;
        } else if (!(context instanceof Activity)) {
            b.v.c.w0("Chrome Custom Tabs can only work with Activity context.");
            i2 = 2;
        } else if (wh1.B(context) == null) {
            b.v.c.w0("Default browser does not support custom tabs.");
            i2 = 4;
        } else {
            i2 = 0;
        }
        o2<Boolean> o2Var = w2.q2;
        ct2 ct2Var = ct2.j;
        Boolean bool = (Boolean) ct2Var.f.a(o2Var);
        o2<Boolean> o2Var2 = w2.r2;
        if (true == bool.equals(ct2Var.f.a(o2Var2))) {
            i2 = 9;
        }
        if (i2 != 0) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            context.startActivity(intent);
            return i2;
        }
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            q3 q3Var = new q3();
            q3Var.f6804d = new a1(q3Var, context, uri);
            Activity activity = (Activity) context;
            if (q3Var.f6802b == null && (strB = wh1.B(activity)) != null) {
                x92 x92Var = new x92(q3Var, null);
                q3Var.f6803c = x92Var;
                Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
                if (!TextUtils.isEmpty(strB)) {
                    intent2.setPackage(strB);
                }
                activity.bindService(intent2, x92Var, 33);
            }
        }
        if (!((Boolean) ct2Var.f.a(o2Var2)).booleanValue()) {
            return 5;
        }
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Bundle bundle = new Bundle();
        bundle.putBinder("android.support.customtabs.extra.SESSION", null);
        intent3.putExtras(bundle);
        intent3.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
        intent3.setData(uri);
        Object obj = b.i.c.a.f1379a;
        b.i.c.a.C0024a.b(context, intent3, null);
        return 5;
    }

    public final JSONArray t(Collection<?> collection) {
        JSONArray jSONArray = new JSONArray();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            u(jSONArray, it.next());
        }
        return jSONArray;
    }

    public final void u(JSONArray jSONArray, Object obj) {
        Object objT;
        if (obj instanceof Bundle) {
            objT = D((Bundle) obj);
        } else if (obj instanceof Map) {
            objT = C((Map) obj);
        } else {
            if (!(obj instanceof Collection)) {
                if (!(obj instanceof Object[])) {
                    jSONArray.put(obj);
                    return;
                }
                JSONArray jSONArray2 = new JSONArray();
                for (Object obj2 : (Object[]) obj) {
                    u(jSONArray2, obj2);
                }
                jSONArray.put(jSONArray2);
                return;
            }
            objT = t((Collection) obj);
        }
        jSONArray.put(objT);
    }

    public final void w(JSONObject jSONObject, String str, Object obj) throws JSONException {
        Collection<?> collectionAsList;
        Object objT;
        if (obj instanceof Bundle) {
            objT = D((Bundle) obj);
        } else if (obj instanceof Map) {
            objT = C((Map) obj);
        } else {
            if (obj instanceof Collection) {
                if (str == null) {
                    str = "null";
                }
                collectionAsList = (Collection) obj;
            } else {
                if (!(obj instanceof Object[])) {
                    jSONObject.put(str, obj);
                    return;
                }
                collectionAsList = Arrays.asList((Object[]) obj);
            }
            objT = t(collectionAsList);
        }
        jSONObject.put(str, objT);
    }
}
