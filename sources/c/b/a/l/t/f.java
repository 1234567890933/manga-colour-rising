package c.b.a.l.t;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e.a<?> f2357b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, e.a<?>> f2358a = new HashMap();

    public class a implements e.a<Object> {
        @Override // c.b.a.l.t.e.a
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // c.b.a.l.t.e.a
        public e<Object> b(Object obj) {
            return new b(obj);
        }
    }

    public static final class b implements e<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f2359a;

        public b(Object obj) {
            this.f2359a = obj;
        }

        @Override // c.b.a.l.t.e
        public Object a() {
            return this.f2359a;
        }

        @Override // c.b.a.l.t.e
        public void b() {
        }
    }
}
