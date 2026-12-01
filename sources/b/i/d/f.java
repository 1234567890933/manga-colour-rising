package b.i.d;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import b.i.g.l;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?> f1420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Constructor<?> f1421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f1422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f1423e;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi24Impl", e2.getClass().getName(), e2);
            cls = null;
            method = null;
            method2 = null;
        }
        f1421c = constructor;
        f1420b = cls;
        f1422d = method2;
        f1423e = method;
    }

    public static boolean f(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f1422d.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface g(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(f1420b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f1423e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // b.i.d.k
    public Typeface a(Context context, b.i.c.b.d dVar, Resources resources, int i) {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = f1421c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (b.i.c.b.e eVar : dVar.f1384a) {
            int i2 = eVar.f;
            File fileX = b.i.b.e.x(context);
            if (fileX == null) {
                map = null;
            } else {
                try {
                    if (b.i.b.e.m(fileX, resources, i2)) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(fileX);
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                                fileX.delete();
                            } catch (Throwable th) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (IOException unused2) {
                            map = null;
                        }
                    } else {
                        fileX.delete();
                        map = null;
                    }
                } catch (Throwable th3) {
                    fileX.delete();
                    throw th3;
                }
            }
            if (map == null || !f(objNewInstance, map, eVar.f1389e, eVar.f1386b, eVar.f1387c)) {
                return null;
            }
        }
        return g(objNewInstance);
    }

    @Override // b.i.d.k
    public Typeface b(Context context, CancellationSignal cancellationSignal, l[] lVarArr, int i) {
        Object objNewInstance;
        try {
            objNewInstance = f1421c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        b.f.h hVar = new b.f.h();
        for (l lVar : lVarArr) {
            Uri uri = lVar.f1459a;
            ByteBuffer byteBufferF = (ByteBuffer) hVar.get(uri);
            if (byteBufferF == null) {
                byteBufferF = b.i.b.e.F(context, cancellationSignal, uri);
                hVar.put(uri, byteBufferF);
            }
            if (byteBufferF == null || !f(objNewInstance, byteBufferF, lVar.f1460b, lVar.f1461c, lVar.f1462d)) {
                return null;
            }
        }
        Typeface typefaceG = g(objNewInstance);
        if (typefaceG == null) {
            return null;
        }
        return Typeface.create(typefaceG, i);
    }
}
