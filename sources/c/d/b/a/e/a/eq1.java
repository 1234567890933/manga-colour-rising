package c.d.b.a.e.a;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class eq1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NullableDecl
    public static final Object f4396a;

    static {
        Object objA = a();
        f4396a = objA;
        if (objA != null) {
            b("getStackTraceElement", Throwable.class, Integer.TYPE);
        }
        if (objA == null) {
            return;
        }
        try {
            Method methodB = b("getStackTraceDepth", Throwable.class);
            if (methodB == null) {
                return;
            }
            methodB.invoke(a(), new Throwable());
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
        }
    }

    @NullableDecl
    public static Object a() {
        try {
            return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", new Class[0]).invoke(null, new Object[0]);
        } catch (ThreadDeath e2) {
            throw e2;
        } catch (Throwable unused) {
            return null;
        }
    }

    @NullableDecl
    public static Method b(String str, Class<?>... clsArr) {
        try {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(str, clsArr);
        } catch (ThreadDeath e2) {
            throw e2;
        } catch (Throwable unused) {
            return null;
        }
    }
}
