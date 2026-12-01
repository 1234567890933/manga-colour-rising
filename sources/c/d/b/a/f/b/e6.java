package c.d.b.a.f.b;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import c.d.b.a.e.a.wh1;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class e6 extends c5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a7 f9376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y5 f9377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set<b6> f9378e;
    public boolean f;
    public final AtomicReference<String> g;
    public final Object h;
    public d i;
    public int j;
    public final AtomicLong k;
    public long l;
    public int m;
    public final ca n;
    public boolean o;
    public final y9 p;

    public e6(w4 w4Var) {
        super(w4Var);
        this.f9378e = new CopyOnWriteArraySet();
        this.h = new Object();
        this.o = true;
        this.p = new s6(this);
        this.g = new AtomicReference<>();
        this.i = new d(null, null);
        this.j = 100;
        this.l = -1L;
        this.m = 100;
        this.k = new AtomicLong(0L);
        this.n = new ca(w4Var);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005c  */
    public static void C(e6 e6Var, d dVar, int i, long j, boolean z, boolean z2) {
        boolean z3;
        String str;
        Object obj;
        u3 u3Var;
        e6Var.b();
        e6Var.t();
        if (j > e6Var.l || !d.e(e6Var.m, i)) {
            f4 f4VarG = e6Var.g();
            Objects.requireNonNull(f4VarG);
            if (c.d.b.a.e.d.v8.a() && f4VarG.f9757a.g.j(r.H0)) {
                f4VarG.b();
                if (f4VarG.t(i)) {
                    SharedPreferences.Editor editorEdit = f4VarG.w().edit();
                    editorEdit.putString("consent_settings", dVar.d());
                    editorEdit.putInt("consent_source", i);
                    editorEdit.apply();
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            if (z3) {
                e6Var.l = j;
                e6Var.m = i;
                s7 s7VarP = e6Var.p();
                Objects.requireNonNull(s7VarP);
                if (c.d.b.a.e.d.v8.a() && s7VarP.f9757a.g.j(r.H0)) {
                    s7VarP.b();
                    s7VarP.t();
                    if (z) {
                        s7VarP.r().y();
                    }
                    if (s7VarP.E()) {
                        s7VarP.z(new g8(s7VarP, s7VarP.I(false)));
                    }
                }
                if (z2) {
                    e6Var.p().A(new AtomicReference<>());
                    return;
                }
                return;
            }
            u3 u3Var2 = e6Var.l().l;
            Integer numValueOf = Integer.valueOf(i);
            str = "Lower precedence consent source ignored, proposed source";
            u3Var = u3Var2;
            obj = numValueOf;
        } else {
            str = "Dropped out-of-date consent setting, proposed settings";
            u3Var = e6Var.l().l;
            obj = dVar;
        }
        u3Var.b(str, obj);
    }

    public final void A(d dVar, int i, long j) {
        boolean z;
        d dVar2;
        boolean z2;
        boolean zF;
        if (c.d.b.a.e.d.v8.a() && this.f9757a.g.j(r.H0)) {
            t();
            if (!(this.f9757a.g.j(r.I0) && i == 20) && dVar.f9347a == null && dVar.f9348b == null) {
                l().k.a("Discarding empty consent settings");
                return;
            }
            synchronized (this.h) {
                z = false;
                if (d.e(i, this.j)) {
                    zF = dVar.f(this.i);
                    if (dVar.k() && !this.i.k()) {
                        z = true;
                    }
                    d dVar3 = this.i;
                    Boolean bool = dVar.f9347a;
                    if (bool == null) {
                        bool = dVar3.f9347a;
                    }
                    Boolean bool2 = dVar.f9348b;
                    if (bool2 == null) {
                        bool2 = dVar3.f9348b;
                    }
                    d dVar4 = new d(bool, bool2);
                    this.i = dVar4;
                    this.j = i;
                    z2 = z;
                    z = true;
                    dVar2 = dVar4;
                } else {
                    dVar2 = dVar;
                    z2 = false;
                    zF = false;
                }
            }
            if (!z) {
                l().l.b("Ignoring lower-priority consent settings, proposed settings", dVar2);
                return;
            }
            long andIncrement = this.k.getAndIncrement();
            if (zF) {
                this.g.set(null);
                n().w(new z6(this, dVar2, j, i, andIncrement, z2));
            } else if (this.f9757a.g.j(r.I0) && (i == 40 || i == 20)) {
                n().w(new y6(this, dVar2, i, andIncrement, z2));
            } else {
                n().v(new b7(this, dVar2, i, andIncrement, z2));
            }
        }
    }

    public final void B(y5 y5Var) {
        y5 y5Var2;
        b();
        t();
        if (y5Var != null && y5Var != (y5Var2 = this.f9377d)) {
            b.v.c.k(y5Var2 == null, "EventInterceptor already set.");
        }
        this.f9377d = y5Var;
    }

    public final void D(Boolean bool, boolean z) {
        b();
        t();
        l().m.b("Setting app measurement enabled (FE)", bool);
        g().s(bool);
        if (c.d.b.a.e.d.v8.a() && this.f9757a.g.j(r.H0) && z) {
            f4 f4VarG = g();
            Objects.requireNonNull(f4VarG);
            if (c.d.b.a.e.d.v8.a() && f4VarG.f9757a.g.j(r.H0)) {
                f4VarG.b();
                SharedPreferences.Editor editorEdit = f4VarG.w().edit();
                if (bool != null) {
                    editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
                } else {
                    editorEdit.remove("measurement_enabled_from_api");
                }
                editorEdit.apply();
            }
        }
        if (c.d.b.a.e.d.v8.a() && this.f9757a.g.j(r.H0) && !this.f9757a.f() && bool.booleanValue()) {
            return;
        }
        P();
    }

    public final void E(String str, String str2, long j, Bundle bundle) {
        b();
        F(str, str2, j, bundle, true, this.f9377d == null || w9.r0(str2), false, null);
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0153  */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x014a, code lost:
    
        r6 = 13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        boolean zX;
        Bundle[] bundleArr;
        Object[] array;
        boolean z4;
        boolean z5;
        String[] strArr = x5.f9822a;
        b.v.c.f(str);
        Objects.requireNonNull(bundle, "null reference");
        b();
        t();
        if (!this.f9757a.d()) {
            l().m.a("Event not sent since app measurement is disabled");
            return;
        }
        List<String> list = j().i;
        if (list != null && !list.contains(str2)) {
            l().m.c("Dropping non-safelisted event. event name, origin", str2, str);
            return;
        }
        if (!this.f) {
            this.f = true;
            try {
                w4 w4Var = this.f9757a;
                try {
                    (!w4Var.f9798e ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, w4Var.f9794a.getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.f9757a.f9794a);
                } catch (Exception e2) {
                    l().i.b("Failed to invoke Tag Manager's initialize() method", e2);
                }
            } catch (ClassNotFoundException unused) {
                l().l.a("Tag Manager is not found and thus will not be used");
            }
        }
        if (this.f9757a.g.j(r.e0) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
            K("auto", "_lgclid", bundle.getString("gclid"), this.f9757a.n.a());
        }
        if (c.d.b.a.e.d.ga.a() && this.f9757a.g.j(r.z0) && z) {
            String[] strArr2 = w9.h;
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z5 = true;
                    break;
                } else {
                    if (strArr2[i].equals(str2)) {
                        z5 = false;
                        break;
                    }
                    i++;
                }
            }
            if (z5) {
                f().H(bundle, g().C.a());
            }
        }
        if (z3 && !"_iap".equals(str2)) {
            w9 w9VarT = this.f9757a.t();
            boolean z6 = c.d.b.a.e.d.z7.a() && this.f9757a.g.j(r.L0);
            int i2 = 2;
            if (w9VarT.a0("event", str2)) {
                if (z6) {
                    if (w9VarT.Z("event", 40, str2)) {
                        i2 = 0;
                    }
                } else if (w9VarT.Z("event", 40, str2)) {
                    i2 = 0;
                }
            }
            if (i2 != 0) {
                l().h.b("Invalid public event name. Event will not be logged (FE)", e().u(str2));
                this.f9757a.t();
                this.f9757a.t().R(this.p, i2, "_ev", w9.E(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
        }
        k7 k7VarW = q().w(false);
        if (k7VarW != null && !bundle.containsKey("_sc")) {
            k7VarW.f9536d = true;
        }
        j7.A(k7VarW, bundle, z && z3);
        boolean zEquals = "am".equals(str);
        boolean zR0 = w9.r0(str2);
        if (z && this.f9377d != null && !zR0 && !zEquals) {
            l().m.c("Passing event to registered event handler (FE)", e().u(str2), e().s(bundle));
            AppMeasurementDynamiteService.a aVar = (AppMeasurementDynamiteService.a) this.f9377d;
            Objects.requireNonNull(aVar);
            try {
                aVar.f10669a.O0(str, str2, bundle, j);
                return;
            } catch (RemoteException e3) {
                AppMeasurementDynamiteService.this.f10667b.l().i.b("Event interceptor threw exception", e3);
                return;
            }
        }
        if (this.f9757a.h()) {
            int iT = f().t(str2, c.d.b.a.e.d.z7.a() && this.f9757a.g.j(r.L0));
            if (iT != 0) {
                l().h.b("Invalid event name. Event will not be logged (FE)", e().u(str2));
                f();
                this.f9757a.t().S(this.p, str3, iT, "_ev", w9.E(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            String str4 = "_o";
            Bundle bundleZ = f().z(str3, str2, bundle, Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si")), z3);
            if (bundleZ != null && bundleZ.containsKey("_sc") && bundleZ.containsKey("_si")) {
                bundleZ.getString("_sn");
                bundleZ.getString("_sc");
                Long.valueOf(bundleZ.getLong("_si")).longValue();
            }
            if (this.f9757a.g.j(r.T) && q().w(false) != null && "_ae".equals(str2)) {
                long jB = s().f9852e.b();
                if (jB > 0) {
                    f().G(bundleZ, jB);
                }
            }
            if (c.d.b.a.e.d.c9.a() && this.f9757a.g.j(r.p0)) {
                if (!"auto".equals(str) && "_ssr".equals(str2)) {
                    w9 w9VarF = f();
                    String string = bundleZ.getString("_ffr");
                    String strTrim = c.d.b.a.b.k.g.a(string) ? null : string.trim();
                    if (w9.q0(strTrim, w9VarF.g().z.a())) {
                        w9VarF.l().m.a("Not logging duplicate session_start_with_rollout event");
                        z4 = false;
                    } else {
                        w9VarF.g().z.b(strTrim);
                        z4 = true;
                    }
                    if (!z4) {
                        return;
                    }
                } else if ("_ae".equals(str2)) {
                    String strA = f().g().z.a();
                    if (!TextUtils.isEmpty(strA)) {
                        bundleZ.putString("_ffr", strA);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleZ);
            f().v0().nextLong();
            if (g().u.a() > 0 && g().u(j) && g().w.b()) {
                l().n.a("Current session is expired, remove the session number, ID, and engagement time");
                K("auto", "_sid", null, this.f9757a.n.a());
                K("auto", "_sno", null, this.f9757a.n.a());
                K("auto", "_se", null, this.f9757a.n.a());
            }
            if (bundleZ.getLong("extend_session", 0L) == 1) {
                l().n.a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                this.f9757a.r().f9851d.b(j, true);
            }
            String[] strArr3 = (String[]) bundleZ.keySet().toArray(new String[bundleZ.size()]);
            Arrays.sort(strArr3);
            for (String str5 : strArr3) {
                f();
                Object obj = bundleZ.get(str5);
                if (obj instanceof Bundle) {
                    bundleArr = new Bundle[]{(Bundle) obj};
                } else {
                    if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        array = Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        array = arrayList2.toArray(new Bundle[arrayList2.size()]);
                    } else {
                        bundleArr = null;
                    }
                    bundleArr = (Bundle[]) array;
                }
                if (bundleArr != null) {
                    bundleZ.putParcelableArray(str5, bundleArr);
                }
            }
            int i3 = 0;
            while (i3 < arrayList.size()) {
                ArrayList arrayList3 = arrayList;
                Bundle bundleY = (Bundle) arrayList3.get(i3);
                String str6 = i3 != 0 ? "_ep" : str2;
                bundleY.putString(str4, str);
                if (z2) {
                    bundleY = f().y(bundleY);
                }
                Bundle bundle2 = bundleY;
                String str7 = str4;
                p pVar = new p(str6, new o(bundle2), str, j);
                s7 s7VarP = p();
                Objects.requireNonNull(s7VarP);
                s7VarP.b();
                s7VarP.t();
                o3 o3VarR = s7VarP.r();
                Objects.requireNonNull(o3VarR);
                Parcel parcelObtain = Parcel.obtain();
                pVar.writeToParcel(parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                if (bArrMarshall.length > 131072) {
                    o3VarR.l().g.a("Event is too long for local database. Sending event directly to service");
                    zX = false;
                } else {
                    zX = o3VarR.x(0, bArrMarshall);
                }
                s7VarP.z(new f8(s7VarP, true, zX, pVar, s7VarP.I(true), str3));
                if (!zEquals) {
                    Iterator<b6> it = this.f9378e.iterator();
                    while (it.hasNext()) {
                        it.next().a(str, str2, new Bundle(bundle2), j);
                    }
                }
                i3++;
                str4 = str7;
                arrayList = arrayList3;
            }
            if (q().w(false) == null || !"_ae".equals(str2)) {
                return;
            }
            s().w(true, true, this.f9757a.n.c());
        }
    }

    public final void G(String str, String str2, long j, Object obj) {
        n().v(new l6(this, str, str2, obj, j));
    }

    public final void H(String str, String str2, Bundle bundle) {
        I(str, str2, bundle, true, true, this.f9757a.n.a());
    }

    public final void I(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        String strX;
        String str3 = str == null ? "app" : str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (this.f9757a.g.j(r.v0) && w9.q0(str2, "screen_view")) {
            j7 j7VarQ = q();
            if (!j7VarQ.f9757a.g.j(r.v0)) {
                j7VarQ.l().k.a("Manual screen reporting is disabled.");
                return;
            }
            synchronized (j7VarQ.l) {
                if (j7VarQ.k) {
                    String string = bundle2.getString("screen_name");
                    if (string == null || (string.length() > 0 && string.length() <= 100)) {
                        String string2 = bundle2.getString("screen_class");
                        if (string2 == null || (string2.length() > 0 && string2.length() <= 100)) {
                            if (string2 == null) {
                                Activity activity = j7VarQ.g;
                                strX = activity != null ? j7.x(activity.getClass().getCanonicalName()) : "Activity";
                            } else {
                                strX = string2;
                            }
                            if (j7VarQ.h && j7VarQ.f9508c != null) {
                                j7VarQ.h = false;
                                boolean zQ0 = w9.q0(j7VarQ.f9508c.f9534b, strX);
                                boolean zQ1 = w9.q0(j7VarQ.f9508c.f9533a, string);
                                if (zQ0 && zQ1) {
                                    j7VarQ.l().k.a("Ignoring call to log screen view event with duplicate parameters.");
                                }
                            }
                            j7VarQ.l().n.c("Logging screen view with name, class", string == null ? "null" : string, strX == null ? "null" : strX);
                            k7 k7Var = j7VarQ.f9508c == null ? j7VarQ.f9509d : j7VarQ.f9508c;
                            k7 k7Var2 = new k7(string, strX, j7VarQ.f().t0(), true, j);
                            j7VarQ.f9508c = k7Var2;
                            j7VarQ.f9509d = k7Var;
                            j7VarQ.i = k7Var2;
                            j7VarQ.n().v(new m7(j7VarQ, bundle2, k7Var2, k7Var, j7VarQ.f9757a.n.c()));
                            return;
                        }
                        j7VarQ.l().k.b("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                    } else {
                        j7VarQ.l().k.b("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                    }
                } else {
                    j7VarQ.l().k.a("Cannot log screen view event when the app is in the background.");
                }
                return;
            }
        }
        Q(str3, str2, j, bundle2, z2, !z2 || this.f9377d == null || w9.r0(str2), !z, null);
    }

    public final void J(String str, String str2, Object obj) {
        L(str, str2, obj, true, this.f9757a.n.a());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    public final void K(String str, String str2, Object obj, long j) {
        String str3;
        Object obj2;
        b.v.c.f(str);
        b.v.c.f(str2);
        b();
        t();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    Long lValueOf = Long.valueOf("false".equals(str4.toLowerCase(Locale.ENGLISH)) ? 1L : 0L);
                    g().s.b(lValueOf.longValue() == 1 ? "true" : "false");
                    obj2 = lValueOf;
                } else if (obj == null) {
                    g().s.b("unset");
                    obj2 = obj;
                } else {
                    str3 = str2;
                    obj2 = obj;
                }
            } else if (obj == null) {
                g().s.b("unset");
                obj2 = obj;
            } else {
                str3 = str2;
                obj2 = obj;
            }
            str3 = "_npa";
        } else {
            str3 = str2;
            obj2 = obj;
        }
        if (!this.f9757a.d()) {
            l().n.a("User property not set since app measurement is disabled");
            return;
        }
        if (this.f9757a.h()) {
            v9 v9Var = new v9(str3, j, obj2, str);
            s7 s7VarP = p();
            s7VarP.b();
            s7VarP.t();
            o3 o3VarR = s7VarP.r();
            Objects.requireNonNull(o3VarR);
            Parcel parcelObtain = Parcel.obtain();
            boolean zX = false;
            v9Var.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            if (bArrMarshall.length > 131072) {
                o3VarR.l().g.a("User property too long for local database. Sending directly to service");
            } else {
                zX = o3VarR.x(1, bArrMarshall);
            }
            s7VarP.z(new t7(s7VarP, zX, v9Var, s7VarP.I(true)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    /* JADX WARN: Code duplicated, block: B:35:0x0087  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    public final void L(String str, String str2, Object obj, boolean z, long j) {
        int i;
        int iI0;
        Object objN0;
        if (str == null) {
            str = "app";
        }
        String str3 = str;
        int iH0 = 6;
        if (!z) {
            w9 w9VarF = f();
            if (w9VarF.a0("user property", str2)) {
                if (!w9VarF.f0("user property", z5.f9860a, null, str2)) {
                    iH0 = 15;
                } else if (w9VarF.Z("user property", 24, str2)) {
                    i = 0;
                }
            }
            if (i != 0) {
                f();
                this.f9757a.t().R(this.p, i, "_ev", w9.E(str2, 24, true), str2 != null ? str2.length() : 0);
                return;
            }
            if (obj != null) {
                G(str3, str2, j, null);
                return;
            }
            iI0 = f().i0(str2, obj);
            if (iI0 != 0) {
                f();
                this.f9757a.t().R(this.p, iI0, "_ev", w9.E(str2, 24, true), (!(obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0);
            } else {
                objN0 = f().n0(str2, obj);
                if (objN0 != null) {
                    G(str3, str2, j, objN0);
                }
            }
        }
        iH0 = f().h0(str2);
        i = iH0;
        if (i != 0) {
            f();
            this.f9757a.t().R(this.p, i, "_ev", w9.E(str2, 24, true), str2 != null ? str2.length() : 0);
            return;
        }
        if (obj != null) {
            G(str3, str2, j, null);
            return;
        }
        iI0 = f().i0(str2, obj);
        if (iI0 != 0) {
            f();
            this.f9757a.t().R(this.p, iI0, "_ev", w9.E(str2, 24, true), (!(obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0);
        } else {
            objN0 = f().n0(str2, obj);
            if (objN0 != null) {
                G(str3, str2, j, objN0);
            }
        }
    }

    public final void M() {
        if (this.f9757a.f9794a.getApplicationContext() instanceof Application) {
            ((Application) this.f9757a.f9794a.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f9376c);
        }
    }

    public final void N() {
        b();
        t();
        if (this.f9757a.h()) {
            if (this.f9757a.g.j(r.d0)) {
                Boolean boolV = this.f9757a.g.v("google_analytics_deferred_deep_link_enabled");
                if (boolV != null && boolV.booleanValue()) {
                    l().m.a("Deferred Deep Link feature enabled.");
                    n().v(new Runnable(this) { // from class: c.d.b.a.f.b.g6

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final e6 f9428b;

                        {
                            this.f9428b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            Pair pair;
                            u3 u3Var;
                            String str;
                            NetworkInfo activeNetworkInfo;
                            URL url;
                            e6 e6Var = this.f9428b;
                            e6Var.b();
                            if (e6Var.g().x.b()) {
                                e6Var.l().m.a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long jA = e6Var.g().y.a();
                            e6Var.g().y.b(jA + 1);
                            if (jA >= 5) {
                                e6Var.l().i.a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                e6Var.g().x.a(true);
                                return;
                            }
                            w4 w4Var = e6Var.f9757a;
                            w4Var.n().b();
                            w4.q(w4Var.i());
                            p3 p3VarZ = w4Var.z();
                            p3VarZ.t();
                            String str2 = p3VarZ.f9656c;
                            f4 f4VarJ = w4Var.j();
                            f4VarJ.b();
                            long jC = f4VarJ.f9757a.n.c();
                            if (f4VarJ.m == null || jC >= f4VarJ.o) {
                                c cVar = f4VarJ.f9757a.g;
                                Objects.requireNonNull(cVar);
                                f4VarJ.o = cVar.i(str2, r.f9690b) + jC;
                                try {
                                    c.d.b.a.a.u.a.C0078a c0078aB = c.d.b.a.a.u.a.b(f4VarJ.f9757a.f9794a);
                                    String str3 = c0078aB.f3007a;
                                    f4VarJ.m = str3;
                                    f4VarJ.n = c0078aB.f3008b;
                                    if (str3 == null) {
                                        f4VarJ.m = "";
                                    }
                                } catch (Exception e2) {
                                    f4VarJ.l().m.b("Unable to get advertising id", e2);
                                    f4VarJ.m = "";
                                }
                                pair = new Pair(f4VarJ.m, Boolean.valueOf(f4VarJ.n));
                            } else {
                                pair = new Pair(f4VarJ.m, Boolean.valueOf(f4VarJ.n));
                            }
                            if (!w4Var.g.x().booleanValue() || ((Boolean) pair.second).booleanValue() || TextUtils.isEmpty((CharSequence) pair.first)) {
                                u3Var = w4Var.l().m;
                                str = "ADID unavailable to retrieve Deferred Deep Link. Skipping";
                            } else {
                                f7 f7VarI = w4Var.i();
                                f7VarI.j();
                                try {
                                    activeNetworkInfo = ((ConnectivityManager) f7VarI.f9757a.f9794a.getSystemService("connectivity")).getActiveNetworkInfo();
                                } catch (SecurityException unused) {
                                    activeNetworkInfo = null;
                                }
                                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                                    w9 w9VarT = w4Var.t();
                                    w4Var.z();
                                    String str4 = (String) pair.first;
                                    long jA2 = w4Var.j().y.a() - 1;
                                    Objects.requireNonNull(w9VarT);
                                    try {
                                        b.v.c.f(str4);
                                        b.v.c.f(str2);
                                        String strConcat = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 33025L, Integer.valueOf(w9VarT.y0())), str4, str2, Long.valueOf(jA2));
                                        if (str2.equals(w9VarT.f9757a.g.d("debug.deferred.deeplink", ""))) {
                                            strConcat = strConcat.concat("&ddl_test=1");
                                        }
                                        url = new URL(strConcat);
                                    } catch (IllegalArgumentException | MalformedURLException e3) {
                                        w9VarT.l().f.b("Failed to create BOW URL for Deferred Deep Link. exception", e3.getMessage());
                                        url = null;
                                    }
                                    f7 f7VarI2 = w4Var.i();
                                    z4 z4Var = new z4(w4Var);
                                    f7VarI2.b();
                                    f7VarI2.j();
                                    Objects.requireNonNull(url, "null reference");
                                    f7VarI2.n().x(new h7(f7VarI2, str2, url, z4Var));
                                    return;
                                }
                                u3Var = w4Var.l().i;
                                str = "Network is not available for Deferred Deep Link request. Skipping";
                            }
                            u3Var.a(str);
                        }
                    });
                }
            }
            s7 s7VarP = p();
            s7VarP.b();
            s7VarP.t();
            ba baVarI = s7VarP.I(true);
            s7VarP.r().x(3, new byte[0]);
            s7VarP.z(new z7(s7VarP, baVarI));
            this.o = false;
            f4 f4VarG = g();
            f4VarG.b();
            String string = f4VarG.w().getString("previous_os_version", null);
            f4VarG.c().j();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = f4VarG.w().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            c().j();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            H("auto", "_ou", bundle);
        }
    }

    public final String O() {
        w4 w4Var = this.f9757a;
        String str = w4Var.f9795b;
        if (str != null) {
            return str;
        }
        try {
            return wh1.C(w4Var.f9794a, "google_app_id");
        } catch (IllegalStateException e2) {
            this.f9757a.l().f.b("getGoogleAppId failed with exception", e2);
            return null;
        }
    }

    public final void P() {
        b();
        String strA = g().s.a();
        if (strA != null) {
            if ("unset".equals(strA)) {
                K("app", "_npa", null, this.f9757a.n.a());
            } else {
                K("app", "_npa", Long.valueOf("true".equals(strA) ? 1L : 0L), this.f9757a.n.a());
            }
        }
        if (!this.f9757a.d() || !this.o) {
            l().m.a("Updating Scion state (FE)");
            s7 s7VarP = p();
            s7VarP.b();
            s7VarP.t();
            s7VarP.z(new d8(s7VarP, s7VarP.I(true)));
            return;
        }
        l().m.a("Recording app launch after enabling measurement for the first time (FE)");
        N();
        if (c.d.b.a.e.d.t9.a() && this.f9757a.g.j(r.q0)) {
            s().f9851d.a();
        }
        if (((c.d.b.a.e.d.l9) c.d.b.a.e.d.i9.f9009c.zza()).zza() && this.f9757a.g.j(r.t0)) {
            if (!(this.f9757a.w.f9638a.j().k.a() > 0)) {
                o4 o4Var = this.f9757a.w;
                o4Var.a(o4Var.f9638a.f9794a.getPackageName());
            }
        }
        if (this.f9757a.g.j(r.D0)) {
            n().v(new h6(this));
        }
    }

    public final void Q(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i < parcelableArr.length) {
                        if (parcelableArr[i] instanceof Bundle) {
                            parcelableArr[i] = new Bundle((Bundle) parcelableArr[i]);
                        }
                        i++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i < list.size()) {
                        Object obj2 = list.get(i);
                        if (obj2 instanceof Bundle) {
                            list.set(i, new Bundle((Bundle) obj2));
                        }
                        i++;
                    }
                }
            }
        }
        n().v(new m6(this, str, str2, j, bundle2, z, z2, z3, null));
    }

    public final void R(String str, String str2, Bundle bundle) {
        long jA = this.f9757a.n.a();
        b.v.c.f(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jA);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        n().v(new r6(this, bundle2));
    }

    @Override // c.d.b.a.f.b.c5
    public final boolean v() {
        return false;
    }

    public final void w(long j, boolean z) {
        b();
        t();
        l().m.a("Resetting analytics data (FE)");
        y8 y8VarS = s();
        y8VarS.b();
        f9 f9Var = y8VarS.f9852e;
        f9Var.f9414c.c();
        f9Var.f9412a = 0L;
        f9Var.f9413b = 0L;
        boolean zD = this.f9757a.d();
        f4 f4VarG = g();
        f4VarG.j.b(j);
        if (!TextUtils.isEmpty(f4VarG.g().z.a())) {
            f4VarG.z.b(null);
        }
        if (c.d.b.a.e.d.t9.a() && f4VarG.f9757a.g.j(r.q0)) {
            f4VarG.u.b(0L);
        }
        if (!f4VarG.f9757a.g.w()) {
            f4VarG.v(!zD);
        }
        f4VarG.A.b(null);
        f4VarG.B.b(0L);
        f4VarG.C.b(null);
        if (z) {
            s7 s7VarP = p();
            s7VarP.b();
            s7VarP.t();
            ba baVarI = s7VarP.I(false);
            s7VarP.r().y();
            s7VarP.z(new v7(s7VarP, baVarI));
        }
        if (c.d.b.a.e.d.t9.a() && this.f9757a.g.j(r.q0)) {
            s().f9851d.a();
        }
        this.o = !zD;
    }

    public final void x(Bundle bundle, int i, long j) {
        if (c.d.b.a.e.d.v8.a() && this.f9757a.g.j(r.H0)) {
            t();
            String string = bundle.getString("ad_storage");
            if ((string == null || d.i(string) != null) && ((string = bundle.getString("analytics_storage")) == null || d.i(string) != null)) {
                string = null;
            }
            if (string != null) {
                l().k.b("Ignoring invalid consent setting", string);
                l().k.a("Valid consent values are 'granted', 'denied'");
            }
            A(d.g(bundle), i, j);
        }
    }

    public final void y(Bundle bundle, long j) {
        Objects.requireNonNull(bundle, "null reference");
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            l().i.a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        wh1.x(bundle2, "app_id", String.class, null);
        wh1.x(bundle2, "origin", String.class, null);
        wh1.x(bundle2, "name", String.class, null);
        wh1.x(bundle2, "value", Object.class, null);
        wh1.x(bundle2, "trigger_event_name", String.class, null);
        wh1.x(bundle2, "trigger_timeout", Long.class, 0L);
        wh1.x(bundle2, "timed_out_event_name", String.class, null);
        wh1.x(bundle2, "timed_out_event_params", Bundle.class, null);
        wh1.x(bundle2, "triggered_event_name", String.class, null);
        wh1.x(bundle2, "triggered_event_params", Bundle.class, null);
        wh1.x(bundle2, "time_to_live", Long.class, 0L);
        wh1.x(bundle2, "expired_event_name", String.class, null);
        wh1.x(bundle2, "expired_event_params", Bundle.class, null);
        b.v.c.f(bundle2.getString("name"));
        b.v.c.f(bundle2.getString("origin"));
        Objects.requireNonNull(bundle2.get("value"), "null reference");
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (f().h0(string) != 0) {
            l().f.b("Invalid conditional user property name", e().y(string));
            return;
        }
        if (f().i0(string, obj) != 0) {
            l().f.c("Invalid conditional user property value", e().y(string), obj);
            return;
        }
        Object objN0 = f().n0(string, obj);
        if (objN0 == null) {
            l().f.c("Unable to normalize conditional user property value", e().y(string), obj);
            return;
        }
        wh1.N(bundle2, objN0);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j2 > 15552000000L || j2 < 1)) {
            l().f.c("Invalid conditional user property timeout", e().y(string), Long.valueOf(j2));
            return;
        }
        long j3 = bundle2.getLong("time_to_live");
        if (j3 > 15552000000L || j3 < 1) {
            l().f.c("Invalid conditional user property time to live", e().y(string), Long.valueOf(j3));
        } else {
            n().v(new p6(this, bundle2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    public final void z(d dVar) {
        Boolean boolValueOf;
        b();
        boolean z = (dVar.k() && dVar.j()) || p().E();
        if (z != this.f9757a.f()) {
            w4 w4Var = this.f9757a;
            w4Var.n().b();
            w4Var.D = z;
            f4 f4VarG = g();
            Objects.requireNonNull(f4VarG);
            if (c.d.b.a.e.d.v8.a() && f4VarG.f9757a.g.j(r.H0)) {
                f4VarG.b();
                if (f4VarG.w().contains("measurement_enabled_from_api")) {
                    boolValueOf = Boolean.valueOf(f4VarG.w().getBoolean("measurement_enabled_from_api", true));
                } else {
                    boolValueOf = null;
                }
            } else {
                boolValueOf = null;
            }
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                D(Boolean.valueOf(z), false);
            }
        }
    }
}
