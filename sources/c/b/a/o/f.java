package c.b.a.o;

import c.b.a.l.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<a<?>> f2836a = new ArrayList();

    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f2837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r<T> f2838b;

        public a(Class<T> cls, r<T> rVar) {
            this.f2837a = cls;
            this.f2838b = rVar;
        }
    }

    public synchronized <Z> r<Z> a(Class<Z> cls) {
        int size = this.f2836a.size();
        for (int i = 0; i < size; i++) {
            a<?> aVar = this.f2836a.get(i);
            if (aVar.f2837a.isAssignableFrom(cls)) {
                return (r<Z>) aVar.f2838b;
            }
        }
        return null;
    }
}
