package c.b.a.l.w.h;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<a<?, ?>> f2795a = new ArrayList();

    public static final class a<Z, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<Z> f2796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<R> f2797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final e<Z, R> f2798c;

        public a(Class<Z> cls, Class<R> cls2, e<Z, R> eVar) {
            this.f2796a = cls;
            this.f2797b = cls2;
            this.f2798c = eVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f2796a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f2797b);
        }
    }

    public synchronized <Z, R> List<Class<R>> a(Class<Z> cls, Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        Iterator<a<?, ?>> it = this.f2795a.iterator();
        while (it.hasNext()) {
            if (it.next().a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }
}
