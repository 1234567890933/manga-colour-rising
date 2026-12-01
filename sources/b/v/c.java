package b.v;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.StrictMode;
import android.os.Trace;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.RecentlyNonNull;
import b.a0.e;
import b.a0.n;
import b.a0.q;
import b.a0.t;
import c.b.a.l.i;
import c.b.a.l.k;
import c.b.a.l.l;
import c.b.a.l.w.c.w;
import c.d.b.a.a.v.b.g1;
import c.d.b.a.a.v.b.t0;
import c.d.b.a.a.v.u;
import c.d.b.a.b.f;
import c.d.b.a.b.g;
import c.d.b.a.e.a.am;
import c.d.b.a.e.a.an;
import c.d.b.a.e.a.aq1;
import c.d.b.a.e.a.az0;
import c.d.b.a.e.a.b20;
import c.d.b.a.e.a.b40;
import c.d.b.a.e.a.bb;
import c.d.b.a.e.a.bk1;
import c.d.b.a.e.a.bk2;
import c.d.b.a.e.a.bq1;
import c.d.b.a.e.a.ct1;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.d4;
import c.d.b.a.e.a.dd1;
import c.d.b.a.e.a.di1;
import c.d.b.a.e.a.dq1;
import c.d.b.a.e.a.ds2;
import c.d.b.a.e.a.dt1;
import c.d.b.a.e.a.ei1;
import c.d.b.a.e.a.fd1;
import c.d.b.a.e.a.fr0;
import c.d.b.a.e.a.g3;
import c.d.b.a.e.a.ga;
import c.d.b.a.e.a.ga2;
import c.d.b.a.e.a.gd1;
import c.d.b.a.e.a.hg1;
import c.d.b.a.e.a.hs0;
import c.d.b.a.e.a.hs2;
import c.d.b.a.e.a.i4;
import c.d.b.a.e.a.ih;
import c.d.b.a.e.a.iw;
import c.d.b.a.e.a.j3;
import c.d.b.a.e.a.jh;
import c.d.b.a.e.a.k40;
import c.d.b.a.e.a.kr2;
import c.d.b.a.e.a.l80;
import c.d.b.a.e.a.lv0;
import c.d.b.a.e.a.m4;
import c.d.b.a.e.a.mg1;
import c.d.b.a.e.a.mv0;
import c.d.b.a.e.a.n4;
import c.d.b.a.e.a.nh1;
import c.d.b.a.e.a.o2;
import c.d.b.a.e.a.of2;
import c.d.b.a.e.a.pd1;
import c.d.b.a.e.a.pm;
import c.d.b.a.e.a.qc1;
import c.d.b.a.e.a.qm;
import c.d.b.a.e.a.rh1;
import c.d.b.a.e.a.rm;
import c.d.b.a.e.a.rp1;
import c.d.b.a.e.a.s0;
import c.d.b.a.e.a.tm;
import c.d.b.a.e.a.u8;
import c.d.b.a.e.a.uc1;
import c.d.b.a.e.a.ur0;
import c.d.b.a.e.a.v3;
import c.d.b.a.e.a.vh1;
import c.d.b.a.e.a.vs1;
import c.d.b.a.e.a.w2;
import c.d.b.a.e.a.wf1;
import c.d.b.a.e.a.wh1;
import c.d.b.a.e.a.wp0;
import c.d.b.a.e.a.x00;
import c.d.b.a.e.a.xc1;
import c.d.b.a.e.a.xf1;
import c.d.b.a.e.a.xr2;
import c.d.b.a.e.a.y30;
import c.d.b.a.e.a.zm;
import c.d.b.a.e.a.zp1;
import com.bumptech.glide.load.ImageHeaderParser;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f2122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f2123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f2124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Boolean f2125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f2126e;
    public static Boolean f;
    public static Context g;
    public static Boolean h;

    public static ImageHeaderParser.ImageType A(List<ImageHeaderParser> list, l lVar) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser.ImageType imageTypeA = lVar.a(list.get(i));
            if (imageTypeA != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeA;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    public static boolean A0(j3 j3Var, g3 g3Var, String... strArr) {
        if (g3Var == null) {
            return false;
        }
        j3Var.a(g3Var, u.B.j.c(), strArr);
        return true;
    }

    public static boolean A1(int i) {
        return i >= 5 || Log.isLoggable("Ads", i);
    }

    public static b.a0.a B(int i) {
        if (i == 0) {
            return b.a0.a.EXPONENTIAL;
        }
        if (i == 1) {
            return b.a0.a.LINEAR;
        }
        throw new IllegalArgumentException("Could not convert " + i + " to BackoffPolicy");
    }

    public static int B0(int i) {
        int[] iArr = {1, 2, 3, 4, 5};
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            int i4 = i3 - 1;
            if (i3 == 0) {
                throw null;
            }
            if (i4 == i) {
                return i3;
            }
        }
        return 1;
    }

    public static n C(int i) {
        if (i == 0) {
            return n.NOT_REQUIRED;
        }
        if (i == 1) {
            return n.CONNECTED;
        }
        if (i == 2) {
            return n.UNMETERED;
        }
        if (i == 3) {
            return n.NOT_ROAMING;
        }
        if (i == 4) {
            return n.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && i == 5) {
            return n.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException("Could not convert " + i + " to NetworkType");
    }

    public static void C0(String str) {
        if (m4.f5976a.d().booleanValue()) {
            h1(str);
        }
    }

    public static q D(int i) {
        if (i == 0) {
            return q.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i == 1) {
            return q.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException("Could not convert " + i + " to OutOfQuotaPolicy");
    }

    public static int D0(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static t E(int i) {
        if (i == 0) {
            return t.ENQUEUED;
        }
        if (i == 1) {
            return t.RUNNING;
        }
        if (i == 2) {
            return t.SUCCEEDED;
        }
        if (i == 3) {
            return t.FAILED;
        }
        if (i == 4) {
            return t.BLOCKED;
        }
        if (i == 5) {
            return t.CANCELLED;
        }
        throw new IllegalArgumentException("Could not convert " + i + " to State");
    }

    public static int E0(ByteBuffer byteBuffer) {
        int i = byteBuffer.get();
        if (i < 0) {
            i += 256;
        }
        int i2 = i << 8;
        int i3 = byteBuffer.get();
        if (i3 < 0) {
            i3 += 256;
        }
        return i2 + i3;
    }

    public static boolean F() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static long F0(String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        } catch (ParseException e2) {
            if ("0".equals(str) || "-1".equals(str)) {
                bb.a("Unable to parse dateStr: %s, falling back to 0", str);
                return 0L;
            }
            Log.e("Volley", bb.d("Unable to parse dateStr: %s, falling back to 0", str), e2);
            return 0L;
        }
    }

    public static boolean G() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static c.d.a.d.a G0(ds2 ds2Var, boolean z) {
        c.d.a.b bVar;
        List<String> list = ds2Var.f;
        HashSet hashSet = list != null ? new HashSet(list) : null;
        Date date = new Date(ds2Var.f4173c);
        int i = ds2Var.f4175e;
        if (i != 1) {
            bVar = i != 2 ? c.d.a.b.UNKNOWN : c.d.a.b.FEMALE;
        } else {
            bVar = c.d.a.b.MALE;
        }
        return new c.d.a.d.a(date, bVar, hashSet, z, ds2Var.l);
    }

    @SuppressLint({"NewApi"})
    public static boolean H() {
        try {
            if (f2123b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f2123b == null) {
                f2122a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f2123b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f2123b.invoke(null, Long.valueOf(f2122a))).booleanValue();
        } catch (Exception e2) {
            if (!(e2 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e2);
                return false;
            }
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static xr2 H0(Throwable th, mv0 mv0Var) {
        xr2 xr2Var;
        xr2 xr2VarM0 = m0(th);
        int i = xr2VarM0.f8422b;
        if ((i == 3 || i == 0) && (xr2Var = xr2VarM0.f8425e) != null && !xr2Var.f8424d.equals("com.google.android.gms.ads")) {
            xr2VarM0.f8425e = null;
        }
        if (((Boolean) ct2.j.f.a(w2.O4)).booleanValue() && mv0Var != null) {
            xr2VarM0.f = new k40(mv0Var.f6155c, "", mv0Var);
        }
        return xr2VarM0;
    }

    public static boolean I(@RecentlyNonNull Context context, int i) {
        if (!W(context, i, "com.google.android.gms")) {
            return false;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
            g gVarA = g.a(context);
            Objects.requireNonNull(gVarA);
            if (packageInfo == null) {
                return false;
            }
            if (!g.d(packageInfo, false)) {
                if (!g.d(packageInfo, true)) {
                    return false;
                }
                if (!f.b(gVarA.f3277a)) {
                    Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                    return false;
                }
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            if (Log.isLoggable("UidVerifier", 3)) {
                Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
            }
            return false;
        }
    }

    public static hs2 I0(Context context, List<xf1> list) {
        ArrayList arrayList = new ArrayList();
        for (xf1 xf1Var : list) {
            if (xf1Var.f8364c) {
                arrayList.add(c.d.b.a.a.f.o);
            } else {
                arrayList.add(new c.d.b.a.a.f(xf1Var.f8362a, xf1Var.f8363b));
            }
        }
        return new hs2(context, (c.d.b.a.a.f[]) arrayList.toArray(new c.d.b.a.a.f[arrayList.size()]));
    }

    public static synchronized boolean J(@RecentlyNonNull Context context) {
        Boolean boolValueOf;
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = g;
        if (context2 != null && (bool = h) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        h = null;
        if (!F()) {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                h = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                boolValueOf = Boolean.FALSE;
                h = boolValueOf;
            }
            g = applicationContext;
            return h.booleanValue();
        }
        boolValueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        h = boolValueOf;
        g = applicationContext;
        return h.booleanValue();
    }

    public static <T> T J0(dq1<T> dq1Var) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
            return dq1Var.zza();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static boolean K(@RecentlyNonNull Context context) {
        if (f2126e == null) {
            PackageManager packageManager = context.getPackageManager();
            boolean z = false;
            if (packageManager.hasSystemFeature("com.google.android.feature.services_updater") && packageManager.hasSystemFeature("cn.google.services")) {
                z = true;
            }
            f2126e = Boolean.valueOf(z);
        }
        return f2126e.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0152  */
    public static JSONObject K0(Context context, View view) {
        String str;
        byte b2;
        JSONObject jSONObjectY1;
        JSONObject jSONObject = new JSONObject();
        if (view == null) {
            return jSONObject;
        }
        try {
            int[] iArrQ1 = q1(view);
            int[] iArr = {view.getMeasuredWidth(), view.getMeasuredHeight()};
            for (ViewParent parent = view.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                ViewGroup viewGroup = (ViewGroup) parent;
                iArr[0] = Math.min(viewGroup.getMeasuredWidth(), iArr[0]);
                iArr[1] = Math.min(viewGroup.getMeasuredHeight(), iArr[1]);
            }
            JSONObject jSONObject2 = new JSONObject();
            int measuredWidth = view.getMeasuredWidth();
            ct2 ct2Var = ct2.j;
            jSONObject2.put("width", ct2Var.f3976a.a(context, measuredWidth));
            jSONObject2.put("height", ct2Var.f3976a.a(context, view.getMeasuredHeight()));
            jSONObject2.put("x", ct2Var.f3976a.a(context, iArrQ1[0]));
            jSONObject2.put("y", ct2Var.f3976a.a(context, iArrQ1[1]));
            jSONObject2.put("maximum_visible_width", ct2Var.f3976a.a(context, iArr[0]));
            jSONObject2.put("maximum_visible_height", ct2Var.f3976a.a(context, iArr[1]));
            jSONObject2.put("relative_to", "window");
            jSONObject.put("frame", jSONObject2);
            Rect rect = new Rect();
            if (view.getGlobalVisibleRect(rect)) {
                jSONObjectY1 = y1(context, rect);
            } else {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("width", 0);
                jSONObject3.put("height", 0);
                jSONObject3.put("x", ct2Var.f3976a.a(context, iArrQ1[0]));
                jSONObject3.put("y", ct2Var.f3976a.a(context, iArrQ1[1]));
                jSONObject3.put("relative_to", "window");
                jSONObjectY1 = jSONObject3;
            }
            jSONObject.put("visible_bounds", jSONObjectY1);
        } catch (Exception unused) {
            t1("Unable to get native ad view bounding box");
        }
        if (((Boolean) ct2.j.f.a(w2.K3)).booleanValue()) {
            ViewParent parent2 = view.getParent();
            if (parent2 != null) {
                try {
                    str = (String) parent2.getClass().getMethod("getTemplateTypeName", new Class[0]).invoke(parent2, new Object[0]);
                } catch (IllegalAccessException e2) {
                    e = e2;
                    p1("Cannot access method getTemplateTypeName: ", e);
                    str = "";
                } catch (NoSuchMethodException unused2) {
                    str = "";
                } catch (SecurityException e3) {
                    e = e3;
                    p1("Cannot access method getTemplateTypeName: ", e);
                    str = "";
                } catch (InvocationTargetException e4) {
                    e = e4;
                    p1("Cannot access method getTemplateTypeName: ", e);
                    str = "";
                }
            } else {
                str = "";
            }
            try {
                int iHashCode = str.hashCode();
                if (iHashCode != -2066603854) {
                    if (iHashCode == 2019754500 && str.equals("medium_template")) {
                        b2 = 1;
                    } else {
                        b2 = -1;
                    }
                } else if (str.equals("small_template")) {
                    b2 = 0;
                } else {
                    b2 = -1;
                }
                jSONObject.put("native_template_type", b2 != 0 ? b2 != 1 ? 0 : 2 : 1);
            } catch (JSONException e5) {
                p1("Could not log native template signal to JSON", e5);
            }
        }
        return jSONObject;
    }

    public static boolean L(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static void L0(Parcel parcel, int i, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        String hexString = Integer.toHexString(i2);
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 46);
        sb.append("Expected size ");
        sb.append(i3);
        sb.append(" got ");
        sb.append(i2);
        throw new c.d.b.a.b.i.k.b(c.a.a.a.a.g(sb, " (0x", hexString, ")"), parcel);
    }

    public static boolean M(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= 384;
    }

    public static void M0(ga gaVar, String str, String str2) {
        gaVar.g(c.a.a.a.a.h(new StringBuilder(str.length() + 3 + String.valueOf(str2).length()), str, "(", str2, ");"));
    }

    public static <T> ObjectAnimator N(T t, Property<T, PointF> property, Path path) {
        return ObjectAnimator.ofObject(t, property, (TypeConverter) null, path);
    }

    public static void N0(String str, s0<?> s0Var, u8 u8Var) throws u8 {
        bk2 bk2Var = s0Var.m;
        int i = bk2Var.f3739a;
        try {
            int i2 = bk2Var.f3740b + 1;
            bk2Var.f3740b = i2;
            bk2Var.f3739a = i + i;
            if (i2 > 1) {
                throw u8Var;
            }
            s0Var.d(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(i)));
        } catch (u8 e2) {
            s0Var.d(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(i)));
            throw e2;
        }
    }

    public static boolean O(@RecentlyNonNull Parcel parcel, int i) {
        u0(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static void O0(String str, Throwable th) {
        if (a1()) {
            Log.v("Ads", str, th);
        }
    }

    public static float P(@RecentlyNonNull Parcel parcel, int i) {
        u0(parcel, i, 4);
        return parcel.readFloat();
    }

    public static boolean P0(JSONArray jSONArray, String str) {
        if (jSONArray != null && str != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    if (Pattern.compile(jSONArray.optString(i)).matcher(str).lookingAt()) {
                        return true;
                    }
                } catch (PatternSyntaxException e2) {
                    am amVar = u.B.g;
                    ih.c(amVar.f3527e, amVar.f).a(e2, "RtbAdapterMap.hasAtleastOneRegexMatch");
                }
            }
        }
        return false;
    }

    @RecentlyNonNull
    public static IBinder Q(@RecentlyNonNull Parcel parcel, int i) {
        int iT = T(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iT);
        return strongBinder;
    }

    public static final ResolveInfo Q0(Intent intent, ArrayList<ResolveInfo> arrayList, Context context, ga2 ga2Var, View view) {
        ResolveInfo resolveInfo = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
            if (listQueryIntentActivities != null && resolveInfoResolveActivity != null) {
                for (int i = 0; i < listQueryIntentActivities.size(); i++) {
                    if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i).activityInfo.name)) {
                        resolveInfo = resolveInfoResolveActivity;
                        break;
                    }
                }
            }
            arrayList.addAll(listQueryIntentActivities);
        } catch (Throwable th) {
            am amVar = u.B.g;
            ih.c(amVar.f3527e, amVar.f).a(th, "OpenSystemBrowserHandler.getDefaultBrowserResolverForIntent");
        }
        return resolveInfo;
    }

    public static int R(@RecentlyNonNull Parcel parcel, int i) {
        u0(parcel, i, 4);
        return parcel.readInt();
    }

    public static Uri R0(String str, String str2, String str3) {
        int iIndexOf = str.indexOf("&adurl");
        if (iIndexOf == -1) {
            iIndexOf = str.indexOf("?adurl");
        }
        if (iIndexOf == -1) {
            return Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build();
        }
        int i = iIndexOf + 1;
        StringBuilder sb = new StringBuilder(str.substring(0, i));
        c.a.a.a.a.k(sb, str2, "=", str3, "&");
        sb.append(str.substring(i));
        return Uri.parse(sb.toString());
    }

    public static long S(@RecentlyNonNull Parcel parcel, int i) {
        u0(parcel, i, 8);
        return parcel.readLong();
    }

    public static <AppOpenAdRequestComponent extends b40<AppOpenAd>, AppOpenAd extends x00> pd1<AppOpenAdRequestComponent, AppOpenAd> S0(Context context, nh1 nh1Var, ei1 ei1Var) {
        if (((Integer) ct2.j.f.a(w2.c4)).intValue() <= 0) {
            return new fd1();
        }
        di1 di1VarA = ei1Var.a(vh1.AppOpen, context, nh1Var, new uc1(new qc1()));
        gd1 gd1Var = new gd1(new fd1());
        rh1 rh1Var = di1VarA.f4115a;
        dt1 dt1Var = zm.f8791a;
        return new xc1(gd1Var, new dd1(rh1Var, dt1Var), di1VarA.f4116b, dt1Var);
    }

    public static int T(@RecentlyNonNull Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static xf1 T0(hs2 hs2Var) {
        return hs2Var.j ? new xf1(-3, 0, true) : new xf1(hs2Var.f, hs2Var.f5074c, false);
    }

    public static void U(@RecentlyNonNull Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + T(parcel, i));
    }

    public static xr2 U0(int i, xr2 xr2Var) {
        if (i == 0) {
            throw null;
        }
        if (i == 8) {
            if (((Integer) ct2.j.f.a(w2.L4)).intValue() > 0) {
                return xr2Var;
            }
            i = 8;
        }
        return d1(i, null, xr2Var);
    }

    public static int V(t tVar) {
        int iOrdinal = tVar.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 3;
                if (iOrdinal != 3) {
                    i = 4;
                    if (iOrdinal != 4) {
                        if (iOrdinal == 5) {
                            return 5;
                        }
                        throw new IllegalArgumentException("Could not convert " + tVar + " to int");
                    }
                }
            }
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    public static JSONObject V0(View view) {
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            try {
                boolean z = false;
                if (((Boolean) ct2.j.f.a(w2.w4)).booleanValue()) {
                    g1 g1Var = u.B.f3184c;
                    ViewParent parent = view.getParent();
                    while (parent != null && !(parent instanceof ScrollView)) {
                        parent = parent.getParent();
                    }
                    if (parent != null) {
                        z = true;
                    }
                } else {
                    g1 g1Var2 = u.B.f3184c;
                    ViewParent parent2 = view.getParent();
                    while (parent2 != null && !(parent2 instanceof AdapterView)) {
                        parent2 = parent2.getParent();
                    }
                    if ((parent2 == null ? -1 : ((AdapterView) parent2).getPositionForView(view)) != -1) {
                        z = true;
                    }
                }
                jSONObject.put("contained_in_scroll_view", z);
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    @TargetApi(19)
    public static boolean W(@RecentlyNonNull Context context, int i, @RecentlyNonNull String str) {
        c.d.b.a.b.l.a aVarA = c.d.b.a.b.l.b.a(context);
        Objects.requireNonNull(aVarA);
        try {
            AppOpsManager appOpsManager = (AppOpsManager) aVarA.f3355a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public static void W0(Bundle bundle, String str, Integer num, boolean z) {
        if (z) {
            bundle.putInt(str, num.intValue());
        }
    }

    public static int X(@RecentlyNonNull Parcel parcel) {
        int i = parcel.readInt();
        int iT = T(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (((char) i) != 20293) {
            String strValueOf = String.valueOf(Integer.toHexString(i));
            throw new c.d.b.a.b.i.k.b(strValueOf.length() != 0 ? "Expected object header. Got 0x".concat(strValueOf) : new String("Expected object header. Got 0x"), parcel);
        }
        int i2 = iT + iDataPosition;
        if (i2 < iDataPosition || i2 > parcel.dataSize()) {
            throw new c.d.b.a.b.i.k.b(c.a.a.a.a.p(54, "Size read is invalid start=", iDataPosition, " end=", i2), parcel);
        }
        return i2;
    }

    public static void X0(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    public static void Y(@RecentlyNonNull Parcel parcel, int i, @RecentlyNonNull Bundle bundle, boolean z) {
        if (bundle == null) {
            if (z) {
                parcel.writeInt(i | 0);
            }
        } else {
            int iD0 = D0(parcel, i);
            parcel.writeBundle(bundle);
            X0(parcel, iD0);
        }
    }

    public static void Y0(ga gaVar, String str, JSONObject jSONObject) {
        String string = jSONObject.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("(window.AFMA_ReceiveMessage || function() {})('");
        sb.append(str);
        sb.append("',");
        sb.append(string);
        sb.append(");");
        String strValueOf = String.valueOf(sb.toString());
        h1(strValueOf.length() != 0 ? "Dispatching AFMA event: ".concat(strValueOf) : new String("Dispatching AFMA event: "));
        gaVar.g(sb.toString());
    }

    public static void Z(@RecentlyNonNull Parcel parcel, int i, @RecentlyNonNull byte[] bArr, boolean z) {
        if (bArr == null) {
            if (z) {
                parcel.writeInt(i | 0);
            }
        } else {
            int iD0 = D0(parcel, i);
            parcel.writeByteArray(bArr);
            X0(parcel, iD0);
        }
    }

    public static void Z0(List<String> list, v3<String> v3Var) {
        String strD = v3Var.d();
        if (TextUtils.isEmpty(strD)) {
            return;
        }
        list.add(strD);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static e a(byte[] bArr) throws Throwable {
        ObjectInputStream objectInputStream;
        Throwable th;
        IOException e2;
        e eVar = new e();
        if (bArr == null) {
            return eVar;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    try {
                        for (int i = objectInputStream.readInt(); i > 0; i--) {
                            eVar.f401a.add(new e.a(Uri.parse(objectInputStream.readUTF()), objectInputStream.readBoolean()));
                        }
                        try {
                            objectInputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                        byteArrayInputStream.close();
                    } catch (IOException e4) {
                        e2 = e4;
                        e2.printStackTrace();
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        byteArrayInputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    try {
                        byteArrayInputStream.close();
                        throw th;
                    } catch (IOException e7) {
                        e7.printStackTrace();
                        throw th;
                    }
                }
            } catch (IOException e8) {
                e8.printStackTrace();
            }
        } catch (IOException e9) {
            objectInputStream = null;
            e2 = e9;
        } catch (Throwable th3) {
            objectInputStream = null;
            th = th3;
            if (objectInputStream != null) {
                objectInputStream.close();
            }
            byteArrayInputStream.close();
            throw th;
        }
        return eVar;
    }

    public static void a0(@RecentlyNonNull Parcel parcel, int i, @RecentlyNonNull IBinder iBinder, boolean z) {
        if (iBinder == null) {
            if (z) {
                parcel.writeInt(i | 0);
            }
        } else {
            int iD0 = D0(parcel, i);
            parcel.writeStrongBinder(iBinder);
            X0(parcel, iD0);
        }
    }

    public static boolean a1() {
        return A1(2) && i4.f5120a.d().booleanValue();
    }

    public static void b(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void b0(@RecentlyNonNull Parcel parcel, int i, @RecentlyNonNull Parcelable parcelable, int i2, boolean z) {
        if (parcelable == null) {
            if (z) {
                parcel.writeInt(i | 0);
            }
        } else {
            int iD0 = D0(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            X0(parcel, iD0);
        }
    }

    public static long b1(ByteBuffer byteBuffer) {
        long jH0 = h0(byteBuffer) << 32;
        if (jH0 >= 0) {
            return h0(byteBuffer) + jH0;
        }
        throw new RuntimeException("I don't know how to deal with UInt64! long is not sufficient and I don't want to use BigInt");
    }

    public static void c(boolean z, @RecentlyNonNull Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void c0(@RecentlyNonNull Parcel parcel, int i, @RecentlyNonNull String str, boolean z) {
        if (str == null) {
            if (z) {
                parcel.writeInt(i | 0);
            }
        } else {
            int iD0 = D0(parcel, i);
            parcel.writeString(str);
            X0(parcel, iD0);
        }
    }

    public static final Intent c1(Intent intent, ResolveInfo resolveInfo, Context context) {
        Intent intent2 = new Intent(intent);
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent2.setClassName(activityInfo.packageName, activityInfo.name);
        return intent2;
    }

    public static void d(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void d0(@RecentlyNonNull Parcel parcel, int i, @RecentlyNonNull String[] strArr, boolean z) {
        if (strArr == null) {
            if (z) {
                parcel.writeInt(i | 0);
            }
        } else {
            int iD0 = D0(parcel, i);
            parcel.writeStringArray(strArr);
            X0(parcel, iD0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    public static xr2 d1(int i, String str, xr2 xr2Var) {
        String str2;
        int i2;
        String str3;
        if (str == null) {
            int i3 = i - 1;
            if (i == 0) {
                throw null;
            }
            switch (i3) {
                case 1:
                    str = "Invalid request.";
                    str2 = str;
                    break;
                case 2:
                    str2 = "No fill.";
                    break;
                case 3:
                    str = "App ID missing.";
                    str2 = str;
                    break;
                case 4:
                    str = "Network error.";
                    str2 = str;
                    break;
                case 5:
                    str = "Invalid request: Invalid ad unit ID.";
                    str2 = str;
                    break;
                case 6:
                    str = "Invalid request: Invalid ad size.";
                    str2 = str;
                    break;
                case 7:
                    str = "A mediation adapter failed to show the ad.";
                    str2 = str;
                    break;
                case 8:
                    str = "The ad is not ready.";
                    str2 = str;
                    break;
                case 9:
                    str = "The ad has already been shown.";
                    str2 = str;
                    break;
                case 10:
                    str = "The ad can not be shown when app is not in foreground.";
                    str2 = str;
                    break;
                case 11:
                default:
                    str = "Internal error.";
                    str2 = str;
                    break;
                case 12:
                    if (((Integer) ct2.j.f.a(w2.P4)).intValue() > 0) {
                        str2 = "No fill.";
                    } else {
                        str = "The mediation adapter did not return an ad.";
                        str2 = str;
                    }
                    break;
                case 13:
                    str = "Mismatch request IDs.";
                    str2 = str;
                    break;
                case 14:
                    str = "Ad inspector had an internal error.";
                    str2 = str;
                    break;
                case 15:
                    str = "Ad inspector failed to load.";
                    str2 = str;
                    break;
                case 16:
                    str = "Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.";
                    str2 = str;
                    break;
                case 17:
                    str = "Ad inspector cannot be opened because it is already open.";
                    str2 = str;
                    break;
            }
        } else {
            str2 = str;
        }
        int i4 = i - 1;
        if (i == 0) {
            throw null;
        }
        int i5 = 0;
        switch (i4) {
            case 0:
            case 11:
            case 14:
                return new xr2(i5, str2, "com.google.android.gms.ads", xr2Var, null);
            case 1:
            case 5:
            case 6:
            case 9:
            case 15:
                i5 = 1;
                return new xr2(i5, str2, "com.google.android.gms.ads", xr2Var, null);
            case 2:
            case 10:
            case 17:
                i5 = 3;
                return new xr2(i5, str2, "com.google.android.gms.ads", xr2Var, null);
            case 3:
                i2 = 8;
                i5 = i2;
                return new xr2(i5, str2, "com.google.android.gms.ads", xr2Var, null);
            case 4:
            case 8:
            case 16:
                i5 = 2;
                return new xr2(i5, str2, "com.google.android.gms.ads", xr2Var, null);
            case 7:
                i2 = 4;
                i5 = i2;
                return new xr2(i5, str2, "com.google.android.gms.ads", xr2Var, null);
            case 12:
                if (((Integer) ct2.j.f.a(w2.P4)).intValue() <= 0) {
                    i2 = 9;
                    i5 = i2;
                } else {
                    i5 = 3;
                }
                return new xr2(i5, str2, "com.google.android.gms.ads", xr2Var, null);
            case 13:
                i2 = 10;
                i5 = i2;
                return new xr2(i5, str2, "com.google.android.gms.ads", xr2Var, null);
            default:
                switch (i) {
                    case 1:
                        str3 = "INTERNAL_ERROR";
                        break;
                    case 2:
                        str3 = "INVALID_REQUEST";
                        break;
                    case 3:
                        str3 = "NO_FILL";
                        break;
                    case 4:
                        str3 = "APP_ID_MISSING";
                        break;
                    case 5:
                        str3 = "NETWORK_ERROR";
                        break;
                    case 6:
                        str3 = "INVALID_AD_UNIT_ID";
                        break;
                    case 7:
                        str3 = "INVALID_AD_SIZE";
                        break;
                    case 8:
                        str3 = "MEDIATION_SHOW_ERROR";
                        break;
                    case 9:
                        str3 = "NOT_READY";
                        break;
                    case 10:
                        str3 = "AD_REUSED";
                        break;
                    case 11:
                        str3 = "APP_NOT_FOREGROUND";
                        break;
                    case 12:
                        str3 = "INTERNAL_SHOW_ERROR";
                        break;
                    case 13:
                        str3 = "MEDIATION_NO_FILL";
                        break;
                    case 14:
                        str3 = "REQUEST_ID_MISMATCH";
                        break;
                    case 15:
                        str3 = "AD_INSPECTOR_INTERNAL_ERROR";
                        break;
                    case 16:
                        str3 = "AD_INSPECTOR_FAILED_TO_LOAD";
                        break;
                    case 17:
                        str3 = "AD_INSPECTOR_NOT_IN_TEST_MODE";
                        break;
                    default:
                        str3 = "AD_INSPECTOR_ALREADY_OPEN";
                        break;
                }
                throw new AssertionError(c.a.a.a.a.f(new StringBuilder(str3.length() + 18), "Unknown SdkError: ", str3));
        }
    }

    public static void e(@RecentlyNonNull String str) {
        if (!(Looper.getMainLooper() == Looper.myLooper())) {
            throw new IllegalStateException(str);
        }
    }

    public static void e0(@RecentlyNonNull Parcel parcel, int i, @RecentlyNonNull List<String> list, boolean z) {
        if (list == null) {
            if (z) {
                parcel.writeInt(i | 0);
            }
        } else {
            int iD0 = D0(parcel, i);
            parcel.writeStringList(list);
            X0(parcel, iD0);
        }
    }

    public static String e1(String str, Context context) {
        u uVar = u.B;
        String strG = uVar.x.g(context);
        String strH = uVar.x.h(context);
        if (!str.contains("gmp_app_id") && !TextUtils.isEmpty(strG)) {
            str = R0(str, "gmp_app_id", strG).toString();
        }
        return (str.contains("fbs_aiid") || TextUtils.isEmpty(strH)) ? str : R0(str, "fbs_aiid", strH).toString();
    }

    @RecentlyNonNull
    public static String f(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
        return str;
    }

    public static <T extends Parcelable> void f0(@RecentlyNonNull Parcel parcel, int i, @RecentlyNonNull T[] tArr, int i2, boolean z) {
        if (tArr == null) {
            if (z) {
                parcel.writeInt(i | 0);
                return;
            }
            return;
        }
        int iD0 = D0(parcel, i);
        parcel.writeInt(tArr.length);
        for (T t : tArr) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                t.writeToParcel(parcel, i2);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        X0(parcel, iD0);
    }

    public static JSONObject f1(Context context, View view) {
        JSONObject jSONObject = new JSONObject();
        if (view == null) {
            return jSONObject;
        }
        try {
            u uVar = u.B;
            g1 g1Var = uVar.f3184c;
            jSONObject.put("can_show_on_lock_screen", g1.F(view));
            g1 g1Var2 = uVar.f3184c;
            boolean z = false;
            if (context != null) {
                Object systemService = context.getSystemService("keyguard");
                KeyguardManager keyguardManager = (systemService == null || !(systemService instanceof KeyguardManager)) ? null : (KeyguardManager) systemService;
                if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                    z = true;
                }
            }
            jSONObject.put("is_keyguard_locked", z);
        } catch (JSONException unused) {
            t1("Unable to get lock screen information");
        }
        return jSONObject;
    }

    public static void g(@RecentlyNonNull String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IllegalStateException(str);
        }
    }

    public static int g0(c.d.a.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            return 1;
        }
        if (iOrdinal != 1) {
            return iOrdinal != 2 ? 0 : 2;
        }
        return 3;
    }

    public static void g1(Bundle bundle, String str, Boolean bool, boolean z) {
        if (z) {
            bundle.putBoolean(str, bool.booleanValue());
        }
    }

    public static <T> T h(@RecentlyNonNull T t, @RecentlyNonNull Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static long h0(ByteBuffer byteBuffer) {
        long j = byteBuffer.getInt();
        return j < 0 ? j + 4294967296L : j;
    }

    public static void h1(String str) {
        if (A1(3)) {
            Log.d("Ads", str);
        }
    }

    public static <T> T i(T t) {
        Objects.requireNonNull(t, "null reference");
        return t;
    }

    public static final Intent i0(Uri uri, Context context) {
        if (uri == null) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.setData(uri);
        intent.setAction("android.intent.action.VIEW");
        return intent;
    }

    public static double i1(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        return ((double) (((((bArr[0] << 24) & (-16777216)) | ((bArr[1] << 16) & 16711680)) | ((bArr[2] << 8) & 65280)) | (bArr[3] & 255))) / 65536.0d;
    }

    public static void j(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static Bundle j0(Bundle bundle, String str) {
        Bundle bundle2 = bundle.getBundle(str);
        return bundle2 == null ? new Bundle() : bundle2;
    }

    public static JSONObject j1(Context context, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, View view) {
        JSONObject jSONObject;
        JSONObject jSONObjectY1;
        JSONObject jSONObject2 = new JSONObject();
        if (map == null || view == null) {
            return jSONObject2;
        }
        int[] iArrQ1 = q1(view);
        Iterator<Map.Entry<String, WeakReference<View>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, WeakReference<View>> next = it.next();
            View view2 = next.getValue().get();
            if (view2 != null) {
                int[] iArrQ2 = q1(view2);
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                Iterator<Map.Entry<String, WeakReference<View>>> it2 = it;
                try {
                    int measuredWidth = view2.getMeasuredWidth();
                    JSONObject jSONObject5 = jSONObject2;
                    try {
                        ct2 ct2Var = ct2.j;
                        jSONObject4.put("width", ct2Var.f3976a.a(context, measuredWidth));
                        jSONObject4.put("height", ct2Var.f3976a.a(context, view2.getMeasuredHeight()));
                        jSONObject4.put("x", ct2Var.f3976a.a(context, iArrQ2[0] - iArrQ1[0]));
                        jSONObject4.put("y", ct2Var.f3976a.a(context, iArrQ2[1] - iArrQ1[1]));
                        jSONObject4.put("relative_to", "ad_view");
                        jSONObject3.put("frame", jSONObject4);
                        Rect rect = new Rect();
                        if (view2.getLocalVisibleRect(rect)) {
                            jSONObjectY1 = y1(context, rect);
                        } else {
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("width", 0);
                            jSONObject6.put("height", 0);
                            jSONObject6.put("x", ct2Var.f3976a.a(context, iArrQ2[0] - iArrQ1[0]));
                            jSONObject6.put("y", ct2Var.f3976a.a(context, iArrQ2[1] - iArrQ1[1]));
                            jSONObject6.put("relative_to", "ad_view");
                            jSONObjectY1 = jSONObject6;
                        }
                        jSONObject3.put("visible_bounds", jSONObjectY1);
                        if (view2 instanceof TextView) {
                            TextView textView = (TextView) view2;
                            jSONObject3.put("text_color", textView.getCurrentTextColor());
                            jSONObject3.put("font_size", textView.getTextSize());
                            jSONObject3.put("text", textView.getText());
                        }
                        jSONObject3.put("is_clickable", map2 != null && map2.containsKey(next.getKey()) && view2.isClickable());
                        jSONObject = jSONObject5;
                        try {
                            jSONObject.put(next.getKey(), jSONObject3);
                        } catch (JSONException unused) {
                            t1("Unable to get asset views information");
                        }
                    } catch (JSONException unused2) {
                        jSONObject = jSONObject5;
                    }
                } catch (JSONException unused3) {
                    jSONObject = jSONObject2;
                }
                jSONObject2 = jSONObject;
                it = it2;
            }
        }
        return jSONObject2;
    }

    public static void k(boolean z, @RecentlyNonNull Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static <T> b20<T> k0(fr0 fr0Var, mg1 mg1Var, bk1 bk1Var, iw iwVar, az0<T> az0Var, l80 l80Var, hg1 hg1Var, hs0 hs0Var, y30 y30Var, Executor executor, ur0 ur0Var, mv0 mv0Var) {
        return new b20<>(fr0Var, mg1Var, bk1Var, iwVar, az0Var, l80Var, hg1Var, hs0Var, y30Var, executor, ur0Var, mv0Var);
    }

    public static void k1(String str, Throwable th) {
        if (A1(3)) {
            Log.d("Ads", str, th);
        }
    }

    public static void l(float f2, float f3, float f4) {
        if (f2 >= f3) {
            throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        }
        if (f3 >= f4) {
            throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    public static of2 l0(kr2 kr2Var) {
        boolean z;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, String> map = kr2Var.f5710c;
        if (map == null) {
            return null;
        }
        String str = map.get("Date");
        long jF0 = str != null ? F0(str) : 0L;
        String str2 = map.get("Cache-Control");
        int i = 0;
        if (str2 != null) {
            String[] strArrSplit = str2.split(",", 0);
            z = false;
            j = 0;
            j2 = 0;
            while (i < strArrSplit.length) {
                String strTrim = strArrSplit[i].trim();
                if (strTrim.equals("no-cache") || strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (strTrim.startsWith("stale-while-revalidate=")) {
                    j2 = Long.parseLong(strTrim.substring(23));
                } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                    z = true;
                }
                i++;
            }
            i = 1;
        } else {
            z = false;
            j = 0;
            j2 = 0;
        }
        String str3 = map.get("Expires");
        long jF1 = str3 != null ? F0(str3) : 0L;
        String str4 = map.get("Last-Modified");
        long jF2 = str4 != null ? F0(str4) : 0L;
        String str5 = map.get("ETag");
        if (i != 0) {
            j4 = jCurrentTimeMillis + (j * 1000);
            if (z) {
                j5 = j4;
            } else {
                Long.signum(j2);
                j5 = (j2 * 1000) + j4;
            }
            j3 = j5;
        } else {
            j3 = 0;
            if (jF0 <= 0 || jF1 < jF0) {
                j4 = 0;
            } else {
                j4 = jCurrentTimeMillis + (jF1 - jF0);
                j3 = j4;
            }
        }
        of2 of2Var = new of2();
        of2Var.f6471a = kr2Var.f5709b;
        of2Var.f6472b = str5;
        of2Var.f = j4;
        of2Var.f6475e = j3;
        of2Var.f6473c = jF0;
        of2Var.f6474d = jF2;
        of2Var.g = map;
        of2Var.h = kr2Var.f5711d;
        return of2Var;
    }

    public static double l1(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        return ((double) (((((bArr[0] << 24) & (-16777216)) | ((bArr[1] << 16) & 16711680)) | ((bArr[2] << 8) & 65280)) | (bArr[3] & 255))) / 1.073741824E9d;
    }

    @Deprecated
    public static long m(@RecentlyNonNull InputStream inputStream, @RecentlyNonNull OutputStream outputStream, boolean z, int i) {
        byte[] bArr = new byte[i];
        long j = 0;
        while (true) {
            try {
                int i2 = inputStream.read(bArr, 0, i);
                if (i2 == -1) {
                    break;
                }
                j += (long) i2;
                outputStream.write(bArr, 0, i2);
            } catch (Throwable th) {
                if (z) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                }
                throw th;
            }
        }
        if (z) {
            try {
                inputStream.close();
            } catch (IOException unused3) {
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException unused4) {
                }
            }
        }
        return j;
    }

    public static xr2 m0(Throwable th) {
        if (th instanceof lv0) {
            lv0 lv0Var = (lv0) th;
            return U0(lv0Var.f8212b, lv0Var.f5923c);
        }
        if (th instanceof wp0) {
            return th.getMessage() == null ? d1(((wp0) th).f8212b, null, null) : d1(((wp0) th).f8212b, th.getMessage(), null);
        }
        if (!(th instanceof c.d.b.a.a.v.b.q)) {
            return d1(1, null, null);
        }
        c.d.b.a.a.v.b.q qVar = (c.d.b.a.a.v.b.q) th;
        return new xr2(qVar.f3107b, wh1.F(qVar.getMessage()), "com.google.android.gms.ads", null, null);
    }

    public static JSONObject m1(String str, Context context, Point point, Point point2) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    int i = point2.x;
                    ct2 ct2Var = ct2.j;
                    jSONObject3.put("x", ct2Var.f3976a.a(context, i));
                    jSONObject3.put("y", ct2Var.f3976a.a(context, point2.y));
                    jSONObject3.put("start_x", ct2Var.f3976a.a(context, point.x));
                    jSONObject3.put("start_y", ct2Var.f3976a.a(context, point.y));
                    jSONObject = jSONObject3;
                } catch (JSONException e2) {
                    p1("Error occurred while putting signals into JSON object.", e2);
                }
                jSONObject2.put("click_point", jSONObject);
                jSONObject2.put("asset_id", str);
                return jSONObject2;
            } catch (Exception e3) {
                e = e3;
                jSONObject = jSONObject2;
                p1("Error occurred while grabbing click signals.", e);
                return jSONObject;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    @RecentlyNonNull
    public static Bundle n(@RecentlyNonNull Parcel parcel, int i) {
        int iT = T(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iT);
        return bundle;
    }

    public static <T> T n0(Context context, String str, qm<IBinder, T> qmVar) throws rm {
        try {
            try {
                return qmVar.a(DynamiteModule.d(context, DynamiteModule.f10652b, ModuleDescriptor.MODULE_ID).c(str));
            } catch (Exception e2) {
                throw new rm(e2);
            }
        } catch (Exception e3) {
            throw new rm(e3);
        }
    }

    public static void n1(String str) {
        if (A1(6)) {
            Log.e("Ads", str);
        }
    }

    @RecentlyNonNull
    public static byte[] o(@RecentlyNonNull Parcel parcel, int i) {
        int iT = T(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iT);
        return bArrCreateByteArray;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005e A[Catch: all -> 0x006f, TryCatch #2 {, blocks: (B:12:0x002e, B:14:0x0032, B:16:0x0040, B:18:0x0052, B:19:0x005e, B:20:0x0065), top: B:29:0x002e }] */
    @Deprecated
    public static <T> T o0(Context context, Callable<T> callable) {
        try {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                return callable.call();
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        } catch (Throwable th) {
            p1("Unexpected exception.", th);
            synchronized (ih.f) {
                if (ih.g == null) {
                    if (n4.f6191e.d().booleanValue()) {
                        if (((Boolean) ct2.j.f.a(w2.s4)).booleanValue()) {
                            ih.g = new jh();
                        } else {
                            ih.g = new ih(context, tm.t());
                        }
                    } else {
                        ih.g = new jh();
                    }
                }
                ih.g.a(th, "StrictModeUtil.runWithLaxStrictMode");
                return null;
            }
        }
    }

    public static void o1(Bundle bundle, String str, List<String> list) {
        if (list != null) {
            bundle.putStringArrayList(str, new ArrayList<>(list));
        }
    }

    @RecentlyNonNull
    public static int[] p(@RecentlyNonNull Parcel parcel, int i) {
        int iT = T(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iT);
        return iArrCreateIntArray;
    }

    public static /* synthetic */ String p0(int i) {
        switch (i) {
            case 1:
                return "PLATFORM_VERSION_TOO_LOW";
            case 2:
                return "CONTEXT_NOT_AN_ACTIVITY";
            case 3:
                return "CONTEXT_NULL";
            case 4:
                return "CCT_NOT_SUPPORTED";
            case 5:
                return "CCT_READY_TO_OPEN";
            case 6:
                return "ACTIVITY_NOT_FOUND";
            case 7:
                return "EMPTY_URL";
            case 8:
                return "UNKNOWN";
            default:
                return "WRONG_EXP_SETUP";
        }
    }

    public static void p1(String str, Throwable th) {
        if (A1(6)) {
            Log.e("Ads", str, th);
        }
    }

    @RecentlyNonNull
    public static <T extends Parcelable> T q(@RecentlyNonNull Parcel parcel, int i, @RecentlyNonNull Parcelable.Creator<T> creator) {
        int iT = T(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iT);
        return tCreateFromParcel;
    }

    public static String q0(String str, Context context, boolean z) {
        String strI;
        o2<Boolean> o2Var = w2.d0;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue() && !z) {
            return str;
        }
        u uVar = u.B;
        if (!uVar.x.f(context) || TextUtils.isEmpty(str) || (strI = uVar.x.i(context)) == null) {
            return str;
        }
        if (!((Boolean) ct2Var.f.a(w2.V)).booleanValue()) {
            if (str.contains("fbs_aeid")) {
                return str;
            }
            if (g1.x(str, uVar.f3184c.f3063a, (String) ct2Var.f.a(w2.T))) {
                uVar.x.n(context, "_ac", strI, null);
                return R0(e1(str, context), "fbs_aeid", strI).toString();
            }
            if (!g1.x(str, uVar.f3184c.f3064b, (String) ct2Var.f.a(w2.U))) {
                return str;
            }
            uVar.x.n(context, "_ai", strI, null);
            return R0(e1(str, context), "fbs_aeid", strI).toString();
        }
        String str2 = (String) ct2Var.f.a(w2.W);
        if (!str.contains(str2)) {
            return str;
        }
        if (g1.x(str, uVar.f3184c.f3063a, (String) ct2Var.f.a(w2.T))) {
            uVar.x.n(context, "_ac", strI, null);
            return e1(str, context).replace(str2, strI);
        }
        if (!g1.x(str, uVar.f3184c.f3064b, (String) ct2Var.f.a(w2.U))) {
            return str;
        }
        uVar.x.n(context, "_ai", strI, null);
        return e1(str, context).replace(str2, strI);
    }

    public static int[] q1(View view) {
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationOnScreen(iArr);
        }
        return iArr;
    }

    @RecentlyNonNull
    public static String r(@RecentlyNonNull Parcel parcel, int i) {
        int iT = T(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iT);
        return string;
    }

    public static String r0(JSONObject jSONObject, String str, String str2) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray(str2)) != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("including");
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("excluding");
                    if (P0(jSONArrayOptJSONArray2, str) && !P0(jSONArrayOptJSONArray3, str)) {
                        return jSONObjectOptJSONObject.optString("effective_ad_unit_id", "");
                    }
                }
            }
        }
        return "";
    }

    public static Point r1(MotionEvent motionEvent, View view) {
        int[] iArrQ1 = q1(view);
        float rawX = motionEvent.getRawX();
        return new Point(((int) rawX) - iArrQ1[0], ((int) motionEvent.getRawY()) - iArrQ1[1]);
    }

    @RecentlyNonNull
    public static String[] s(@RecentlyNonNull Parcel parcel, int i) {
        int iT = T(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iT);
        return strArrCreateStringArray;
    }

    public static <T> Set<T> s0(int i, boolean z) {
        return i <= (true != z ? 256 : 128) ? new b.f.c(i) : new HashSet(i, true != z ? 1.0f : 0.75f);
    }

    public static void s1(String str) {
        if (A1(4)) {
            Log.i("Ads", str);
        }
    }

    @RecentlyNonNull
    public static ArrayList<String> t(@RecentlyNonNull Parcel parcel, int i) {
        int iT = T(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iT);
        return arrayListCreateStringArrayList;
    }

    public static void t0(Context context) {
        boolean z;
        Object obj = pm.f6701b;
        boolean z2 = false;
        if (d4.f4028a.d().booleanValue()) {
            try {
                if (Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0) {
                    z2 = true;
                }
            } catch (Exception e2) {
                w1("Fail to determine debug setting.", e2);
            }
        }
        if (z2) {
            synchronized (pm.f6701b) {
                z = pm.f6702c;
            }
            if (z) {
                return;
            }
            ct1<?> ct1VarB = new t0(context).b();
            s1("Updating ad debug logging enablement.");
            v0(ct1VarB, "AdDebugLogUpdater.updateEnablement");
        }
    }

    public static void t1(String str) {
        if (A1(5)) {
            Log.w("Ads", str);
        }
    }

    @RecentlyNonNull
    public static <T> T[] u(@RecentlyNonNull Parcel parcel, int i, @RecentlyNonNull Parcelable.Creator<T> creator) {
        int iT = T(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iT);
        return tArr;
    }

    public static void u0(Parcel parcel, int i, int i2) {
        int iT = T(parcel, i);
        if (iT == i2) {
            return;
        }
        String hexString = Integer.toHexString(iT);
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 46);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(iT);
        throw new c.d.b.a.b.i.k.b(c.a.a.a.a.g(sb, " (0x", hexString, ")"), parcel);
    }

    public static boolean u1(Context context, wf1 wf1Var) {
        aq1 aq1Var;
        if (!wf1Var.I) {
            return false;
        }
        o2<Boolean> o2Var = w2.x4;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            return ((Boolean) ct2Var.f.a(w2.A4)).booleanValue();
        }
        String str = (String) ct2Var.f.a(w2.y4);
        if (!str.isEmpty() && context != null) {
            String packageName = context.getPackageName();
            Iterator<String> it = ((zp1) bq1.a(new rp1(';')).b(str)).iterator();
            do {
                aq1Var = (aq1) it;
                if (aq1Var.hasNext()) {
                }
            } while (!((String) aq1Var.next()).equals(packageName));
            return true;
        }
        return false;
    }

    public static void v(@RecentlyNonNull Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            throw new c.d.b.a.b.i.k.b(c.a.a.a.a.o(37, "Overread allowed size end=", i), parcel);
        }
    }

    public static void v0(ct1<?> ct1Var, String str) {
        an anVar = new an(str);
        ct1Var.d(new vs1(ct1Var, anVar), zm.f);
    }

    public static WindowManager.LayoutParams v1() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 0, 0, -2);
        layoutParams.flags = ((Integer) ct2.j.f.a(w2.z4)).intValue();
        layoutParams.type = 2;
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    public static boolean w(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static void w0(String str) {
        if (a1()) {
            Log.v("Ads", str);
        }
    }

    public static void w1(String str, Throwable th) {
        if (A1(5)) {
            Log.w("Ads", str, th);
        }
    }

    public static int x(List<ImageHeaderParser> list, InputStream inputStream, c.b.a.l.u.c0.b bVar) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new w(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return y(list, new i(inputStream, bVar));
    }

    public static boolean x0(int i) {
        o2<Boolean> o2Var = w2.D1;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            return ((Boolean) ct2Var.f.a(w2.E1)).booleanValue() || i <= 15299999;
        }
        return true;
    }

    public static String x1(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length < 4) {
            return str;
        }
        int lineNumber = stackTrace[3].getLineNumber();
        StringBuilder sb = new StringBuilder(str.length() + 13);
        sb.append(str);
        sb.append(" @");
        sb.append(lineNumber);
        return sb.toString();
    }

    public static int y(List<ImageHeaderParser> list, k kVar) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iA = kVar.a(list.get(i));
            if (iA != -1) {
                return iA;
            }
        }
        return -1;
    }

    @TargetApi(21)
    public static boolean y0(@RecentlyNonNull Context context) {
        if (f2125d == null) {
            f2125d = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f2125d.booleanValue();
    }

    public static JSONObject y1(Context context, Rect rect) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i = rect.right;
        int i2 = rect.left;
        ct2 ct2Var = ct2.j;
        jSONObject.put("width", ct2Var.f3976a.a(context, i - i2));
        jSONObject.put("height", ct2Var.f3976a.a(context, rect.bottom - rect.top));
        jSONObject.put("x", ct2Var.f3976a.a(context, rect.left));
        jSONObject.put("y", ct2Var.f3976a.a(context, rect.top));
        jSONObject.put("relative_to", "self");
        return jSONObject;
    }

    public static ImageHeaderParser.ImageType z(List<ImageHeaderParser> list, InputStream inputStream, c.b.a.l.u.c0.b bVar) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new w(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return A(list, new c.b.a.l.f(inputStream));
    }

    public static boolean z0(Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return bundle == null && bundle2 == null;
        }
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj == null || obj2 == null) {
                return obj == null && obj2 == null;
            }
            if (obj instanceof Bundle) {
                if (!(obj2 instanceof Bundle) || !z0((Bundle) obj, (Bundle) obj2)) {
                    return false;
                }
            } else if (obj.getClass().isArray()) {
                int length = Array.getLength(obj);
                if (!obj2.getClass().isArray() || length != Array.getLength(obj2)) {
                    return false;
                }
                for (int i = 0; i < length; i++) {
                    if (!w(Array.get(obj, i), Array.get(obj2, i))) {
                        return false;
                    }
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    public static void z1(String str, Throwable th) {
        if (A1(5)) {
            String strX1 = x1(str);
            if (th != null) {
                w1(strX1, th);
            } else {
                t1(strX1);
            }
        }
    }
}
