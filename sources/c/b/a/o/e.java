package c.b.a.o;

import c.b.a.l.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f2831a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, List<a<?, ?>>> f2832b = new HashMap();

    public static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f2833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<R> f2834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final q<T, R> f2835c;

        public a(Class<T> cls, Class<R> cls2, q<T, R> qVar) {
            this.f2833a = cls;
            this.f2834b = cls2;
            this.f2835c = qVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f2833a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f2834b);
        }
    }

    public final synchronized List<a<?, ?>> a(String str) {
        List<a<?, ?>> arrayList;
        if (!this.f2831a.contains(str)) {
            this.f2831a.add(str);
        }
        arrayList = this.f2832b.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f2832b.put(str, arrayList);
        }
        return arrayList;
    }

    public synchronized <T, R> List<Class<R>> b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f2831a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f2832b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f2834b)) {
                        arrayList.add(aVar.f2834b);
                    }
                }
            }
        }
        return arrayList;
    }
}
