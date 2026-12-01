package c.d.b.a.e.a;

import c.d.b.a.e.a.u42;
import c.d.b.a.e.a.x42;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class x42<MessageType extends x42<MessageType, BuilderType>, BuilderType extends u42<MessageType, BuilderType>> extends h32<MessageType, BuilderType> {
    private static final Map<Object, x42<?, ?>> zzb = new ConcurrentHashMap();
    public g72 zzc = g72.f;
    public int zzd = -1;

    public static <T extends x42<T, ?>> T i(T t) throws j52 {
        if (t.p()) {
            return t;
        }
        throw new j52(new e72().getMessage());
    }

    public static Object j(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static b52 k(b52 b52Var) {
        y42 y42Var = (y42) b52Var;
        int i = y42Var.f8501d;
        return y42Var.h(i == 0 ? 10 : i + i);
    }

    public static <E> f52<E> l(f52<E> f52Var) {
        int size = f52Var.size();
        return f52Var.h(size == 0 ? 10 : size + size);
    }

    public static <T extends x42<T, ?>> T m(T t, byte[] bArr, int i, int i2, k42 k42Var) throws j52 {
        T t2 = (T) t.u(4, null, null);
        try {
            r62 r62VarA = j62.f5332c.a(t2.getClass());
            r62VarA.m(t2, bArr, 0, i2, new k32(k42Var));
            r62VarA.h(t2);
            if (t2.zza == 0) {
                return t2;
            }
            throw new RuntimeException();
        } catch (IOException e2) {
            if (e2.getCause() instanceof j52) {
                throw ((j52) e2.getCause());
            }
            throw new j52(e2.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw j52.a();
        }
    }

    public static <T extends x42<T, ?>> T n(T t, x32 x32Var, k42 k42Var) throws j52 {
        try {
            a42 a42VarZ = x32Var.z();
            T t2 = (T) t.u(4, null, null);
            try {
                r62 r62VarA = j62.f5332c.a(t2.getClass());
                b42 b42Var = a42VarZ.f3415b;
                if (b42Var == null) {
                    b42Var = new b42(a42VarZ);
                }
                r62VarA.i(t2, b42Var, k42Var);
                r62VarA.h(t2);
                try {
                    a42VarZ.g(0);
                    i(t2);
                    return t2;
                } catch (j52 e2) {
                    throw e2;
                }
            } catch (IOException e3) {
                if (e3.getCause() instanceof j52) {
                    throw ((j52) e3.getCause());
                }
                throw new j52(e3.getMessage());
            } catch (RuntimeException e4) {
                if (e4.getCause() instanceof j52) {
                    throw ((j52) e4.getCause());
                }
                throw e4;
            }
        } catch (j52 e5) {
            throw e5;
        }
    }

    public static <T extends x42> T s(Class<T> cls) {
        Map<Object, x42<?, ?>> map = zzb;
        x42<?, ?> x42Var = map.get(cls);
        if (x42Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                x42Var = map.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (x42Var == null) {
            x42Var = (x42) ((x42) q72.i(cls)).u(6, null, null);
            if (x42Var == null) {
                throw new IllegalStateException();
            }
            map.put(cls, x42Var);
        }
        return x42Var;
    }

    public static <T extends x42> void t(Class<T> cls, T t) {
        zzb.put(cls, t);
    }

    /*  JADX ERROR: StackOverflowError in pass: MethodInvokeVisitor
        java.lang.StackOverflowError
        	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:99)
        	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:114)
        	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:120)
        */
    @Override // c.d.b.a.e.a.b62
    public final /* bridge */ /* synthetic */ c.d.b.a.e.a.g32 a() {
        /*
            r2 = this;
            r0 = 5
            r1 = 0
            java.lang.Object r0 = r2.u(r0, r1, r1)
            c.d.b.a.e.a.u42 r0 = (c.d.b.a.e.a.u42) r0
            r0.j(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.x42.a():c.d.b.a.e.a.g32");
    }

    @Override // c.d.b.a.e.a.c62
    public final /* bridge */ /* synthetic */ b62 c() {
        return (x42) u(6, null, null);
    }

    @Override // c.d.b.a.e.a.b62
    public final /* bridge */ /* synthetic */ g32 d() {
        return (u42) u(5, null, null);
    }

    @Override // c.d.b.a.e.a.b62
    public final int e() {
        int i = this.zzd;
        if (i != -1) {
            return i;
        }
        int iE = j62.f5332c.a(getClass()).e(this);
        this.zzd = iE;
        return iE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return j62.f5332c.a(getClass()).g(this, (x42) obj);
        }
        return false;
    }

    @Override // c.d.b.a.e.a.h32
    public final int f() {
        return this.zzd;
    }

    @Override // c.d.b.a.e.a.h32
    public final void g(int i) {
        this.zzd = i;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iD = j62.f5332c.a(getClass()).d(this);
        this.zza = iD;
        return iD;
    }

    public final <MessageType extends x42<MessageType, BuilderType>, BuilderType extends u42<MessageType, BuilderType>> BuilderType o() {
        return (BuilderType) u(5, null, null);
    }

    public final boolean p() {
        byte bByteValue = ((Byte) u(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zL = j62.f5332c.a(getClass()).l(this);
        u(2, true != zL ? null : this, null);
        return zL;
    }

    public final BuilderType q() {
        BuilderType buildertype = (BuilderType) u(5, null, null);
        buildertype.j(this);
        return buildertype;
    }

    public final void r(f42 f42Var) {
        r62 r62VarA = j62.f5332c.a(getClass());
        g42 g42Var = f42Var.f4487a;
        if (g42Var == null) {
            g42Var = new g42(f42Var);
        }
        r62VarA.k(this, g42Var);
    }

    public final String toString() {
        String string = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        wh1.S0(this, sb, 0);
        return sb.toString();
    }

    public abstract Object u(int i, Object obj, Object obj2);
}
