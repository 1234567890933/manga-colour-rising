package c.d.e.a0;

import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static void a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            StringBuilder sbJ = c.a.a.a.a.j("Interface can't be instantiated! Interface name: ");
            sbJ.append(cls.getName());
            throw new UnsupportedOperationException(sbJ.toString());
        }
        if (Modifier.isAbstract(modifiers)) {
            StringBuilder sbJ2 = c.a.a.a.a.j("Abstract class can't be instantiated! Class name: ");
            sbJ2.append(cls.getName());
            throw new UnsupportedOperationException(sbJ2.toString());
        }
    }

    public abstract <T> T b(Class<T> cls);
}
