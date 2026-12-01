package c.d.b.a.e.d;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class l7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f9049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?> f9050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f9051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f9052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f9053e;
    public static final boolean f;
    public static final boolean g;
    public static final long h;
    public static final boolean i;

    public static final class a extends c {
        public a(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // c.d.b.a.e.d.l7.c
        public final byte a(Object obj, long j) {
            return l7.i ? l7.t(obj, j) : l7.u(obj, j);
        }

        @Override // c.d.b.a.e.d.l7.c
        public final void b(Object obj, long j, byte b2) {
            if (l7.i) {
                l7.l(obj, j, b2);
            } else {
                l7.o(obj, j, b2);
            }
        }

        @Override // c.d.b.a.e.d.l7.c
        public final void c(Object obj, long j, double d2) {
            f(obj, j, Double.doubleToLongBits(d2));
        }

        @Override // c.d.b.a.e.d.l7.c
        public final void d(Object obj, long j, float f) {
            e(obj, j, Float.floatToIntBits(f));
        }

        @Override // c.d.b.a.e.d.l7.c
        public final void g(Object obj, long j, boolean z) {
            if (l7.i) {
                l7.l(obj, j, z ? (byte) 1 : (byte) 0);
            } else {
                l7.o(obj, j, z ? (byte) 1 : (byte) 0);
            }
        }

        @Override // c.d.b.a.e.d.l7.c
        public final boolean h(Object obj, long j) {
            if (l7.i) {
                return l7.t(obj, j) != 0;
            }
            return l7.u(obj, j) != 0;
        }

        @Override // c.d.b.a.e.d.l7.c
        public final float i(Object obj, long j) {
            return Float.intBitsToFloat(k(obj, j));
        }

        @Override // c.d.b.a.e.d.l7.c
        public final double j(Object obj, long j) {
            return Double.longBitsToDouble(l(obj, j));
        }
    }

    public static final class b extends c {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // c.d.b.a.e.d.l7.c
        public final byte a(Object obj, long j) {
            return l7.i ? l7.t(obj, j) : l7.u(obj, j);
        }

        @Override // c.d.b.a.e.d.l7.c
        public final void b(Object obj, long j, byte b2) {
            if (l7.i) {
                l7.l(obj, j, b2);
            } else {
                l7.o(obj, j, b2);
            }
        }

        @Override // c.d.b.a.e.d.l7.c
        public final void c(Object obj, long j, double d2) {
            f(obj, j, Double.doubleToLongBits(d2));
        }

        @Override // c.d.b.a.e.d.l7.c
        public final void d(Object obj, long j, float f) {
            e(obj, j, Float.floatToIntBits(f));
        }

        @Override // c.d.b.a.e.d.l7.c
        public final void g(Object obj, long j, boolean z) {
            if (l7.i) {
                l7.l(obj, j, z ? (byte) 1 : (byte) 0);
            } else {
                l7.o(obj, j, z ? (byte) 1 : (byte) 0);
            }
        }

        @Override // c.d.b.a.e.d.l7.c
        public final boolean h(Object obj, long j) {
            if (l7.i) {
                return l7.t(obj, j) != 0;
            }
            return l7.u(obj, j) != 0;
        }

        @Override // c.d.b.a.e.d.l7.c
        public final float i(Object obj, long j) {
            return Float.intBitsToFloat(k(obj, j));
        }

        @Override // c.d.b.a.e.d.l7.c
        public final double j(Object obj, long j) {
            return Double.longBitsToDouble(l(obj, j));
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Unsafe f9054a;

        public c(Unsafe unsafe) {
            this.f9054a = unsafe;
        }

        public abstract byte a(Object obj, long j);

        public abstract void b(Object obj, long j, byte b2);

        public abstract void c(Object obj, long j, double d2);

        public abstract void d(Object obj, long j, float f);

        public final void e(Object obj, long j, int i) {
            this.f9054a.putInt(obj, j, i);
        }

        public final void f(Object obj, long j, long j2) {
            this.f9054a.putLong(obj, j, j2);
        }

        public abstract void g(Object obj, long j, boolean z);

        public abstract boolean h(Object obj, long j);

        public abstract float i(Object obj, long j);

        public abstract double j(Object obj, long j);

        public final int k(Object obj, long j) {
            return this.f9054a.getInt(obj, j);
        }

        public final long l(Object obj, long j) {
            return this.f9054a.getLong(obj, j);
        }
    }

    public static final class d extends c {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // c.d.b.a.e.d.l7.c
        public final byte a(Object obj, long j) {
            return this.f9054a.getByte(obj, j);
        }

        @Override // c.d.b.a.e.d.l7.c
        public final void b(Object obj, long j, byte b2) {
            this.f9054a.putByte(obj, j, b2);
        }

        @Override // c.d.b.a.e.d.l7.c
        public final void c(Object obj, long j, double d2) {
            this.f9054a.putDouble(obj, j, d2);
        }

        @Override // c.d.b.a.e.d.l7.c
        public final void d(Object obj, long j, float f) {
            this.f9054a.putFloat(obj, j, f);
        }

        @Override // c.d.b.a.e.d.l7.c
        public final void g(Object obj, long j, boolean z) {
            this.f9054a.putBoolean(obj, j, z);
        }

        @Override // c.d.b.a.e.d.l7.c
        public final boolean h(Object obj, long j) {
            return this.f9054a.getBoolean(obj, j);
        }

        @Override // c.d.b.a.e.d.l7.c
        public final float i(Object obj, long j) {
            return this.f9054a.getFloat(obj, j);
        }

        @Override // c.d.b.a.e.d.l7.c
        public final double j(Object obj, long j) {
            return this.f9054a.getDouble(obj, j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0145 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0140  */
    /* JADX WARN: Code duplicated, block: B:57:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:58:0x01bf A[Catch: all -> 0x023e, TRY_LEAVE, TryCatch #7 {all -> 0x023e, blocks: (B:41:0x0145, B:44:0x0162, B:47:0x017d, B:51:0x0197, B:55:0x01b2, B:58:0x01bf, B:61:0x01d2, B:64:0x01ef, B:67:0x020c), top: B:108:0x0145 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:91:0x02b6  */
    static {
        String str;
        String str2;
        String str3;
        boolean z;
        Unsafe unsafe;
        boolean z2;
        boolean z3;
        Class<?> cls;
        Class<?> cls2;
        boolean z4;
        Field fieldS;
        c cVar;
        Unsafe unsafeK = k();
        f9049a = unsafeK;
        f9050b = q3.f9120a;
        Class<?> cls3 = Long.TYPE;
        boolean zP = p(cls3);
        f9051c = zP;
        Class<?> cls4 = Integer.TYPE;
        boolean zP2 = p(cls4);
        f9052d = zP2;
        c dVar = null;
        if (unsafeK != null) {
            if (!q3.a()) {
                dVar = new d(unsafeK);
            } else if (zP) {
                dVar = new a(unsafeK);
            } else if (zP2) {
                dVar = new b(unsafeK);
            }
        }
        f9053e = dVar;
        if (unsafeK != null) {
            try {
                Class<?> cls5 = unsafeK.getClass();
                str = "com.google.protobuf.UnsafeUtil";
                try {
                    cls5.getMethod("objectFieldOffset", Field.class);
                    cls5.getMethod("getLong", Object.class, cls3);
                    if (s() == null) {
                        str2 = "getByte";
                        z = false;
                        str3 = str;
                    } else {
                        if (q3.a()) {
                            str2 = "getByte";
                        } else {
                            cls5.getMethod("getByte", cls3);
                            Class<?>[] clsArr = new Class[2];
                            clsArr[0] = cls3;
                            str2 = "getByte";
                            try {
                                clsArr[1] = Byte.TYPE;
                                cls5.getMethod("putByte", clsArr);
                                cls5.getMethod("getInt", cls3);
                                cls5.getMethod("putInt", cls3, cls4);
                                cls5.getMethod("getLong", cls3);
                                cls5.getMethod("putLong", cls3, cls3);
                                cls5.getMethod("copyMemory", cls3, cls3, cls3);
                                cls5.getMethod("copyMemory", Object.class, cls3, Object.class, cls3, cls3);
                            } catch (Throwable th) {
                                th = th;
                                Logger logger = Logger.getLogger(l7.class.getName());
                                Level level = Level.WARNING;
                                String strValueOf = String.valueOf(th);
                                StringBuilder sb = new StringBuilder(strValueOf.length() + 71);
                                sb.append("platform method missing - proto runtime falling back to safer methods: ");
                                sb.append(strValueOf);
                                String string = sb.toString();
                                str3 = str;
                                logger.logp(level, str3, "supportsUnsafeByteBufferOperations", string);
                                z = false;
                            }
                        }
                        str3 = str;
                        z = true;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str2 = "getByte";
                    Logger logger2 = Logger.getLogger(l7.class.getName());
                    Level level2 = Level.WARNING;
                    String strValueOf2 = String.valueOf(th);
                    StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 71);
                    sb2.append("platform method missing - proto runtime falling back to safer methods: ");
                    sb2.append(strValueOf2);
                    String string2 = sb2.toString();
                    str3 = str;
                    logger2.logp(level2, str3, "supportsUnsafeByteBufferOperations", string2);
                    z = false;
                    f = z;
                    unsafe = f9049a;
                    if (unsafe != null) {
                        try {
                            cls = unsafe.getClass();
                            try {
                                cls.getMethod("objectFieldOffset", Field.class);
                                cls.getMethod("arrayBaseOffset", Class.class);
                                Class<?>[] clsArr2 = new Class[1];
                                clsArr2[0] = Class.class;
                                cls.getMethod("arrayIndexScale", clsArr2);
                                Class<?>[] clsArr3 = new Class[2];
                                clsArr3[0] = Object.class;
                                cls2 = Long.TYPE;
                                z2 = true;
                                try {
                                    clsArr3[1] = cls2;
                                    cls.getMethod("getInt", clsArr3);
                                    Class<?>[] clsArr4 = new Class[3];
                                    clsArr4[0] = Object.class;
                                    clsArr4[1] = cls2;
                                    clsArr4[2] = Integer.TYPE;
                                    cls.getMethod("putInt", clsArr4);
                                    Class<?>[] clsArr5 = new Class[2];
                                    clsArr5[0] = Object.class;
                                    clsArr5[1] = cls2;
                                    cls.getMethod("getLong", clsArr5);
                                    Class<?>[] clsArr6 = new Class[3];
                                    clsArr6[0] = Object.class;
                                    clsArr6[1] = cls2;
                                    clsArr6[2] = cls2;
                                    cls.getMethod("putLong", clsArr6);
                                    Class<?>[] clsArr7 = new Class[2];
                                    clsArr7[0] = Object.class;
                                    z4 = true;
                                    try {
                                        clsArr7[1] = cls2;
                                        cls.getMethod("getObject", clsArr7);
                                        Class<?>[] clsArr8 = new Class[3];
                                        clsArr8[0] = Object.class;
                                        clsArr8[1] = cls2;
                                        clsArr8[2] = Object.class;
                                        cls.getMethod("putObject", clsArr8);
                                        if (q3.a()) {
                                            z3 = true;
                                        } else {
                                            Class<?>[] clsArr9 = new Class[2];
                                            clsArr9[0] = Object.class;
                                            z4 = true;
                                            clsArr9[1] = cls2;
                                            cls.getMethod(str2, clsArr9);
                                            Class<?>[] clsArr10 = new Class[3];
                                            clsArr10[0] = Object.class;
                                            clsArr10[1] = cls2;
                                            clsArr10[2] = Byte.TYPE;
                                            cls.getMethod("putByte", clsArr10);
                                            Class<?>[] clsArr11 = new Class[2];
                                            clsArr11[0] = Object.class;
                                            try {
                                                clsArr11[1] = cls2;
                                                cls.getMethod("getBoolean", clsArr11);
                                                Class<?>[] clsArr12 = new Class[3];
                                                clsArr12[0] = Object.class;
                                                clsArr12[1] = cls2;
                                                clsArr12[2] = Boolean.TYPE;
                                                cls.getMethod("putBoolean", clsArr12);
                                                Class<?>[] clsArr13 = new Class[2];
                                                clsArr13[0] = Object.class;
                                                clsArr13[1] = cls2;
                                                cls.getMethod("getFloat", clsArr13);
                                                Class<?>[] clsArr14 = new Class[3];
                                                clsArr14[0] = Object.class;
                                                clsArr14[1] = cls2;
                                                clsArr14[2] = Float.TYPE;
                                                cls.getMethod("putFloat", clsArr14);
                                                Class<?>[] clsArr15 = new Class[2];
                                                clsArr15[0] = Object.class;
                                                z2 = true;
                                                clsArr15[1] = cls2;
                                                cls.getMethod("getDouble", clsArr15);
                                                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                                                z3 = true;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                z2 = true;
                                                Logger logger3 = Logger.getLogger(l7.class.getName());
                                                Level level3 = Level.WARNING;
                                                String strValueOf3 = String.valueOf(th);
                                                StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 71);
                                                sb3.append("platform method missing - proto runtime falling back to safer methods: ");
                                                sb3.append(strValueOf3);
                                                logger3.logp(level3, str3, "supportsUnsafeArrayOperations", sb3.toString());
                                                z3 = false;
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        z2 = z4;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                z2 = true;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            z2 = true;
                        }
                        g = z3;
                        h = h(byte[].class);
                        h(boolean[].class);
                        j(boolean[].class);
                        h(int[].class);
                        j(int[].class);
                        h(long[].class);
                        j(long[].class);
                        h(float[].class);
                        j(float[].class);
                        h(double[].class);
                        j(double[].class);
                        h(Object[].class);
                        j(Object[].class);
                        fieldS = s();
                        if (fieldS != null) {
                            cVar.f9054a.objectFieldOffset(fieldS);
                        }
                        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                            z2 = false;
                        }
                        i = z2;
                    }
                    z3 = false;
                    z2 = true;
                    g = z3;
                    h = h(byte[].class);
                    h(boolean[].class);
                    j(boolean[].class);
                    h(int[].class);
                    j(int[].class);
                    h(long[].class);
                    j(long[].class);
                    h(float[].class);
                    j(float[].class);
                    h(double[].class);
                    j(double[].class);
                    h(Object[].class);
                    j(Object[].class);
                    fieldS = s();
                    if (fieldS != null) {
                        cVar.f9054a.objectFieldOffset(fieldS);
                    }
                    if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                        z2 = false;
                    }
                    i = z2;
                }
            } catch (Throwable th8) {
                th = th8;
                str = "com.google.protobuf.UnsafeUtil";
            }
            f = z;
            unsafe = f9049a;
            if (unsafe != null) {
                cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                Class<?>[] clsArr16 = new Class[1];
                clsArr16[0] = Class.class;
                cls.getMethod("arrayIndexScale", clsArr16);
                Class<?>[] clsArr17 = new Class[2];
                clsArr17[0] = Object.class;
                cls2 = Long.TYPE;
                z2 = true;
                clsArr17[1] = cls2;
                cls.getMethod("getInt", clsArr17);
                Class<?>[] clsArr18 = new Class[3];
                clsArr18[0] = Object.class;
                clsArr18[1] = cls2;
                clsArr18[2] = Integer.TYPE;
                cls.getMethod("putInt", clsArr18);
                Class<?>[] clsArr19 = new Class[2];
                clsArr19[0] = Object.class;
                clsArr19[1] = cls2;
                cls.getMethod("getLong", clsArr19);
                Class<?>[] clsArr20 = new Class[3];
                clsArr20[0] = Object.class;
                clsArr20[1] = cls2;
                clsArr20[2] = cls2;
                cls.getMethod("putLong", clsArr20);
                Class<?>[] clsArr21 = new Class[2];
                clsArr21[0] = Object.class;
                z4 = true;
                clsArr21[1] = cls2;
                cls.getMethod("getObject", clsArr21);
                Class<?>[] clsArr22 = new Class[3];
                clsArr22[0] = Object.class;
                clsArr22[1] = cls2;
                clsArr22[2] = Object.class;
                cls.getMethod("putObject", clsArr22);
                if (q3.a()) {
                    z3 = true;
                } else {
                    Class<?>[] clsArr23 = new Class[2];
                    clsArr23[0] = Object.class;
                    z4 = true;
                    clsArr23[1] = cls2;
                    cls.getMethod(str2, clsArr23);
                    Class<?>[] clsArr110 = new Class[3];
                    clsArr110[0] = Object.class;
                    clsArr110[1] = cls2;
                    clsArr110[2] = Byte.TYPE;
                    cls.getMethod("putByte", clsArr110);
                    Class<?>[] clsArr111 = new Class[2];
                    clsArr111[0] = Object.class;
                    clsArr111[1] = cls2;
                    cls.getMethod("getBoolean", clsArr111);
                    Class<?>[] clsArr112 = new Class[3];
                    clsArr112[0] = Object.class;
                    clsArr112[1] = cls2;
                    clsArr112[2] = Boolean.TYPE;
                    cls.getMethod("putBoolean", clsArr112);
                    Class<?>[] clsArr113 = new Class[2];
                    clsArr113[0] = Object.class;
                    clsArr113[1] = cls2;
                    cls.getMethod("getFloat", clsArr113);
                    Class<?>[] clsArr114 = new Class[3];
                    clsArr114[0] = Object.class;
                    clsArr114[1] = cls2;
                    clsArr114[2] = Float.TYPE;
                    cls.getMethod("putFloat", clsArr114);
                    Class<?>[] clsArr115 = new Class[2];
                    clsArr115[0] = Object.class;
                    z2 = true;
                    clsArr115[1] = cls2;
                    cls.getMethod("getDouble", clsArr115);
                    cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                    z3 = true;
                }
                g = z3;
                h = h(byte[].class);
                h(boolean[].class);
                j(boolean[].class);
                h(int[].class);
                j(int[].class);
                h(long[].class);
                j(long[].class);
                h(float[].class);
                j(float[].class);
                h(double[].class);
                j(double[].class);
                h(Object[].class);
                j(Object[].class);
                fieldS = s();
                if (fieldS != null && (cVar = f9053e) != null) {
                    cVar.f9054a.objectFieldOffset(fieldS);
                }
                if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                    z2 = false;
                }
                i = z2;
            }
            z3 = false;
            z2 = true;
            g = z3;
            h = h(byte[].class);
            h(boolean[].class);
            j(boolean[].class);
            h(int[].class);
            j(int[].class);
            h(long[].class);
            j(long[].class);
            h(float[].class);
            j(float[].class);
            h(double[].class);
            j(double[].class);
            h(Object[].class);
            j(Object[].class);
            fieldS = s();
            if (fieldS != null) {
                cVar.f9054a.objectFieldOffset(fieldS);
            }
            if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                z2 = false;
            }
            i = z2;
        }
        str3 = "com.google.protobuf.UnsafeUtil";
        str2 = "getByte";
        z = false;
        f = z;
        unsafe = f9049a;
        if (unsafe != null) {
            cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            Class<?>[] clsArr116 = new Class[1];
            clsArr116[0] = Class.class;
            cls.getMethod("arrayIndexScale", clsArr116);
            Class<?>[] clsArr117 = new Class[2];
            clsArr117[0] = Object.class;
            cls2 = Long.TYPE;
            z2 = true;
            clsArr117[1] = cls2;
            cls.getMethod("getInt", clsArr117);
            Class<?>[] clsArr118 = new Class[3];
            clsArr118[0] = Object.class;
            clsArr118[1] = cls2;
            clsArr118[2] = Integer.TYPE;
            cls.getMethod("putInt", clsArr118);
            Class<?>[] clsArr119 = new Class[2];
            clsArr119[0] = Object.class;
            clsArr119[1] = cls2;
            cls.getMethod("getLong", clsArr119);
            Class<?>[] clsArr24 = new Class[3];
            clsArr24[0] = Object.class;
            clsArr24[1] = cls2;
            clsArr24[2] = cls2;
            cls.getMethod("putLong", clsArr24);
            Class<?>[] clsArr25 = new Class[2];
            clsArr25[0] = Object.class;
            z4 = true;
            clsArr25[1] = cls2;
            cls.getMethod("getObject", clsArr25);
            Class<?>[] clsArr26 = new Class[3];
            clsArr26[0] = Object.class;
            clsArr26[1] = cls2;
            clsArr26[2] = Object.class;
            cls.getMethod("putObject", clsArr26);
            if (q3.a()) {
                z3 = true;
            } else {
                Class<?>[] clsArr27 = new Class[2];
                clsArr27[0] = Object.class;
                z4 = true;
                clsArr27[1] = cls2;
                cls.getMethod(str2, clsArr27);
                Class<?>[] clsArr1110 = new Class[3];
                clsArr1110[0] = Object.class;
                clsArr1110[1] = cls2;
                clsArr1110[2] = Byte.TYPE;
                cls.getMethod("putByte", clsArr1110);
                Class<?>[] clsArr1111 = new Class[2];
                clsArr1111[0] = Object.class;
                clsArr1111[1] = cls2;
                cls.getMethod("getBoolean", clsArr1111);
                Class<?>[] clsArr1112 = new Class[3];
                clsArr1112[0] = Object.class;
                clsArr1112[1] = cls2;
                clsArr1112[2] = Boolean.TYPE;
                cls.getMethod("putBoolean", clsArr1112);
                Class<?>[] clsArr1113 = new Class[2];
                clsArr1113[0] = Object.class;
                clsArr1113[1] = cls2;
                cls.getMethod("getFloat", clsArr1113);
                Class<?>[] clsArr1114 = new Class[3];
                clsArr1114[0] = Object.class;
                clsArr1114[1] = cls2;
                clsArr1114[2] = Float.TYPE;
                cls.getMethod("putFloat", clsArr1114);
                Class<?>[] clsArr1115 = new Class[2];
                clsArr1115[0] = Object.class;
                z2 = true;
                clsArr1115[1] = cls2;
                cls.getMethod("getDouble", clsArr1115);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                z3 = true;
            }
            g = z3;
            h = h(byte[].class);
            h(boolean[].class);
            j(boolean[].class);
            h(int[].class);
            j(int[].class);
            h(long[].class);
            j(long[].class);
            h(float[].class);
            j(float[].class);
            h(double[].class);
            j(double[].class);
            h(Object[].class);
            j(Object[].class);
            fieldS = s();
            if (fieldS != null) {
                cVar.f9054a.objectFieldOffset(fieldS);
            }
            if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                z2 = false;
            }
            i = z2;
        }
        z3 = false;
        z2 = true;
        g = z3;
        h = h(byte[].class);
        h(boolean[].class);
        j(boolean[].class);
        h(int[].class);
        j(int[].class);
        h(long[].class);
        j(long[].class);
        h(float[].class);
        j(float[].class);
        h(double[].class);
        j(double[].class);
        h(Object[].class);
        j(Object[].class);
        fieldS = s();
        if (fieldS != null) {
            cVar.f9054a.objectFieldOffset(fieldS);
        }
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
            z2 = false;
        }
        i = z2;
    }

    public static byte a(byte[] bArr, long j) {
        return f9053e.a(bArr, h + j);
    }

    public static int b(Object obj, long j) {
        return f9053e.k(obj, j);
    }

    public static <T> T c(Class<T> cls) {
        try {
            return (T) f9049a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static void d(Object obj, long j, double d2) {
        f9053e.c(obj, j, d2);
    }

    public static void e(Object obj, long j, long j2) {
        f9053e.f(obj, j, j2);
    }

    public static void f(Object obj, long j, Object obj2) {
        f9053e.f9054a.putObject(obj, j, obj2);
    }

    public static void g(byte[] bArr, long j, byte b2) {
        f9053e.b(bArr, h + j, b2);
    }

    public static int h(Class<?> cls) {
        if (g) {
            return f9053e.f9054a.arrayBaseOffset(cls);
        }
        return -1;
    }

    public static long i(Object obj, long j) {
        return f9053e.l(obj, j);
    }

    public static int j(Class<?> cls) {
        if (g) {
            return f9053e.f9054a.arrayIndexScale(cls);
        }
        return -1;
    }

    public static Unsafe k() {
        try {
            return (Unsafe) AccessController.doPrivileged(new k7());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void l(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int iB = b(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        f9053e.e(obj, j2, ((255 & b2) << i2) | (iB & (~(255 << i2))));
    }

    public static boolean m(Object obj, long j) {
        return f9053e.h(obj, j);
    }

    public static float n(Object obj, long j) {
        return f9053e.i(obj, j);
    }

    public static void o(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i2 = (((int) j) & 3) << 3;
        f9053e.e(obj, j2, ((255 & b2) << i2) | (b(obj, j2) & (~(255 << i2))));
    }

    public static boolean p(Class<?> cls) {
        if (!q3.a()) {
            return false;
        }
        try {
            Class<?> cls2 = f9050b;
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

    public static double q(Object obj, long j) {
        return f9053e.j(obj, j);
    }

    public static Object r(Object obj, long j) {
        return f9053e.f9054a.getObject(obj, j);
    }

    public static Field s() {
        Field declaredField;
        Field declaredField2;
        if (q3.a()) {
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

    public static byte t(Object obj, long j) {
        return (byte) (b(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3)));
    }

    public static byte u(Object obj, long j) {
        return (byte) (b(obj, (-4) & j) >>> ((int) ((j & 3) << 3)));
    }
}
