package c.b.a.l.v;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f2619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f2620b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<Class<?>, C0066a<?>> f2621a = new HashMap();

        /* JADX INFO: renamed from: c.b.a.l.v.p$a$a, reason: collision with other inner class name */
        public static class C0066a<Model> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final List<n<Model, ?>> f2622a;

            public C0066a(List<n<Model, ?>> list) {
                this.f2622a = list;
            }
        }
    }

    public p(b.i.i.c<List<Throwable>> cVar) {
        r rVar = new r(cVar);
        this.f2620b = new a();
        this.f2619a = rVar;
    }
}
