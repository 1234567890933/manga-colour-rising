package c.d.b.a.f.b;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import c.d.b.a.e.a.wh1;
import c.d.b.a.e.d.hc;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes.dex */
public final class w9 extends t5 {
    public static final String[] g = {"firebase_", "google_", "ga_"};
    public static final String[] h = {"_err"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SecureRandom f9810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f9811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9812e;
    public Integer f;

    public w9(w4 w4Var) {
        super(w4Var);
        this.f = null;
        this.f9811d = new AtomicLong(0L);
    }

    public static Bundle A(List<v9> list) {
        Bundle bundle = new Bundle();
        if (list == null) {
            return bundle;
        }
        for (v9 v9Var : list) {
            String str = v9Var.f;
            if (str != null) {
                bundle.putString(v9Var.f9783c, str);
            } else {
                Long l = v9Var.f9785e;
                if (l != null) {
                    bundle.putLong(v9Var.f9783c, l.longValue());
                } else {
                    Double d2 = v9Var.h;
                    if (d2 != null) {
                        bundle.putDouble(v9Var.f9783c, d2.doubleValue());
                    }
                }
            }
        }
        return bundle;
    }

    public static String E(String str, int i, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i) {
            return str;
        }
        if (z) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i))).concat("...");
        }
        return null;
    }

    public static void F(Bundle bundle, int i, String str, Object obj) {
        if (l0(bundle, i)) {
            bundle.putString("_ev", E(str, 40, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", String.valueOf(obj).length());
                }
            }
        }
    }

    public static boolean U(Context context) {
        Objects.requireNonNull(context, "null reference");
        return k0(context, Build.VERSION.SDK_INT >= 24 ? "com.google.android.gms.measurement.AppMeasurementJobService" : "com.google.android.gms.measurement.AppMeasurementService");
    }

    public static boolean V(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        return "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra);
    }

    public static boolean W(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static boolean X(String str) {
        b.v.c.f(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static boolean d0(String str, String str2, String str3, String str4) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            return !str.equals(str2);
        }
        if (zIsEmpty && zIsEmpty2) {
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                return !TextUtils.isEmpty(str4);
            }
            return !str3.equals(str4);
        }
        if (zIsEmpty || !zIsEmpty2) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    public static boolean e0(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (q0(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] g0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static ArrayList<Bundle> j0(List<na> list) {
        if (list == null) {
            return new ArrayList<>(0);
        }
        ArrayList<Bundle> arrayList = new ArrayList<>(list.size());
        for (na naVar : list) {
            Bundle bundle = new Bundle();
            bundle.putString("app_id", naVar.f9628b);
            bundle.putString("origin", naVar.f9629c);
            bundle.putLong("creation_timestamp", naVar.f9631e);
            bundle.putString("name", naVar.f9630d.f9783c);
            wh1.N(bundle, naVar.f9630d.t());
            bundle.putBoolean("active", naVar.f);
            String str = naVar.g;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            p pVar = naVar.h;
            if (pVar != null) {
                bundle.putString("timed_out_event_name", pVar.f9649b);
                o oVar = naVar.h.f9650c;
                if (oVar != null) {
                    bundle.putBundle("timed_out_event_params", oVar.u());
                }
            }
            bundle.putLong("trigger_timeout", naVar.i);
            p pVar2 = naVar.j;
            if (pVar2 != null) {
                bundle.putString("triggered_event_name", pVar2.f9649b);
                o oVar2 = naVar.j.f9650c;
                if (oVar2 != null) {
                    bundle.putBundle("triggered_event_params", oVar2.u());
                }
            }
            bundle.putLong("triggered_timestamp", naVar.f9630d.f9784d);
            bundle.putLong("time_to_live", naVar.k);
            p pVar3 = naVar.l;
            if (pVar3 != null) {
                bundle.putString("expired_event_name", pVar3.f9649b);
                o oVar3 = naVar.l.f9650c;
                if (oVar3 != null) {
                    bundle.putBundle("expired_event_params", oVar3.u());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean k0(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean l0(Bundle bundle, int i) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    public static boolean q0(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return str.equals(str2);
    }

    public static boolean r0(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static long u(long j, long j2) {
        return ((j2 * 60000) + j) / 86400000;
    }

    public static long v(o oVar) {
        long length = 0;
        if (oVar == null) {
            return 0L;
        }
        Iterator<String> it = oVar.f9632b.keySet().iterator();
        while (it.hasNext()) {
            Object objT = oVar.t(it.next());
            if (objT instanceof Parcelable[]) {
                length += (long) ((Parcelable[]) objT).length;
            }
        }
        return length;
    }

    public static long w(byte[] bArr) {
        Objects.requireNonNull(bArr, "null reference");
        int i = 0;
        b.v.c.j(bArr.length > 0);
        long j = 0;
        for (int length = bArr.length - 1; length >= 0 && length >= bArr.length - 8; length--) {
            j += (((long) bArr[length]) & 255) << i;
            i += 8;
        }
        return j;
    }

    public static MessageDigest x0() {
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public final p B(String str, String str2, Bundle bundle, String str3, long j, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (t(str2, z2) != 0) {
            l().f.b("Invalid conditional property event name", e().y(str2));
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle bundleZ = z(str, str2, bundle2, Collections.singletonList("_o"), false);
        if (z) {
            bundleZ = y(bundleZ);
        }
        return new p(str2, new o(bundleZ), str3, j);
    }

    public final Object C(int i, Object obj, boolean z, boolean z2) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return E(String.valueOf(obj), i, z);
        }
        if (!z2 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleY = y((Bundle) parcelable);
                if (!bundleY.isEmpty()) {
                    arrayList.add(bundleY);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final Object D(String str, Object obj) {
        if ("_ev".equals(str)) {
            return C(256, obj, true, true);
        }
        return C(r0(str) ? 256 : 100, obj, false, true);
    }

    public final void G(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            l().i.b("Params already contained engagement", Long.valueOf(j2));
        }
        bundle.putLong("_et", j + j2);
    }

    public final void H(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                f().I(bundle, str, bundle2.get(str));
            }
        }
    }

    public final void I(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            l().k.c("Not putting event parameter. Invalid value type. name, type", e().x(str), obj != null ? obj.getClass().getSimpleName() : null);
        }
    }

    public final void J(hc hcVar, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            hcVar.I(bundle);
        } catch (RemoteException e2) {
            this.f9757a.l().i.b("Error returning int value to wrapper", e2);
        }
    }

    public final void K(hc hcVar, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            hcVar.I(bundle);
        } catch (RemoteException e2) {
            this.f9757a.l().i.b("Error returning long value to wrapper", e2);
        }
    }

    public final void L(hc hcVar, Bundle bundle) {
        try {
            hcVar.I(bundle);
        } catch (RemoteException e2) {
            this.f9757a.l().i.b("Error returning bundle value to wrapper", e2);
        }
    }

    public final void M(hc hcVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            hcVar.I(bundle);
        } catch (RemoteException e2) {
            this.f9757a.l().i.b("Error returning string value to wrapper", e2);
        }
    }

    public final void N(hc hcVar, ArrayList<Bundle> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            hcVar.I(bundle);
        } catch (RemoteException e2) {
            this.f9757a.l().i.b("Error returning bundle list to wrapper", e2);
        }
    }

    public final void O(hc hcVar, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            hcVar.I(bundle);
        } catch (RemoteException e2) {
            this.f9757a.l().i.b("Error returning boolean value to wrapper", e2);
        }
    }

    public final void P(hc hcVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            hcVar.I(bundle);
        } catch (RemoteException e2) {
            this.f9757a.l().i.b("Error returning byte array to wrapper", e2);
        }
    }

    public final void Q(w3 w3Var, int i) {
        int i2 = 0;
        for (String str : new TreeSet(w3Var.f9793d.keySet())) {
            if (X(str) && (i2 = i2 + 1) > i) {
                StringBuilder sb = new StringBuilder(48);
                sb.append("Event can't contain more than ");
                sb.append(i);
                sb.append(" params");
                l().h.c(sb.toString(), e().u(w3Var.f9790a), e().s(w3Var.f9793d));
                l0(w3Var.f9793d, 5);
                w3Var.f9793d.remove(str);
            }
        }
    }

    public final void R(y9 y9Var, int i, String str, String str2, int i2) {
        S(y9Var, null, i, str, str2, i2);
    }

    public final void S(y9 y9Var, String str, int i, String str2, String str3, int i2) {
        Bundle bundle = new Bundle();
        l0(bundle, i);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", i2);
        }
        if (((c.d.b.a.e.d.i8) c.d.b.a.e.d.j8.f9026c.zza()).zza() && this.f9757a.g.j(r.O0)) {
            y9Var.a(str, bundle);
        } else {
            this.f9757a.s().H("auto", "_err", bundle);
        }
    }

    public final void T(String str, String str2, String str3, Bundle bundle, List<String> list, boolean z) {
        int iU0;
        int iS;
        if (bundle == null) {
            return;
        }
        int i = 0;
        for (String str4 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str4)) {
                iU0 = z ? u0(str4) : 0;
                if (iU0 == 0) {
                    iU0 = w0(str4);
                }
            } else {
                iU0 = 0;
            }
            if (iU0 != 0) {
                F(bundle, iU0, str4, iU0 == 3 ? str4 : null);
                bundle.remove(str4);
            } else {
                if (W(bundle.get(str4))) {
                    l().k.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str4);
                    iS = 22;
                } else {
                    iS = s(str, str2, str4, bundle.get(str4), bundle, list, z, false);
                }
                if (iS != 0 && !"_ev".equals(str4)) {
                    F(bundle, iS, str4, bundle.get(str4));
                } else if (X(str4) && !e0(str4, w5.f9802d) && (i = i + 1) > 0) {
                    l().h.c("Item cannot contain custom parameters", e().u(str2), e().s(bundle));
                    l0(bundle, 23);
                }
                bundle.remove(str4);
            }
        }
    }

    @SuppressLint({"ApplySharedPref"})
    public final boolean Y(String str, double d2) {
        try {
            SharedPreferences.Editor editorEdit = this.f9757a.f9794a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            editorEdit.putString("deeplink", str);
            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(d2));
            return editorEdit.commit();
        } catch (Exception e2) {
            l().f.b("Failed to persist Deferred Deep Link. exception", e2);
            return false;
        }
    }

    public final boolean Z(String str, int i, String str2) {
        if (str2 == null) {
            l().h.b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        }
        l().h.d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
        return false;
    }

    public final boolean a0(String str, String str2) {
        if (str2 == null) {
            l().h.b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            l().h.b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            l().h.c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                l().h.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final boolean b0(String str, String str2, int i, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String strValueOf = String.valueOf(obj);
            if (strValueOf.codePointCount(0, strValueOf.length()) > i) {
                l().k.d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(strValueOf.length()));
                return false;
            }
        }
        return true;
    }

    public final boolean c0(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str)) {
            Objects.requireNonNull(str, "null reference");
            if (str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                return true;
            }
            if (this.f9757a.v()) {
                l().h.b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", s3.s(str));
            }
            return false;
        }
        if (c.d.b.a.e.d.fa.a() && this.f9757a.g.j(r.j0) && !TextUtils.isEmpty(str3)) {
            return true;
        }
        if (TextUtils.isEmpty(str2)) {
            if (this.f9757a.v()) {
                l().h.a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
            return false;
        }
        Objects.requireNonNull(str2, "null reference");
        if (str2.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
            return true;
        }
        l().h.b("Invalid admob_app_id. Analytics disabled.", s3.s(str2));
        return false;
    }

    public final boolean f0(String str, String[] strArr, String[] strArr2, String str2) {
        boolean z;
        if (str2 == null) {
            l().h.b("Name is required and can't be null. Type", str);
            return false;
        }
        String[] strArr3 = g;
        int length = strArr3.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            if (str2.startsWith(strArr3[i])) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            l().h.c("Name starts with reserved prefix. Type, name", str, str2);
            return false;
        }
        if (strArr == null || !e0(str2, strArr) || (strArr2 != null && e0(str2, strArr2))) {
            return true;
        }
        l().h.c("Name is reserved. Type, name", str, str2);
        return false;
    }

    @Override // c.d.b.a.f.b.t5
    public final void h() {
        b();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                l().i.a("Utils falling back to Random for random id");
            }
        }
        this.f9811d.set(jNextLong);
    }

    public final int h0(String str) {
        if (!m0("user property", str)) {
            return 6;
        }
        if (f0("user property", z5.f9860a, null, str)) {
            return !Z("user property", 24, str) ? 6 : 0;
        }
        return 15;
    }

    public final int i0(String str, Object obj) {
        int iZ0;
        String str2;
        if ("_ldl".equals(str)) {
            iZ0 = z0(str);
            str2 = "user property referrer";
        } else {
            iZ0 = z0(str);
            str2 = "user property";
        }
        return b0(str2, str, iZ0, obj) ? 0 : 7;
    }

    public final boolean m0(String str, String str2) {
        if (str2 == null) {
            l().h.b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            l().h.b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt) && iCodePointAt != 95) {
            l().h.c("Name must start with a letter or _ (underscore). Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                l().h.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final Object n0(String str, Object obj) {
        boolean zEquals = "_ldl".equals(str);
        int iZ0 = z0(str);
        return zEquals ? C(iZ0, obj, true, false) : C(iZ0, obj, false, false);
    }

    public final boolean o0(Context context, String str) {
        u3 u3Var;
        String str2;
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfo = c.d.b.a.b.l.b.a(context).f3355a.getPackageManager().getPackageInfo(str, 64);
            if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e2) {
            e = e2;
            u3Var = l().f;
            str2 = "Package name not found";
            u3Var.b(str2, e);
            return true;
        } catch (CertificateException e3) {
            e = e3;
            u3Var = l().f;
            str2 = "Error obtaining certificate";
            u3Var.b(str2, e);
            return true;
        }
    }

    public final boolean p0(String str) {
        b();
        if (c.d.b.a.b.l.b.a(this.f9757a.f9794a).f3355a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        l().m.b("Permission not granted", str);
        return false;
    }

    @Override // c.d.b.a.f.b.t5
    public final boolean r() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0097  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    public final int s(String str, String str2, String str3, Object obj, Bundle bundle, List<String> list, boolean z, boolean z2) {
        int i;
        int size;
        boolean z3;
        ArrayList arrayList;
        Parcelable[] parcelableArr;
        b();
        boolean z4 = true;
        if (!W(obj)) {
            i = 0;
        } else {
            if (!z2) {
                return 21;
            }
            if (!e0(str3, w5.f9801c)) {
                return 20;
            }
            s7 s7VarX = this.f9757a.x();
            s7VarX.b();
            s7VarX.t();
            if (!(!s7VarX.G() || s7VarX.f().y0() >= 200900)) {
                return 25;
            }
            boolean z5 = obj instanceof Parcelable[];
            if (z5) {
                size = ((Parcelable[]) obj).length;
            } else {
                if (obj instanceof ArrayList) {
                    size = ((ArrayList) obj).size();
                } else {
                    z3 = true;
                }
                if (z3) {
                    i = 0;
                } else {
                    if (z5) {
                        parcelableArr = (Parcelable[]) obj;
                        if (parcelableArr.length > 200) {
                            bundle.putParcelableArray(str3, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                        }
                    } else if (obj instanceof ArrayList) {
                        arrayList = (ArrayList) obj;
                        if (arrayList.size() > 200) {
                            bundle.putParcelableArrayList(str3, new ArrayList<>(arrayList.subList(0, 200)));
                        }
                    }
                    i = 17;
                }
            }
            if (size > 200) {
                l().k.d("Parameter array is too long; discarded. Value kind, name, array length", "param", str3, Integer.valueOf(size));
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                if (z5) {
                    parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str3, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str3, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
                i = 17;
            } else {
                i = 0;
            }
        }
        if (b0("param", str3, ((this.f9757a.g.t(str, r.R) && r0(str2)) || r0(str3)) ? 256 : 100, obj)) {
            return i;
        }
        if (!z2) {
            return 4;
        }
        if (obj instanceof Bundle) {
            T(str, str2, str3, (Bundle) obj, list, z);
        } else if (!(obj instanceof Parcelable[])) {
            if (!(obj instanceof ArrayList)) {
                z4 = false;
                break;
            }
            ArrayList arrayList2 = (ArrayList) obj;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                int i3 = i2 + 1;
                if (!(obj2 instanceof Bundle)) {
                    l().k.c("All ArrayList elements must be of type Bundle. Value type, name", obj2.getClass(), str3);
                    z4 = false;
                    break;
                }
                T(str, str2, str3, (Bundle) obj2, list, z);
                i2 = i3;
            }
        } else {
            for (Parcelable parcelable : (Parcelable[]) obj) {
                if (!(parcelable instanceof Bundle)) {
                    l().k.c("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str3);
                    z4 = false;
                    break;
                }
                T(str, str2, str3, (Bundle) parcelable, list, z);
            }
        }
        if (z4) {
            return i;
        }
        return 4;
    }

    public final boolean s0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f9757a.g.d("debug.firebase.analytics.app", "").equals(str);
    }

    public final int t(String str, boolean z) {
        String[] strArr = x5.f9822a;
        if (!m0("event", str)) {
            return 2;
        }
        if (z) {
            if (!f0("event", strArr, x5.f9823b, str)) {
                return 13;
            }
        } else if (!f0("event", strArr, null, str)) {
            return 13;
        }
        return !Z("event", 40, str) ? 2 : 0;
    }

    public final long t0() {
        long andIncrement;
        long j;
        if (this.f9811d.get() != 0) {
            synchronized (this.f9811d) {
                this.f9811d.compareAndSet(-1L, 1L);
                andIncrement = this.f9811d.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (this.f9811d) {
            long jNextLong = new Random(System.nanoTime() ^ this.f9757a.n.a()).nextLong();
            int i = this.f9812e + 1;
            this.f9812e = i;
            j = jNextLong + ((long) i);
        }
        return j;
    }

    public final int u0(String str) {
        if (!a0("event param", str)) {
            return 3;
        }
        if (f0("event param", null, null, str)) {
            return !Z("event param", 40, str) ? 3 : 0;
        }
        return 14;
    }

    public final SecureRandom v0() {
        b();
        if (this.f9810c == null) {
            this.f9810c = new SecureRandom();
        }
        return this.f9810c;
    }

    public final int w0(String str) {
        if (!m0("event param", str)) {
            return 3;
        }
        if (f0("event param", null, null, str)) {
            return !Z("event param", 40, str) ? 3 : 0;
        }
        return 14;
    }

    public final Bundle x(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                queryParameter = uri.getQueryParameter("utm_campaign");
                queryParameter2 = uri.getQueryParameter("utm_source");
                queryParameter3 = uri.getQueryParameter("utm_medium");
                queryParameter4 = uri.getQueryParameter("gclid");
            } else {
                queryParameter = null;
                queryParameter2 = null;
                queryParameter3 = null;
                queryParameter4 = null;
            }
            if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4)) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString("campaign", queryParameter);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("source", queryParameter2);
            }
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString("medium", queryParameter3);
            }
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("gclid", queryParameter4);
            }
            String queryParameter5 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("term", queryParameter5);
            }
            String queryParameter6 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString("content", queryParameter6);
            }
            String queryParameter7 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("aclid", queryParameter7);
            }
            String queryParameter8 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("cp1", queryParameter8);
            }
            String queryParameter9 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter9)) {
                bundle.putString("anid", queryParameter9);
            }
            return bundle;
        } catch (UnsupportedOperationException e2) {
            l().i.b("Install referrer url isn't a hierarchical URI", e2);
            return null;
        }
    }

    public final Bundle y(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objD = D(str, bundle.get(str));
                if (objD == null) {
                    l().k.b("Param value can't be null", e().x(str));
                } else {
                    I(bundle2, str, objD);
                }
            }
        }
        return bundle2;
    }

    public final int y0() {
        if (this.f == null) {
            this.f = Integer.valueOf(c.d.b.a.b.d.f3267b.a(this.f9757a.f9794a) / 1000);
        }
        return this.f.intValue();
    }

    public final Bundle z(String str, String str2, Bundle bundle, List list, boolean z) {
        int iU0;
        int i;
        w9 w9Var = this;
        boolean zE0 = e0(str2, x5.f9825d);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        int iS = w9Var.f9757a.g.s();
        int i2 = 0;
        for (String str3 : w9Var.f9757a.g.t(str, r.Z) ? new TreeSet<>(bundle.keySet()) : bundle.keySet()) {
            if (list == null || !list.contains(str3)) {
                iU0 = z ? w9Var.u0(str3) : 0;
                if (iU0 == 0) {
                    iU0 = w9Var.w0(str3);
                }
            } else {
                iU0 = 0;
            }
            if (iU0 != 0) {
                F(bundle2, iU0, str3, iU0 == 3 ? str3 : null);
                bundle2.remove(str3);
                i = iS;
            } else {
                i = iS;
                int iS2 = s(str, str2, str3, bundle.get(str3), bundle2, list, z, zE0);
                if (iS2 == 17) {
                    F(bundle2, iS2, str3, Boolean.FALSE);
                } else if (iS2 != 0 && !"_ev".equals(str3)) {
                    F(bundle2, iS2, iS2 == 21 ? str2 : str3, bundle.get(str3));
                    bundle2.remove(str3);
                }
                if (X(str3)) {
                    int i3 = i2 + 1;
                    if (i3 > i) {
                        StringBuilder sb = new StringBuilder(48);
                        sb.append("Event can't contain more than ");
                        sb.append(i);
                        sb.append(" params");
                        l().h.c(sb.toString(), e().u(str2), e().s(bundle));
                        l0(bundle2, 5);
                        bundle2.remove(str3);
                        i2 = i3;
                    } else {
                        i2 = i3;
                    }
                }
                iS = i;
                w9Var = this;
            }
            iS = i;
            w9Var = this;
        }
        return bundle2;
    }

    public final int z0(String str) {
        if ("_ldl".equals(str)) {
            return 2048;
        }
        if ("_id".equals(str)) {
            return 256;
        }
        return (this.f9757a.g.j(r.h0) && "_lgclid".equals(str)) ? 100 : 36;
    }
}
