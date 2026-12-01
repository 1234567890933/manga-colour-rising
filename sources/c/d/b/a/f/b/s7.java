package c.d.b.a.f.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import c.d.b.a.e.d.qb;
import c.d.b.a.e.d.tb;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class s7 extends c5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m8 f9720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k3 f9721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Boolean f9722e;
    public final i f;
    public final g9 g;
    public final List<Runnable> h;
    public final i i;

    public s7(w4 w4Var) {
        super(w4Var);
        this.h = new ArrayList();
        this.g = new g9(w4Var.n);
        this.f9720c = new m8(this);
        this.f = new r7(this, w4Var);
        this.i = new b8(this, w4Var);
    }

    public static void x(s7 s7Var, ComponentName componentName) {
        s7Var.b();
        if (s7Var.f9721d != null) {
            s7Var.f9721d = null;
            s7Var.l().n.b("Disconnected from device MeasurementService", componentName);
            s7Var.b();
            s7Var.C();
        }
    }

    public final void A(AtomicReference<String> atomicReference) {
        b();
        t();
        z(new x7(this, atomicReference, I(false)));
    }

    public final boolean B() {
        b();
        t();
        return this.f9721d != null;
    }

    public final void C() {
        b();
        t();
        if (B()) {
            return;
        }
        if (G()) {
            m8 m8Var = this.f9720c;
            m8Var.f9601c.b();
            Context context = m8Var.f9601c.f9757a.f9794a;
            synchronized (m8Var) {
                if (m8Var.f9599a) {
                    m8Var.f9601c.l().n.a("Connection attempt already in progress");
                } else if (m8Var.f9600b == null || !(m8Var.f9600b.j() || m8Var.f9600b.i())) {
                    m8Var.f9600b = new t3(context, Looper.getMainLooper(), m8Var, m8Var);
                    m8Var.f9601c.l().n.a("Connecting to remote service");
                    m8Var.f9599a = true;
                    m8Var.f9600b.a();
                } else {
                    m8Var.f9601c.l().n.a("Already awaiting connection attempt");
                }
            }
            return;
        }
        if (this.f9757a.g.B()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = this.f9757a.f9794a.getPackageManager().queryIntentServices(new Intent().setClassName(this.f9757a.f9794a, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (!(listQueryIntentServices != null && listQueryIntentServices.size() > 0)) {
            l().f.a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(this.f9757a.f9794a, "com.google.android.gms.measurement.AppMeasurementService"));
        m8 m8Var2 = this.f9720c;
        m8Var2.f9601c.b();
        Context context2 = m8Var2.f9601c.f9757a.f9794a;
        c.d.b.a.b.j.a aVarB = c.d.b.a.b.j.a.b();
        synchronized (m8Var2) {
            if (m8Var2.f9599a) {
                m8Var2.f9601c.l().n.a("Connection attempt already in progress");
            } else {
                m8Var2.f9601c.l().n.a("Using local app measurement service");
                m8Var2.f9599a = true;
                aVarB.a(context2, intent, m8Var2.f9601c.f9720c, 129);
            }
        }
    }

    public final void D() {
        b();
        t();
        m8 m8Var = this.f9720c;
        if (m8Var.f9600b != null && (m8Var.f9600b.i() || m8Var.f9600b.j())) {
            m8Var.f9600b.c();
        }
        m8Var.f9600b = null;
        try {
            c.d.b.a.b.j.a.b().c(this.f9757a.f9794a, this.f9720c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f9721d = null;
    }

    public final boolean E() {
        b();
        t();
        if (this.f9757a.g.j(r.J0)) {
            return !G() || f().y0() >= r.K0.a(null).intValue();
        }
        return false;
    }

    public final void F() {
        b();
        g9 g9Var = this.g;
        g9Var.f9436b = g9Var.f9435a.c();
        this.f.b(r.J.a(null).longValue());
    }

    public final boolean G() {
        boolean z;
        u3 u3Var;
        String str;
        u3 u3Var2;
        String str2;
        b();
        t();
        if (this.f9722e == null) {
            b();
            t();
            f4 f4VarG = g();
            f4VarG.b();
            boolean z2 = false;
            Boolean boolValueOf = !f4VarG.w().contains("use_service") ? null : Boolean.valueOf(f4VarG.w().getBoolean("use_service", false));
            boolean z3 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                p3 p3VarJ = j();
                p3VarJ.t();
                if (p3VarJ.j == 1) {
                    z = true;
                } else {
                    l().n.a("Checking service availability");
                    w9 w9VarF = f();
                    Objects.requireNonNull(w9VarF);
                    int iB = c.d.b.a.b.d.f3267b.b(w9VarF.f9757a.f9794a, 12451000);
                    if (iB != 0) {
                        if (iB == 1) {
                            l().n.a("Service missing");
                        } else if (iB != 2) {
                            if (iB != 3) {
                                if (iB == 9) {
                                    u3Var2 = l().i;
                                    str2 = "Service invalid";
                                } else if (iB != 18) {
                                    l().i.b("Unexpected service status", Integer.valueOf(iB));
                                } else {
                                    u3Var = l().i;
                                    str = "Service updating";
                                }
                                z = false;
                                z3 = false;
                            } else {
                                u3Var2 = l().i;
                                str2 = "Service disabled";
                            }
                            u3Var2.a(str2);
                            z = false;
                            z3 = false;
                        } else {
                            l().m.a("Service container out of date");
                            if (f().y0() >= 17443) {
                                z3 = boolValueOf == null;
                                z = false;
                            }
                        }
                        z = true;
                        z3 = false;
                    } else {
                        u3Var = l().n;
                        str = "Service available";
                    }
                    u3Var.a(str);
                    z = true;
                }
                if (z3 || !this.f9757a.g.B()) {
                    z2 = z;
                } else {
                    l().f.a("No way to upload. Consider using the full version of Analytics");
                }
                if (z2) {
                    f4 f4VarG2 = g();
                    f4VarG2.b();
                    SharedPreferences.Editor editorEdit = f4VarG2.w().edit();
                    editorEdit.putBoolean("use_service", z3);
                    editorEdit.apply();
                }
            }
            this.f9722e = Boolean.valueOf(z3);
        }
        return this.f9722e.booleanValue();
    }

    public final void H() {
        b();
        l().n.b("Processing queued up service tasks", Integer.valueOf(this.h.size()));
        Iterator<Runnable> it = this.h.iterator();
        while (it.hasNext()) {
            try {
                it.next().run();
            } catch (Exception e2) {
                l().f.b("Task exception while flushing queue", e2);
            }
        }
        this.h.clear();
        this.i.c();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x0233  */
    public final ba I(boolean z) {
        boolean z2;
        u3 u3Var;
        String str;
        String str2;
        List<String> list;
        long j;
        String str3;
        String strD;
        long j2;
        p3 p3VarJ = j();
        String strE = z ? l().E() : null;
        p3VarJ.b();
        p3VarJ.t();
        String str4 = p3VarJ.f9656c;
        p3VarJ.t();
        String str5 = p3VarJ.k;
        p3VarJ.t();
        String str6 = p3VarJ.f9657d;
        p3VarJ.t();
        long j3 = p3VarJ.f9658e;
        p3VarJ.t();
        String str7 = p3VarJ.f;
        p3VarJ.t();
        p3VarJ.b();
        if (p3VarJ.g == 0) {
            w9 w9VarT = p3VarJ.f9757a.t();
            Context context = p3VarJ.f9757a.f9794a;
            String packageName = context.getPackageName();
            w9VarT.b();
            b.v.c.f(packageName);
            PackageManager packageManager = context.getPackageManager();
            MessageDigest messageDigestX0 = w9.x0();
            long jW = -1;
            if (messageDigestX0 == null) {
                w9VarT.l().f.a("Could not get MD5 instance");
            } else {
                if (packageManager != null) {
                    try {
                        if (!w9VarT.o0(context, packageName)) {
                            Signature[] signatureArr = c.d.b.a.b.l.b.a(context).b(w9VarT.f9757a.f9794a.getPackageName(), 64).signatures;
                            if (signatureArr == null || signatureArr.length <= 0) {
                                w9VarT.l().i.a("Could not get signatures");
                            } else {
                                jW = w9.w(messageDigestX0.digest(signatureArr[0].toByteArray()));
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e2) {
                        w9VarT.l().f.b("Package name not found", e2);
                    }
                    p3VarJ.g = j2;
                }
                j2 = 0;
                p3VarJ.g = j2;
            }
            j2 = jW;
            p3VarJ.g = j2;
        }
        long j4 = p3VarJ.g;
        boolean zD = p3VarJ.f9757a.d();
        boolean z3 = !p3VarJ.g().v;
        p3VarJ.b();
        if (p3VarJ.f9757a.d()) {
            if (((tb) qb.f9134c.zza()).zza() && p3VarJ.f9757a.g.j(r.l0)) {
                u3Var = p3VarJ.l().n;
                str = "Disabled IID for tests.";
                z2 = zD;
            } else {
                try {
                    Class<?> clsLoadClass = p3VarJ.f9757a.f9794a.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                    if (clsLoadClass == null) {
                        z2 = zD;
                        str2 = null;
                    } else {
                        try {
                            Method declaredMethod = clsLoadClass.getDeclaredMethod("getInstance", Context.class);
                            Object[] objArr = new Object[1];
                            z2 = zD;
                            try {
                                objArr[0] = p3VarJ.f9757a.f9794a;
                                Object objInvoke = declaredMethod.invoke(null, objArr);
                                if (objInvoke == null) {
                                    str2 = null;
                                } else {
                                    try {
                                        str2 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(objInvoke, new Object[0]);
                                    } catch (Exception unused) {
                                        u3Var = p3VarJ.l().k;
                                        str = "Failed to retrieve Firebase Instance Id";
                                        u3Var.a(str);
                                        str2 = null;
                                    }
                                }
                            } catch (Exception unused2) {
                                u3Var = p3VarJ.l().j;
                                str = "Failed to obtain Firebase Analytics instance";
                            }
                        } catch (Exception unused3) {
                            z2 = zD;
                        }
                    }
                } catch (ClassNotFoundException unused4) {
                }
            }
            u3Var.a(str);
            str2 = null;
        } else {
            z2 = zD;
            str2 = null;
        }
        w4 w4Var = p3VarJ.f9757a;
        Long lValueOf = Long.valueOf(w4Var.j().j.a());
        long jMin = lValueOf.longValue() == 0 ? w4Var.G : Math.min(w4Var.G, lValueOf.longValue());
        p3VarJ.t();
        int i = p3VarJ.j;
        boolean zBooleanValue = p3VarJ.f9757a.g.x().booleanValue();
        Boolean boolV = p3VarJ.f9757a.g.v("google_analytics_ssaid_collection_enabled");
        boolean zBooleanValue2 = Boolean.valueOf(boolV == null || boolV.booleanValue()).booleanValue();
        f4 f4VarG = p3VarJ.g();
        f4VarG.b();
        boolean z4 = f4VarG.w().getBoolean("deferred_analytics_collection", false);
        p3VarJ.t();
        String str8 = p3VarJ.l;
        Boolean boolV2 = p3VarJ.f9757a.g.v("google_analytics_default_allow_ad_personalization_signals");
        Boolean boolValueOf = boolV2 == null ? null : Boolean.valueOf(!boolV2.booleanValue());
        long j5 = p3VarJ.h;
        List<String> list2 = p3VarJ.i;
        if (c.d.b.a.e.d.fa.a()) {
            list = list2;
            j = j5;
            if (p3VarJ.f9757a.g.j(r.j0)) {
                p3VarJ.t();
                str3 = p3VarJ.m;
            }
            if (c.d.b.a.e.d.v8.a() || !p3VarJ.f9757a.g.j(r.H0)) {
                strD = "";
            } else {
                strD = p3VarJ.g().y().d();
            }
            return new ba(str4, str5, str6, j3, str7, 33025L, j4, strE, z2, z3, str2, 0L, jMin, i, zBooleanValue, zBooleanValue2, z4, str8, boolValueOf, j, list, str3, strD);
        }
        list = list2;
        j = j5;
        str3 = null;
        if (c.d.b.a.e.d.v8.a()) {
            strD = "";
        } else {
            strD = "";
        }
        return new ba(str4, str5, str6, j3, str7, 33025L, j4, strE, z2, z3, str2, 0L, jMin, i, zBooleanValue, zBooleanValue2, z4, str8, boolValueOf, j, list, str3, strD);
    }

    @Override // c.d.b.a.f.b.c5
    public final boolean v() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:137:0x020d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0212 A[PHI: r10 r14 r17
      0x0212: PHI (r10v13 android.database.sqlite.SQLiteDatabase) = 
      (r10v11 android.database.sqlite.SQLiteDatabase)
      (r10v12 android.database.sqlite.SQLiteDatabase)
      (r10v14 android.database.sqlite.SQLiteDatabase)
     binds: [B:121:0x01e5, B:138:0x0210, B:130:0x01f7] A[DONT_GENERATE, DONT_INLINE]
      0x0212: PHI (r14v3 int) = (r14v1 int), (r14v1 int), (r14v4 int) binds: [B:121:0x01e5, B:138:0x0210, B:130:0x01f7] A[DONT_GENERATE, DONT_INLINE]
      0x0212: PHI (r17v13 int) = (r17v10 int), (r17v11 int), (r17v14 int) binds: [B:121:0x01e5, B:138:0x0210, B:130:0x01f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:142:0x0220  */
    /* JADX WARN: Code duplicated, block: B:144:0x0225  */
    /* JADX WARN: Code duplicated, block: B:214:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x013b A[Catch: all -> 0x01a2, SQLiteException -> 0x01a7, SQLiteDatabaseLockedException -> 0x01ab, SQLiteFullException -> 0x01ae, PHI: r0
      0x013b: PHI (r0v73 c.d.b.a.b.i.k.c) = (r0v59 c.d.b.a.b.i.k.c), (r0v68 c.d.b.a.b.i.k.c), (r0v80 c.d.b.a.b.i.k.c) binds: [B:65:0x0139, B:52:0x0109, B:33:0x00c2] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x01a2, blocks: (B:26:0x0096, B:28:0x009c, B:30:0x00ac, B:32:0x00bf, B:66:0x013b, B:39:0x00d8, B:40:0x00db, B:38:0x00d3, B:43:0x00df, B:45:0x00f2, B:53:0x010a, B:54:0x010d, B:50:0x0103, B:57:0x0111, B:59:0x0124, B:67:0x013f, B:68:0x0142, B:64:0x0135, B:71:0x0146, B:73:0x0157, B:72:0x014f, B:77:0x0163, B:79:0x016b, B:81:0x0177, B:82:0x0182, B:115:0x01cb, B:117:0x01d1, B:118:0x01d4, B:135:0x01ff, B:126:0x01ed), top: B:181:0x0096 }] */
    public final void w(k3 k3Var, c.d.b.a.b.i.k.a aVar, ba baVar) throws Throwable {
        ArrayList arrayList;
        int size;
        u3 u3Var;
        String str;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabaseA;
        Cursor cursor;
        Cursor cursorQuery;
        String str2;
        String[] strArr;
        u3 u3Var2;
        String str3;
        c.d.b.a.b.i.k.c cVar;
        b();
        t();
        int i = 100;
        int i2 = 0;
        int i3 = 100;
        int i4 = 0;
        while (i4 < 1001 && i3 == i) {
            ArrayList arrayList2 = new ArrayList();
            o3 o3VarR = r();
            o3VarR.b();
            if (o3VarR.f9637d) {
                i2 = i2;
                arrayList = null;
            } else {
                ArrayList arrayList3 = new ArrayList();
                if (o3VarR.f9757a.f9794a.getDatabasePath("google_app_measurement_local.db").exists()) {
                    int i5 = 5;
                    int i6 = i2;
                    int i7 = 5;
                    while (true) {
                        if (i6 < i5) {
                            try {
                                sQLiteDatabaseA = o3VarR.A();
                                if (sQLiteDatabaseA == null) {
                                    try {
                                        o3VarR.f9637d = true;
                                        if (sQLiteDatabaseA != null) {
                                            sQLiteDatabaseA.close();
                                        }
                                        i2 = i2;
                                    } catch (SQLiteDatabaseLockedException unused) {
                                        cursorQuery = null;
                                        SystemClock.sleep(i7);
                                        i7 += 20;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseA != null) {
                                            sQLiteDatabaseA.close();
                                        }
                                        i6++;
                                        i2 = i2;
                                        i = 100;
                                        i5 = 5;
                                    } catch (SQLiteFullException e2) {
                                        e = e2;
                                        cursorQuery = null;
                                        o3VarR.l().f.b("Error reading entries from local database", e);
                                        o3VarR.f9637d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseA != null) {
                                            sQLiteDatabaseA.close();
                                        }
                                        i6++;
                                        i2 = i2;
                                        i = 100;
                                        i5 = 5;
                                    } catch (SQLiteException e3) {
                                        e = e3;
                                        cursorQuery = null;
                                        if (sQLiteDatabaseA != null) {
                                            sQLiteDatabaseA.endTransaction();
                                        }
                                        o3VarR.l().f.b("Error reading entries from local database", e);
                                        o3VarR.f9637d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseA != null) {
                                            sQLiteDatabaseA.close();
                                        }
                                        i6++;
                                        i2 = i2;
                                        i = 100;
                                        i5 = 5;
                                    } catch (Throwable th) {
                                        th = th;
                                        sQLiteDatabase = sQLiteDatabaseA;
                                        cursor = null;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        throw th;
                                    }
                                } else {
                                    sQLiteDatabaseA.beginTransaction();
                                    long jW = o3.w(sQLiteDatabaseA);
                                    long j = -1;
                                    if (jW != -1) {
                                        String[] strArr2 = new String[1];
                                        strArr2[i2] = String.valueOf(jW);
                                        str2 = "rowid<?";
                                        strArr = strArr2;
                                    } else {
                                        str2 = null;
                                        strArr = null;
                                    }
                                    cursorQuery = sQLiteDatabaseA.query("messages", new String[]{"rowid", "type", "entry"}, str2, strArr, null, null, "rowid asc", Integer.toString(i));
                                    while (cursorQuery.moveToNext()) {
                                        try {
                                            try {
                                                j = cursorQuery.getLong(i2);
                                                int i8 = cursorQuery.getInt(1);
                                                byte[] blob = cursorQuery.getBlob(2);
                                                if (i8 == 0) {
                                                    Parcel parcelObtain = Parcel.obtain();
                                                    try {
                                                        try {
                                                            parcelObtain.unmarshall(blob, i2, blob.length);
                                                            parcelObtain.setDataPosition(i2);
                                                            cVar = (p) p.CREATOR.createFromParcel(parcelObtain);
                                                            parcelObtain.recycle();
                                                            if (cVar != null) {
                                                                arrayList3.add(cVar);
                                                            }
                                                        } catch (c.d.b.a.b.i.k.b unused2) {
                                                            o3VarR.l().f.a("Failed to load event from local database");
                                                            parcelObtain.recycle();
                                                        }
                                                    } catch (Throwable th2) {
                                                        parcelObtain.recycle();
                                                        throw th2;
                                                    }
                                                } else if (i8 == 1) {
                                                    Parcel parcelObtain2 = Parcel.obtain();
                                                    try {
                                                        try {
                                                            parcelObtain2.unmarshall(blob, i2, blob.length);
                                                            parcelObtain2.setDataPosition(i2);
                                                            cVar = (v9) v9.CREATOR.createFromParcel(parcelObtain2);
                                                            parcelObtain2.recycle();
                                                        } catch (Throwable th3) {
                                                            parcelObtain2.recycle();
                                                            throw th3;
                                                        }
                                                    } catch (c.d.b.a.b.i.k.b unused3) {
                                                        o3VarR.l().f.a("Failed to load user property from local database");
                                                        parcelObtain2.recycle();
                                                        cVar = null;
                                                    }
                                                    if (cVar != null) {
                                                        arrayList3.add(cVar);
                                                    }
                                                } else if (i8 == 2) {
                                                    Parcel parcelObtain3 = Parcel.obtain();
                                                    try {
                                                        try {
                                                            parcelObtain3.unmarshall(blob, i2, blob.length);
                                                            parcelObtain3.setDataPosition(i2);
                                                            cVar = (na) na.CREATOR.createFromParcel(parcelObtain3);
                                                            parcelObtain3.recycle();
                                                        } catch (Throwable th4) {
                                                            parcelObtain3.recycle();
                                                            throw th4;
                                                        }
                                                    } catch (c.d.b.a.b.i.k.b unused4) {
                                                        o3VarR.l().f.a("Failed to load conditional user property from local database");
                                                        parcelObtain3.recycle();
                                                        cVar = null;
                                                    }
                                                    if (cVar != null) {
                                                        arrayList3.add(cVar);
                                                    }
                                                } else {
                                                    if (i8 == 3) {
                                                        u3Var2 = o3VarR.l().i;
                                                        str3 = "Skipping app launch break";
                                                    } else {
                                                        u3Var2 = o3VarR.l().f;
                                                        str3 = "Unknown record type in local database";
                                                    }
                                                    u3Var2.a(str3);
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                sQLiteDatabase = sQLiteDatabaseA;
                                                cursor = cursorQuery;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                if (sQLiteDatabase != null) {
                                                    sQLiteDatabase.close();
                                                }
                                                throw th;
                                            }
                                        } catch (SQLiteDatabaseLockedException unused5) {
                                            i2 = i2;
                                        } catch (SQLiteFullException e4) {
                                            e = e4;
                                            i2 = i2;
                                        } catch (SQLiteException e5) {
                                            e = e5;
                                            i2 = i2;
                                        }
                                    }
                                    try {
                                        String[] strArr3 = new String[1];
                                        i2 = 0;
                                        try {
                                            strArr3[0] = Long.toString(j);
                                            if (sQLiteDatabaseA.delete("messages", "rowid <= ?", strArr3) < arrayList3.size()) {
                                                o3VarR.l().f.a("Fewer entries removed from local database than expected");
                                            }
                                            sQLiteDatabaseA.setTransactionSuccessful();
                                            sQLiteDatabaseA.endTransaction();
                                            cursorQuery.close();
                                            sQLiteDatabaseA.close();
                                        } catch (SQLiteDatabaseLockedException unused6) {
                                            SystemClock.sleep(i7);
                                            i7 += 20;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseA != null) {
                                                sQLiteDatabaseA.close();
                                            }
                                            i6++;
                                            i2 = i2;
                                            i = 100;
                                            i5 = 5;
                                        } catch (SQLiteFullException e6) {
                                            e = e6;
                                            o3VarR.l().f.b("Error reading entries from local database", e);
                                            o3VarR.f9637d = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseA != null) {
                                                sQLiteDatabaseA.close();
                                            }
                                            i6++;
                                            i2 = i2;
                                            i = 100;
                                            i5 = 5;
                                        } catch (SQLiteException e7) {
                                            e = e7;
                                            if (sQLiteDatabaseA != null && sQLiteDatabaseA.inTransaction()) {
                                                sQLiteDatabaseA.endTransaction();
                                            }
                                            o3VarR.l().f.b("Error reading entries from local database", e);
                                            o3VarR.f9637d = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseA != null) {
                                                sQLiteDatabaseA.close();
                                            }
                                            i6++;
                                            i2 = i2;
                                            i = 100;
                                            i5 = 5;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused7) {
                                        i2 = 0;
                                    } catch (SQLiteFullException e8) {
                                        e = e8;
                                        i2 = 0;
                                    } catch (SQLiteException e9) {
                                        e = e9;
                                        i2 = 0;
                                    }
                                }
                            } catch (SQLiteDatabaseLockedException unused8) {
                                sQLiteDatabaseA = null;
                            } catch (SQLiteFullException e10) {
                                e = e10;
                                sQLiteDatabaseA = null;
                            } catch (SQLiteException e11) {
                                e = e11;
                                sQLiteDatabaseA = null;
                            } catch (Throwable th6) {
                                th = th6;
                                sQLiteDatabase = null;
                            }
                        } else {
                            i2 = i2;
                            o3VarR.l().i.a("Failed to read events from database in reasonable time");
                        }
                        arrayList = null;
                        i6++;
                        i2 = i2;
                        i = 100;
                        i5 = 5;
                    }
                } else {
                    i2 = i2;
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                size = arrayList.size();
            } else {
                size = i2;
            }
            if (aVar != null && size < 100) {
                arrayList2.add(aVar);
            }
            int size2 = arrayList2.size();
            int i9 = i2;
            while (i9 < size2) {
                int i10 = i9 + 1;
                c.d.b.a.b.i.k.a aVar2 = (c.d.b.a.b.i.k.a) arrayList2.get(i9);
                if (aVar2 instanceof p) {
                    try {
                        k3Var.j2((p) aVar2, baVar);
                    } catch (RemoteException e12) {
                        e = e12;
                        u3Var = l().f;
                        str = "Failed to send event to the service";
                        u3Var.b(str, e);
                    }
                } else if (aVar2 instanceof v9) {
                    try {
                        k3Var.Z2((v9) aVar2, baVar);
                    } catch (RemoteException e13) {
                        e = e13;
                        u3Var = l().f;
                        str = "Failed to send user property to the service";
                        u3Var.b(str, e);
                    }
                } else if (aVar2 instanceof na) {
                    try {
                        k3Var.h3((na) aVar2, baVar);
                    } catch (RemoteException e14) {
                        e = e14;
                        u3Var = l().f;
                        str = "Failed to send conditional user property to the service";
                        u3Var.b(str, e);
                    }
                } else {
                    l().f.a("Discarding data. Unrecognized parcel type.");
                }
                i9 = i10;
            }
            i4++;
            i3 = size;
            i = 100;
            i2 = i2;
        }
    }

    public final void y(na naVar) {
        boolean zX;
        b();
        t();
        o3 o3VarR = r();
        o3VarR.f();
        byte[] bArrG0 = w9.g0(naVar);
        if (bArrG0.length > 131072) {
            o3VarR.l().g.a("Conditional user property too long for local database. Sending directly to service");
            zX = false;
        } else {
            zX = o3VarR.x(2, bArrG0);
        }
        z(new i8(this, zX, new na(naVar), I(true), naVar));
    }

    public final void z(Runnable runnable) {
        b();
        if (B()) {
            runnable.run();
        } else {
            if (this.h.size() >= 1000) {
                l().f.a("Discarding data. Max runnable queue size reached");
                return;
            }
            this.h.add(runnable);
            this.i.b(60000L);
            C();
        }
    }
}
