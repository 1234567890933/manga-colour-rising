package c.d.e.a0.a0;

import c.d.e.o;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Class f10489d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Field f10491c;

    public c() {
        Object obj;
        Field declaredField = null;
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f10489d = cls;
            Field declaredField2 = cls.getDeclaredField("theUnsafe");
            declaredField2.setAccessible(true);
            obj = declaredField2.get(null);
        } catch (Exception unused) {
            obj = null;
        }
        this.f10490b = obj;
        try {
            declaredField = AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused2) {
        }
        this.f10491c = declaredField;
    }

    @Override // c.d.e.a0.a0.b
    public void a(AccessibleObject accessibleObject) {
        boolean z = false;
        if (this.f10490b != null && this.f10491c != null) {
            try {
                f10489d.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f10490b, accessibleObject, Long.valueOf(((Long) f10489d.getMethod("objectFieldOffset", Field.class).invoke(this.f10490b, this.f10491c)).longValue()), Boolean.TRUE);
                z = true;
            } catch (Exception unused) {
            }
        }
        if (z) {
            return;
        }
        try {
            accessibleObject.setAccessible(true);
        } catch (SecurityException e2) {
            throw new o("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e2);
        }
    }
}
