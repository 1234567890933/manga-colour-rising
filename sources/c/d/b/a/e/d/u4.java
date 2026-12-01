package c.d.b.a.e.d;

import c.d.b.a.e.a.wh1;
import c.d.b.a.e.d.u4;
import c.d.b.a.e.d.u4.b;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class u4<MessageType extends u4<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends l3<MessageType, BuilderType> {
    private static Map<Object, u4<?, ?>> zzd = new ConcurrentHashMap();
    public e7 zzb = e7.f;
    private int zzc = -1;

    public static class a<T extends u4<T, ?>> extends p3<T> {
        public a(T t) {
        }
    }

    public static abstract class b<MessageType extends u4<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends n3<MessageType, BuilderType> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MessageType f9195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public MessageType f9196c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f9197d = false;

        public b(MessageType messagetype) {
            this.f9195b = messagetype;
            this.f9196c = (MessageType) messagetype.m(4, null, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ Object clone() {
            b bVar = (b) this.f9195b.m(5, null, null);
            bVar.f((u4) i());
            return bVar;
        }

        @Override // c.d.b.a.e.d.f6
        public final /* synthetic */ e6 e() {
            return this.f9195b;
        }

        public final BuilderType f(MessageType messagetype) {
            if (this.f9197d) {
                h();
                this.f9197d = false;
            }
            MessageType messagetype2 = this.f9196c;
            p6.f9106c.b(messagetype2).g(messagetype2, messagetype);
            return this;
        }

        public final b g(byte[] bArr, int i, h4 h4Var) throws e5 {
            if (this.f9197d) {
                h();
                this.f9197d = false;
            }
            try {
                p6.f9106c.b(this.f9196c).h(this.f9196c, bArr, 0, i, new s3(h4Var));
                return this;
            } catch (e5 e2) {
                throw e2;
            } catch (IOException e3) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e3);
            } catch (IndexOutOfBoundsException unused) {
                throw e5.a();
            }
        }

        public void h() {
            MessageType messagetype = (MessageType) this.f9196c.m(4, null, null);
            p6.f9106c.b(messagetype).g(messagetype, this.f9196c);
            this.f9196c = messagetype;
        }

        public e6 i() {
            if (!this.f9197d) {
                MessageType messagetype = this.f9196c;
                p6.f9106c.b(messagetype).d(messagetype);
                this.f9197d = true;
            }
            return this.f9196c;
        }

        public e6 j() {
            u4 u4Var = (u4) i();
            if (u4Var.h0()) {
                return u4Var;
            }
            throw new d7();
        }
    }

    public static final class c implements p4<c> {
        @Override // c.d.b.a.e.d.p4
        public final r7 a() {
            throw new NoSuchMethodError();
        }

        @Override // c.d.b.a.e.d.p4
        public final y7 b() {
            throw new NoSuchMethodError();
        }

        @Override // c.d.b.a.e.d.p4
        public final boolean c() {
            throw new NoSuchMethodError();
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // c.d.b.a.e.d.p4
        public final boolean e() {
            throw new NoSuchMethodError();
        }

        @Override // c.d.b.a.e.d.p4
        public final d6 h(d6 d6Var, e6 e6Var) {
            throw new NoSuchMethodError();
        }

        @Override // c.d.b.a.e.d.p4
        public final h6 i(h6 h6Var, h6 h6Var2) {
            throw new NoSuchMethodError();
        }

        @Override // c.d.b.a.e.d.p4
        public final int zza() {
            throw new NoSuchMethodError();
        }
    }

    public static abstract class d<MessageType extends d<MessageType, BuilderType>, BuilderType> extends u4<MessageType, BuilderType> implements f6 {
        public n4<c> zzc = n4.f9077d;

        public final n4<c> r() {
            n4<c> n4Var = this.zzc;
            if (n4Var.f9079b) {
                this.zzc = (n4) n4Var.clone();
            }
            return this.zzc;
        }
    }

    public static final enum e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9198a = {1, 2, 3, 4, 5, 6, 7};

        public static int[] a() {
            return (int[]) f9198a.clone();
        }
    }

    public static class f<ContainingType extends e6, Type> extends i4<ContainingType, Type> {
    }

    public static <T extends u4<?, ?>> T j(Class<T> cls) {
        u4<?, ?> u4Var = zzd.get(cls);
        if (u4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                u4Var = zzd.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (u4Var == null) {
            u4Var = (T) ((u4) l7.c(cls)).m(6, null, null);
            if (u4Var == null) {
                throw new IllegalStateException();
            }
            zzd.put(cls, u4Var);
        }
        return (T) u4Var;
    }

    public static <E> b5<E> k(b5<E> b5Var) {
        int size = b5Var.size();
        return b5Var.b(size == 0 ? 10 : size << 1);
    }

    public static c5 l(c5 c5Var) {
        int i = ((s5) c5Var).f9170d;
        return ((s5) c5Var).b(i == 0 ? 10 : i << 1);
    }

    public static Object n(Method method, Object obj, Object... objArr) {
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

    public static <T extends u4<?, ?>> void o(Class<T> cls, T t) {
        zzd.put(cls, t);
    }

    @Override // c.d.b.a.e.d.e6
    public final /* synthetic */ d6 X() {
        b bVar = (b) m(5, null, null);
        bVar.f(this);
        return bVar;
    }

    @Override // c.d.b.a.e.d.e6
    public final int b() {
        if (this.zzc == -1) {
            this.zzc = p6.f9106c.b(this).b(this);
        }
        return this.zzc;
    }

    @Override // c.d.b.a.e.d.e6
    public final /* synthetic */ d6 c() {
        return (b) m(5, null, null);
    }

    @Override // c.d.b.a.e.d.e6
    public final void d(e4 e4Var) {
        s6 s6VarB = p6.f9106c.b(this);
        g4 g4Var = e4Var.f8933a;
        if (g4Var == null) {
            g4Var = new g4(e4Var);
        }
        s6VarB.e(this, g4Var);
    }

    @Override // c.d.b.a.e.d.f6
    public final /* synthetic */ e6 e() {
        return (u4) m(6, null, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return p6.f9106c.b(this).f(this, (u4) obj);
        }
        return false;
    }

    @Override // c.d.b.a.e.d.l3
    public final int h() {
        return this.zzc;
    }

    @Override // c.d.b.a.e.d.f6
    public final boolean h0() {
        byte bByteValue = ((Byte) m(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zC = p6.f9106c.b(this).c(this);
        m(2, zC ? this : null, null);
        return zC;
    }

    public int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iA = p6.f9106c.b(this).a(this);
        this.zza = iA;
        return iA;
    }

    @Override // c.d.b.a.e.d.l3
    public final void i(int i) {
        this.zzc = i;
    }

    public abstract Object m(int i, Object obj, Object obj2);

    public final <MessageType extends u4<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType p() {
        return (BuilderType) m(5, null, null);
    }

    public final BuilderType q() {
        BuilderType buildertype = (BuilderType) m(5, null, null);
        buildertype.f(this);
        return buildertype;
    }

    public String toString() {
        String string = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        wh1.P(this, sb, 0);
        return sb.toString();
    }
}
