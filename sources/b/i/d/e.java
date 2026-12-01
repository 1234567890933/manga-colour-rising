package b.i.d;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import b.i.g.l;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class e extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Class<?> f1416b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Constructor<?> f1417c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f1418d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f1419e = null;
    public static boolean f = false;

    public static boolean f(Object obj, String str, int i, boolean z) throws NoSuchMethodException {
        g();
        try {
            return ((Boolean) f1418d.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static void g() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f) {
            return;
        }
        f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi21Impl", e2.getClass().getName(), e2);
            method = null;
            cls = null;
            method2 = null;
        }
        f1417c = constructor;
        f1416b = cls;
        f1418d = method2;
        f1419e = method;
    }

    @Override // b.i.d.k
    public Typeface a(Context context, b.i.c.b.d dVar, Resources resources, int i) throws NoSuchMethodException {
        g();
        try {
            Object objNewInstance = f1417c.newInstance(new Object[0]);
            for (b.i.c.b.e eVar : dVar.f1384a) {
                File fileX = b.i.b.e.x(context);
                if (fileX == null) {
                    return null;
                }
                try {
                    if (!b.i.b.e.m(fileX, resources, eVar.f)) {
                        fileX.delete();
                        return null;
                    }
                    boolean zF = f(objNewInstance, fileX.getPath(), eVar.f1386b, eVar.f1387c);
                    fileX.delete();
                    if (!zF) {
                        return null;
                    }
                } catch (RuntimeException unused) {
                    fileX.delete();
                    return null;
                } catch (Throwable th) {
                    fileX.delete();
                    throw th;
                }
            }
            g();
            try {
                Object objNewInstance2 = Array.newInstance(f1416b, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f1419e.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e2) {
                throw new RuntimeException(e2);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // b.i.d.k
    public Typeface b(Context context, CancellationSignal cancellationSignal, l[] lVarArr, int i) {
        File file;
        if (lVarArr.length < 1) {
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(((l) k.e(lVarArr, i, new j(this))).f1459a, "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                try {
                    String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                    file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (ErrnoException unused) {
            }
            if (file != null && file.canRead()) {
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceCreateFromFile;
            }
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            try {
                Typeface typefaceC = c(context, fileInputStream);
                fileInputStream.close();
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceC;
            } catch (Throwable th3) {
                try {
                    fileInputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused2) {
            return null;
        }
    }
}
