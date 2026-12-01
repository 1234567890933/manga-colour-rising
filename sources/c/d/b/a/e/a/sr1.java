package c.d.b.a.e.a;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class sr1 extends jr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f7351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f7352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f7353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f7354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f7355e;
    public static final long f;

    public class a implements PrivilegedExceptionAction<Unsafe> {
        public static final Unsafe a() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }

        @Override // java.security.PrivilegedExceptionAction
        public final /* bridge */ /* synthetic */ Unsafe run() {
            return a();
        }
    }

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new a());
        }
        try {
            f7353c = unsafe.objectFieldOffset(ur1.class.getDeclaredField("d"));
            f7352b = unsafe.objectFieldOffset(ur1.class.getDeclaredField("c"));
            f7354d = unsafe.objectFieldOffset(ur1.class.getDeclaredField("b"));
            f7355e = unsafe.objectFieldOffset(tr1.class.getDeclaredField("a"));
            f = unsafe.objectFieldOffset(tr1.class.getDeclaredField("b"));
            f7351a = unsafe;
        } catch (Exception e3) {
            Object obj = eq1.f4396a;
            if (e3 instanceof RuntimeException) {
                throw ((RuntimeException) e3);
            }
            if (!(e3 instanceof Error)) {
                throw new RuntimeException(e3);
            }
            throw ((Error) e3);
        }
    }

    @Override // c.d.b.a.e.a.jr1
    public final void a(tr1 tr1Var, Thread thread) {
        f7351a.putObject(tr1Var, f7355e, thread);
    }

    @Override // c.d.b.a.e.a.jr1
    public final void b(tr1 tr1Var, tr1 tr1Var2) {
        f7351a.putObject(tr1Var, f, tr1Var2);
    }

    @Override // c.d.b.a.e.a.jr1
    public final boolean c(ur1<?> ur1Var, tr1 tr1Var, tr1 tr1Var2) {
        return f7351a.compareAndSwapObject(ur1Var, f7353c, tr1Var, tr1Var2);
    }

    @Override // c.d.b.a.e.a.jr1
    public final boolean d(ur1<?> ur1Var, mr1 mr1Var, mr1 mr1Var2) {
        return f7351a.compareAndSwapObject(ur1Var, f7352b, mr1Var, mr1Var2);
    }

    @Override // c.d.b.a.e.a.jr1
    public final boolean e(ur1<?> ur1Var, Object obj, Object obj2) {
        return f7351a.compareAndSwapObject(ur1Var, f7354d, obj, obj2);
    }
}
