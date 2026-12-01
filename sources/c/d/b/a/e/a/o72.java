package c.d.b.a.e.a;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class o72 extends p72 {
    public o72(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // c.d.b.a.e.a.p72
    public final byte a(Object obj, long j) {
        return this.f6624a.getByte(obj, j);
    }

    @Override // c.d.b.a.e.a.p72
    public final void b(Object obj, long j, byte b2) {
        this.f6624a.putByte(obj, j, b2);
    }

    @Override // c.d.b.a.e.a.p72
    public final boolean c(Object obj, long j) {
        return this.f6624a.getBoolean(obj, j);
    }

    @Override // c.d.b.a.e.a.p72
    public final void d(Object obj, long j, boolean z) {
        this.f6624a.putBoolean(obj, j, z);
    }

    @Override // c.d.b.a.e.a.p72
    public final float e(Object obj, long j) {
        return this.f6624a.getFloat(obj, j);
    }

    @Override // c.d.b.a.e.a.p72
    public final void f(Object obj, long j, float f) {
        this.f6624a.putFloat(obj, j, f);
    }

    @Override // c.d.b.a.e.a.p72
    public final double g(Object obj, long j) {
        return this.f6624a.getDouble(obj, j);
    }

    @Override // c.d.b.a.e.a.p72
    public final void h(Object obj, long j, double d2) {
        this.f6624a.putDouble(obj, j, d2);
    }

    @Override // c.d.b.a.e.a.p72
    public final boolean i() {
        if (!super.i()) {
            return false;
        }
        try {
            Class<?> cls = this.f6624a.getClass();
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            q72.u(th);
            return false;
        }
    }

    @Override // c.d.b.a.e.a.p72
    public final boolean j() {
        if (!super.j()) {
            return false;
        }
        try {
            Class<?> cls = this.f6624a.getClass();
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getByte", cls2);
            cls.getMethod("putByte", cls2, Byte.TYPE);
            cls.getMethod("getInt", cls2);
            cls.getMethod("putInt", cls2, Integer.TYPE);
            cls.getMethod("getLong", cls2);
            cls.getMethod("putLong", cls2, cls2);
            cls.getMethod("copyMemory", cls2, cls2, cls2);
            cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
            return true;
        } catch (Throwable th) {
            q72.u(th);
            return false;
        }
    }
}
