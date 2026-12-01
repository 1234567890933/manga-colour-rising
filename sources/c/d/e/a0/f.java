package c.d.e.a0;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
public class f<T> implements t<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f10492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f10493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Type f10494c;

    public f(g gVar, Class cls, Type type) {
        y xVar;
        this.f10493b = cls;
        this.f10494c = type;
        try {
            Class<?> cls2 = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls2.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            xVar = new u(cls2.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    xVar = new v(declaredMethod2, iIntValue);
                } catch (Exception unused2) {
                    Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod3.setAccessible(true);
                    xVar = new w(declaredMethod3);
                }
            } catch (Exception unused3) {
                xVar = new x();
            }
        }
        this.f10492a = xVar;
    }

    @Override // c.d.e.a0.t
    public T a() {
        try {
            return (T) this.f10492a.b(this.f10493b);
        } catch (Exception e2) {
            StringBuilder sbJ = c.a.a.a.a.j("Unable to invoke no-args constructor for ");
            sbJ.append(this.f10494c);
            sbJ.append(". Registering an InstanceCreator with Gson for this type may fix this problem.");
            throw new RuntimeException(sbJ.toString(), e2);
        }
    }
}
