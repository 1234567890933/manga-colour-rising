package org.tensorflow.lite;

import d.a.a.e;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class TensorFlowLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[][] f10903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Throwable f10904c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicBoolean[] f10906e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f10902a = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f10905d = false;

    static {
        int i = 0;
        String[][] strArr = {new String[]{"tensorflowlite_jni", "tensorflowlite_jni_stable"}, new String[]{"tensorflowlite_jni_gms_client"}};
        f10903b = strArr;
        UnsatisfiedLinkError unsatisfiedLinkError = null;
        for (String[] strArr2 : strArr) {
            for (String str : strArr2) {
                try {
                    System.loadLibrary(str);
                    f10902a.info("Loaded native library: " + str);
                    break;
                } catch (UnsatisfiedLinkError e2) {
                    f10902a.info("Didn't load native library: " + str);
                    if (unsatisfiedLinkError == null) {
                        unsatisfiedLinkError = e2;
                    } else {
                        unsatisfiedLinkError.addSuppressed(e2);
                    }
                }
            }
        }
        f10904c = unsatisfiedLinkError;
        e.a.EnumC0108a.values();
        f10906e = new AtomicBoolean[3];
        while (true) {
            e.a.EnumC0108a.values();
            if (i >= 3) {
                return;
            }
            f10906e[i] = new AtomicBoolean();
            i++;
        }
    }

    public static void a() {
        if (f10905d) {
            return;
        }
        try {
            nativeDoNothing();
            f10905d = true;
        } catch (UnsatisfiedLinkError e2) {
            Throwable th = f10904c;
            if (th == null) {
                th = e2;
            }
            UnsatisfiedLinkError unsatisfiedLinkError = new UnsatisfiedLinkError("Failed to load native TensorFlow Lite methods. Check that the correct native libraries are present, and, if using a custom native library, have been properly loaded via System.loadLibrary():\n  " + th);
            unsatisfiedLinkError.initCause(e2);
            throw unsatisfiedLinkError;
        }
    }

    public static native void nativeDoNothing();
}
