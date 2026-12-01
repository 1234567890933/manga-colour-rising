package b.m.b;

/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b.f.h<ClassLoader, b.f.h<String, Class<?>>> f1832a = new b.f.h<>();

    public static Class<?> b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        b.f.h<ClassLoader, b.f.h<String, Class<?>>> hVar = f1832a;
        b.f.h<String, Class<?>> orDefault = hVar.getOrDefault(classLoader, null);
        if (orDefault == null) {
            orDefault = new b.f.h<>();
            hVar.put(classLoader, orDefault);
        }
        Class<?> orDefault2 = orDefault.getOrDefault(str, null);
        if (orDefault2 != null) {
            return orDefault2;
        }
        Class<?> cls = Class.forName(str, false, classLoader);
        orDefault.put(str, cls);
        return cls;
    }

    public static Class<? extends m> c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e2) {
            throw new m.c(c.a.a.a.a.e("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e2);
        } catch (ClassNotFoundException e3) {
            throw new m.c(c.a.a.a.a.e("Unable to instantiate fragment ", str, ": make sure class name exists"), e3);
        }
    }

    public m a(ClassLoader classLoader, String str) {
        throw null;
    }
}
