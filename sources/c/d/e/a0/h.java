package c.d.e.a0;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
public class h<T> implements t<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Constructor f10501a;

    public h(g gVar, Constructor constructor) {
        this.f10501a = constructor;
    }

    @Override // c.d.e.a0.t
    public T a() {
        try {
            return (T) this.f10501a.newInstance(null);
        } catch (IllegalAccessException e2) {
            throw new AssertionError(e2);
        } catch (InstantiationException e3) {
            StringBuilder sbJ = c.a.a.a.a.j("Failed to invoke ");
            sbJ.append(this.f10501a);
            sbJ.append(" with no args");
            throw new RuntimeException(sbJ.toString(), e3);
        } catch (InvocationTargetException e4) {
            StringBuilder sbJ2 = c.a.a.a.a.j("Failed to invoke ");
            sbJ2.append(this.f10501a);
            sbJ2.append(" with no args");
            throw new RuntimeException(sbJ2.toString(), e4.getTargetException());
        }
    }
}
