package c.d.b.a.e.a;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class q72 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f6826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?> f6827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f6828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f6829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p72 f6830e;
    public static final boolean f;
    public static final boolean g;
    public static final long h;
    public static final boolean i;

    static {
        Unsafe unsafeT = t();
        f6826a = unsafeT;
        f6827b = j32.f5317a;
        boolean zC = c(Long.TYPE);
        f6828c = zC;
        boolean zC2 = c(Integer.TYPE);
        f6829d = zC2;
        p72 o72Var = null;
        if (unsafeT != null) {
            if (!j32.a()) {
                o72Var = new o72(unsafeT);
            } else if (zC) {
                o72Var = new n72(unsafeT);
            } else if (zC2) {
                o72Var = new m72(unsafeT);
            }
        }
        f6830e = o72Var;
        f = o72Var == null ? false : o72Var.j();
        g = o72Var == null ? false : o72Var.i();
        h = a(byte[].class);
        a(boolean[].class);
        b(boolean[].class);
        a(int[].class);
        b(int[].class);
        a(long[].class);
        b(long[].class);
        a(float[].class);
        b(float[].class);
        a(double[].class);
        b(double[].class);
        a(Object[].class);
        b(Object[].class);
        Field fieldD = d();
        if (fieldD != null && o72Var != null) {
            o72Var.k(fieldD);
        }
        i = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static int a(Class<?> cls) {
        if (g) {
            return f6830e.l(cls);
        }
        return -1;
    }

    public static int b(Class<?> cls) {
        if (g) {
            return f6830e.m(cls);
        }
        return -1;
    }

    public static boolean c(Class<?> cls) {
        if (!j32.a()) {
            return false;
        }
        try {
            Class<?> cls2 = f6827b;
            Class<?> cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class<?> cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Field d() {
        Field declaredField;
        Field declaredField2;
        if (j32.a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    public static byte e(Object obj, long j) {
        return (byte) ((f6830e.n(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    public static byte f(Object obj, long j) {
        return (byte) ((f6830e.n(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255);
    }

    public static void g(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        p72 p72Var = f6830e;
        int iN = p72Var.n(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        p72Var.o(obj, j2, ((255 & b2) << i2) | (iN & (~(255 << i2))));
    }

    public static void h(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        p72 p72Var = f6830e;
        int i2 = (((int) j) & 3) << 3;
        p72Var.o(obj, j2, ((255 & b2) << i2) | (p72Var.n(obj, j2) & (~(255 << i2))));
    }

    public static <T> T i(Class<T> cls) {
        try {
            return (T) f6826a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static int j(Object obj, long j) {
        return f6830e.n(obj, j);
    }

    public static long k(Object obj, long j) {
        return f6830e.p(obj, j);
    }

    public static void l(Object obj, long j, long j2) {
        f6830e.q(obj, j, j2);
    }

    public static boolean m(Object obj, long j) {
        return f6830e.c(obj, j);
    }

    public static float n(Object obj, long j) {
        return f6830e.e(obj, j);
    }

    public static double o(Object obj, long j) {
        return f6830e.g(obj, j);
    }

    public static void p(Object obj, long j, double d2) {
        f6830e.h(obj, j, d2);
    }

    public static Object q(Object obj, long j) {
        return f6830e.r(obj, j);
    }

    public static byte r(byte[] bArr, long j) {
        return f6830e.a(bArr, h + j);
    }

    public static void s(byte[] bArr, long j, byte b2) {
        f6830e.b(bArr, h + j, b2);
    }

    public static Unsafe t() {
        try {
            return (Unsafe) AccessController.doPrivileged(new l72());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ void u(Throwable th) {
        Logger logger = Logger.getLogger(q72.class.getName());
        Level level = Level.WARNING;
        String strValueOf = String.valueOf(th);
        logger.logp(level, "com.google.protobuf.UnsafeUtil", "logMissingMethod", c.a.a.a.a.f(new StringBuilder(strValueOf.length() + 71), "platform method missing - proto runtime falling back to safer methods: ", strValueOf));
    }
}
