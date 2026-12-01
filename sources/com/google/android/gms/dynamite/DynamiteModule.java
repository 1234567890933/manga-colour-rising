package com.google.android.gms.dynamite;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import c.d.b.a.d.c;
import c.d.b.a.d.d;
import c.d.b.a.d.e;
import c.d.b.a.d.f;
import c.d.b.a.d.g;
import c.d.b.a.d.h;
import c.d.b.a.d.i;
import c.d.b.a.d.j;
import c.d.b.a.d.k;
import c.d.b.a.d.l;
import c.d.b.a.d.m;
import com.google.android.gms.common.util.DynamiteApi;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class DynamiteModule {

    @GuardedBy("DynamiteModule.class")
    public static Boolean f = null;

    @GuardedBy("DynamiteModule.class")
    public static String g = null;

    @GuardedBy("DynamiteModule.class")
    public static int h = -1;

    @GuardedBy("DynamiteModule.class")
    public static l l;

    @GuardedBy("DynamiteModule.class")
    public static m m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10656a;
    public static final ThreadLocal<h> i = new ThreadLocal<>();
    public static final ThreadLocal<Long> j = new c.d.b.a.d.b();
    public static final j k = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @RecentlyNonNull
    public static final b f10652b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @RecentlyNonNull
    public static final b f10653c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @RecentlyNonNull
    public static final b f10654d = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @RecentlyNonNull
    public static final b f10655e = new g();

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {

        @RecentlyNullable
        @GuardedBy("DynamiteLoaderClassLoader.class")
        public static ClassLoader sClassLoader;
    }

    public static class a extends Exception {
        public /* synthetic */ a(String str) {
            super(str);
        }

        public /* synthetic */ a(String str, Throwable th) {
            super(str, th);
        }
    }

    public interface b {
        k a(Context context, String str, j jVar);
    }

    public DynamiteModule(Context context) {
        Objects.requireNonNull(context, "null reference");
        this.f10656a = context;
    }

    public static int a(@RecentlyNonNull Context context, @RecentlyNonNull String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".");
            sb.append("ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (b.v.c.w(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 51 + String.valueOf(str).length());
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e2) {
            String strValueOf2 = String.valueOf(e2.getMessage());
            Log.e("DynamiteModule", strValueOf2.length() != 0 ? "Failed to load module descriptor class: ".concat(strValueOf2) : new String("Failed to load module descriptor class: "));
            return 0;
        }
    }

    public static int b(@RecentlyNonNull Context context, @RecentlyNonNull String str) {
        return e(context, str, false);
    }

    @RecentlyNonNull
    public static DynamiteModule d(@RecentlyNonNull Context context, @RecentlyNonNull b bVar, @RecentlyNonNull String str) {
        Boolean bool;
        c.d.b.a.c.a aVarJ1;
        DynamiteModule dynamiteModule;
        m mVar;
        Boolean boolValueOf;
        c.d.b.a.c.a aVarJ2;
        ThreadLocal<h> threadLocal = i;
        h hVar = threadLocal.get();
        h hVar2 = new h(null);
        threadLocal.set(hVar2);
        ThreadLocal<Long> threadLocal2 = j;
        long jLongValue = threadLocal2.get().longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.elapsedRealtime()));
            k kVarA = bVar.a(context, str, k);
            int i2 = kVarA.f3381a;
            int i3 = kVarA.f3382b;
            StringBuilder sb = new StringBuilder(str.length() + 68 + str.length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i2);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i3);
            Log.i("DynamiteModule", sb.toString());
            int i4 = kVarA.f3383c;
            if (i4 == 0 || ((i4 == -1 && kVarA.f3381a == 0) || (i4 == 1 && kVarA.f3382b == 0))) {
                int i5 = kVarA.f3381a;
                int i6 = kVarA.f3382b;
                StringBuilder sb2 = new StringBuilder(91);
                sb2.append("No acceptable module found. Local version is ");
                sb2.append(i5);
                sb2.append(" and remote version is ");
                sb2.append(i6);
                sb2.append(".");
                throw new a(sb2.toString());
            }
            if (i4 == -1) {
                DynamiteModule dynamiteModuleH = h(context, str);
                if (jLongValue == 0) {
                    threadLocal2.remove();
                } else {
                    threadLocal2.set(Long.valueOf(jLongValue));
                }
                Cursor cursor = hVar2.f3379a;
                if (cursor != null) {
                    cursor.close();
                }
                threadLocal.set(hVar);
                return dynamiteModuleH;
            }
            if (i4 != 1) {
                throw new a("VersionPolicy returned invalid code:0");
            }
            try {
                int i7 = kVarA.f3382b;
                try {
                    synchronized (DynamiteModule.class) {
                        bool = f;
                    }
                    if (bool == null) {
                        throw new a("Failed to determine which loading route to use.");
                    }
                    if (bool.booleanValue()) {
                        StringBuilder sb3 = new StringBuilder(str.length() + 51);
                        sb3.append("Selected remote version of ");
                        sb3.append(str);
                        sb3.append(", version >= ");
                        sb3.append(i7);
                        Log.i("DynamiteModule", sb3.toString());
                        synchronized (DynamiteModule.class) {
                            mVar = m;
                        }
                        if (mVar == null) {
                            throw new a("DynamiteLoaderV2 was not cached.");
                        }
                        h hVar3 = threadLocal.get();
                        if (hVar3 == null || hVar3.f3379a == null) {
                            throw new a("No result cursor");
                        }
                        Context applicationContext = context.getApplicationContext();
                        Cursor cursor2 = hVar3.f3379a;
                        new c.d.b.a.c.b(null);
                        synchronized (DynamiteModule.class) {
                            boolValueOf = Boolean.valueOf(h >= 2);
                        }
                        if (boolValueOf.booleanValue()) {
                            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                            aVarJ2 = mVar.P1(new c.d.b.a.c.b(applicationContext), str, i7, new c.d.b.a.c.b(cursor2));
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                            aVarJ2 = mVar.J1(new c.d.b.a.c.b(applicationContext), str, i7, new c.d.b.a.c.b(cursor2));
                        }
                        Context context2 = (Context) c.d.b.a.c.b.J1(aVarJ2);
                        if (context2 == null) {
                            throw new a("Failed to get module context");
                        }
                        dynamiteModule = new DynamiteModule(context2);
                    } else {
                        StringBuilder sb4 = new StringBuilder(str.length() + 51);
                        sb4.append("Selected remote version of ");
                        sb4.append(str);
                        sb4.append(", version >= ");
                        sb4.append(i7);
                        Log.i("DynamiteModule", sb4.toString());
                        l lVarJ = j(context);
                        if (lVarJ == null) {
                            throw new a("Failed to create IDynamiteLoader.");
                        }
                        Parcel parcelX = lVarJ.X(6, lVarJ.h0());
                        int i8 = parcelX.readInt();
                        parcelX.recycle();
                        if (i8 >= 3) {
                            h hVar4 = threadLocal.get();
                            if (hVar4 == null) {
                                throw new a("No cached result cursor holder");
                            }
                            aVarJ1 = lVarJ.p2(new c.d.b.a.c.b(context), str, i7, new c.d.b.a.c.b(hVar4.f3379a));
                        } else if (i8 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            aVarJ1 = lVarJ.P1(new c.d.b.a.c.b(context), str, i7);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            aVarJ1 = lVarJ.J1(new c.d.b.a.c.b(context), str, i7);
                        }
                        if (c.d.b.a.c.b.J1(aVarJ1) == null) {
                            throw new a("Failed to load remote module.");
                        }
                        dynamiteModule = new DynamiteModule((Context) c.d.b.a.c.b.J1(aVarJ1));
                    }
                    if (jLongValue == 0) {
                        threadLocal2.remove();
                    } else {
                        threadLocal2.set(Long.valueOf(jLongValue));
                    }
                    Cursor cursor3 = hVar2.f3379a;
                    if (cursor3 != null) {
                        cursor3.close();
                    }
                    threadLocal.set(hVar);
                    return dynamiteModule;
                } catch (RemoteException e2) {
                    throw new a("Failed to load remote module.", e2);
                } catch (a e3) {
                    throw e3;
                } catch (Throwable th) {
                    c.d.b.a.b.k.c.a(context, th);
                    throw new a("Failed to load remote module.", th);
                }
            } catch (a e4) {
                String strValueOf = String.valueOf(e4.getMessage());
                Log.w("DynamiteModule", strValueOf.length() != 0 ? "Failed to load remote module: ".concat(strValueOf) : new String("Failed to load remote module: "));
                int i9 = kVarA.f3381a;
                if (i9 == 0 || bVar.a(context, str, new i(i9)).f3383c != -1) {
                    throw new a("Remote load failed. No local fallback found.", e4);
                }
                DynamiteModule dynamiteModuleH2 = h(context, str);
                if (jLongValue == 0) {
                    j.remove();
                } else {
                    j.set(Long.valueOf(jLongValue));
                }
                Cursor cursor4 = hVar2.f3379a;
                if (cursor4 != null) {
                    cursor4.close();
                }
                i.set(hVar);
                return dynamiteModuleH2;
            }
        } catch (Throwable th2) {
            if (jLongValue == 0) {
                j.remove();
            } else {
                j.set(Long.valueOf(jLongValue));
            }
            Cursor cursor5 = hVar2.f3379a;
            if (cursor5 != null) {
                cursor5.close();
            }
            i.set(hVar);
            throw th2;
        }
    }

    public static int e(@RecentlyNonNull Context context, @RecentlyNonNull String str, boolean z) {
        Object systemClassLoader;
        ClassLoader aVar;
        Throwable th;
        Cursor cursor;
        RemoteException e2;
        int i2;
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool3 = f;
                Cursor cursor2 = null;
                if (bool3 == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader != null) {
                                    if (classLoader != ClassLoader.getSystemClassLoader()) {
                                        try {
                                            i(classLoader);
                                        } catch (a unused) {
                                        }
                                    }
                                    bool2 = bool;
                                    f = bool2;
                                    bool3 = bool2;
                                } else {
                                    if ("com.google.android.gms".equals(context.getApplicationContext().getPackageName())) {
                                        systemClassLoader = ClassLoader.getSystemClassLoader();
                                    } else {
                                        try {
                                            int iF = f(context, str, z);
                                            String str2 = g;
                                            if (str2 != null && !str2.isEmpty()) {
                                                if (Build.VERSION.SDK_INT >= 29) {
                                                    String str3 = g;
                                                    Objects.requireNonNull(str3, "null reference");
                                                    aVar = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                } else {
                                                    String str4 = g;
                                                    Objects.requireNonNull(str4, "null reference");
                                                    aVar = new c.d.b.a.d.a(str4, ClassLoader.getSystemClassLoader());
                                                }
                                                i(aVar);
                                                declaredField.set(null, aVar);
                                                f = bool;
                                                return iF;
                                            }
                                            return iF;
                                        } catch (a unused2) {
                                            systemClassLoader = ClassLoader.getSystemClassLoader();
                                        }
                                    }
                                    declaredField.set(null, systemClassLoader);
                                }
                                bool = bool2;
                                bool2 = bool;
                                f = bool2;
                                bool3 = bool2;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e3) {
                        String strValueOf = String.valueOf(e3);
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(strValueOf);
                        Log.w("DynamiteModule", sb.toString());
                    }
                }
                if (bool3.booleanValue()) {
                    try {
                        return f(context, str, z);
                    } catch (a e4) {
                        String strValueOf2 = String.valueOf(e4.getMessage());
                        Log.w("DynamiteModule", strValueOf2.length() != 0 ? "Failed to retrieve remote module version: ".concat(strValueOf2) : new String("Failed to retrieve remote module version: "));
                        return 0;
                    }
                }
                l lVarJ = j(context);
                try {
                    if (lVarJ == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelX = lVarJ.X(6, lVarJ.h0());
                        int i3 = parcelX.readInt();
                        parcelX.recycle();
                        if (i3 >= 3) {
                            cursor = (Cursor) c.d.b.a.c.b.J1(lVarJ.T1(new c.d.b.a.c.b(context), str, z, j.get().longValue()));
                            if (cursor != null) {
                                try {
                                    if (cursor.moveToFirst()) {
                                        i2 = cursor.getInt(0);
                                        cursor2 = (i2 <= 0 || !g(cursor)) ? cursor : null;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    }
                                } catch (RemoteException e5) {
                                    e2 = e5;
                                    cursor2 = cursor;
                                    String strValueOf3 = String.valueOf(e2.getMessage());
                                    Log.w("DynamiteModule", strValueOf3.length() != 0 ? "Failed to retrieve remote module version: ".concat(strValueOf3) : new String("Failed to retrieve remote module version: "));
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th3) {
                                    th = th3;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    throw th;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            if (cursor == null) {
                                return 0;
                            }
                            cursor.close();
                            return 0;
                        }
                        if (i3 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            c.d.b.a.c.b bVar = new c.d.b.a.c.b(context);
                            Parcel parcelH0 = lVarJ.h0();
                            c.d.b.a.e.c.c.b(parcelH0, bVar);
                            parcelH0.writeString(str);
                            parcelH0.writeInt(z ? 1 : 0);
                            Parcel parcelX2 = lVarJ.X(5, parcelH0);
                            i2 = parcelX2.readInt();
                            parcelX2.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            c.d.b.a.c.b bVar2 = new c.d.b.a.c.b(context);
                            Parcel parcelH1 = lVarJ.h0();
                            c.d.b.a.e.c.c.b(parcelH1, bVar2);
                            parcelH1.writeString(str);
                            parcelH1.writeInt(z ? 1 : 0);
                            Parcel parcelX3 = lVarJ.X(3, parcelH1);
                            i2 = parcelX3.readInt();
                            parcelX3.recycle();
                        }
                        return i2;
                    } catch (RemoteException e6) {
                        e2 = e6;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    cursor = null;
                }
            }
        } catch (Throwable th5) {
            c.d.b.a.b.k.c.a(context, th5);
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    public static int f(Context context, String str, boolean z) throws Throwable {
        Exception e2;
        Throwable th;
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(j.get().longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int i2 = cursorQuery.getInt(0);
                            if (i2 > 0) {
                                synchronized (DynamiteModule.class) {
                                    g = cursorQuery.getString(2);
                                    int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                    if (columnIndex >= 0) {
                                        h = cursorQuery.getInt(columnIndex);
                                    }
                                }
                                cursor = g(cursorQuery) ? null : cursorQuery;
                            }
                            if (cursor != null) {
                                cursor.close();
                            }
                            return i2;
                        }
                    } catch (Exception e3) {
                        e2 = e3;
                        if (e2 instanceof a) {
                            throw e2;
                        }
                        throw new a("V2 version check failed", e2);
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new a("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e4) {
            e2 = e4;
        }
    }

    public static boolean g(Cursor cursor) {
        h hVar = i.get();
        if (hVar == null || hVar.f3379a != null) {
            return false;
        }
        hVar.f3379a = cursor;
        return true;
    }

    public static DynamiteModule h(Context context, String str) {
        String strValueOf = String.valueOf(str);
        Log.i("DynamiteModule", strValueOf.length() != 0 ? "Selected local version of ".concat(strValueOf) : new String("Selected local version of "));
        return new DynamiteModule(context.getApplicationContext());
    }

    @GuardedBy("DynamiteModule.class")
    public static void i(ClassLoader classLoader) throws a {
        m mVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                mVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                mVar = iInterfaceQueryLocalInterface instanceof m ? (m) iInterfaceQueryLocalInterface : new m(iBinder);
            }
            m = mVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new a("Failed to instantiate dynamite loader", e2);
        }
    }

    public static l j(Context context) {
        l lVar;
        synchronized (DynamiteModule.class) {
            l lVar2 = l;
            if (lVar2 != null) {
                return lVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    lVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    lVar = iInterfaceQueryLocalInterface instanceof l ? (l) iInterfaceQueryLocalInterface : new l(iBinder);
                }
                if (lVar != null) {
                    l = lVar;
                    return lVar;
                }
            } catch (Exception e2) {
                String strValueOf = String.valueOf(e2.getMessage());
                Log.e("DynamiteModule", strValueOf.length() != 0 ? "Failed to load IDynamiteLoader from GmsCore: ".concat(strValueOf) : new String("Failed to load IDynamiteLoader from GmsCore: "));
            }
            return null;
        }
    }

    @RecentlyNonNull
    public IBinder c(@RecentlyNonNull String str) throws a {
        try {
            return (IBinder) this.f10656a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            String strValueOf = String.valueOf(str);
            throw new a(strValueOf.length() != 0 ? "Failed to instantiate module class: ".concat(strValueOf) : new String("Failed to instantiate module class: "), e2);
        }
    }
}
