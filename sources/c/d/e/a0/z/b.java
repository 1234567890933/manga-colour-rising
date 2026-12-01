package c.d.e.a0.z;

import c.d.e.a0.t;
import c.d.e.x;
import c.d.e.y;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.e.a0.g f10536b;

    public static final class a<E> extends x<Collection<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x<E> f10537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t<? extends Collection<E>> f10538b;

        public a(c.d.e.i iVar, Type type, x<E> xVar, t<? extends Collection<E>> tVar) {
            this.f10537a = new n(iVar, xVar, type);
            this.f10538b = tVar;
        }

        @Override // c.d.e.x
        public Object a(c.d.e.c0.a aVar) {
            if (aVar.x() == c.d.e.c0.b.NULL) {
                aVar.t();
                return null;
            }
            Collection<E> collectionA = this.f10538b.a();
            aVar.a();
            while (aVar.k()) {
                collectionA.add(this.f10537a.a(aVar));
            }
            aVar.g();
            return collectionA;
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Object obj) throws IOException {
            Collection collection = (Collection) obj;
            if (collection == null) {
                cVar.k();
                return;
            }
            cVar.c();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f10537a.b(cVar, it.next());
            }
            cVar.g();
        }
    }

    public b(c.d.e.a0.g gVar) {
        this.f10536b = gVar;
    }

    @Override // c.d.e.y
    public <T> x<T> a(c.d.e.i iVar, c.d.e.b0.a<T> aVar) {
        Type type = aVar.f10595b;
        Class<? super T> cls = aVar.f10594a;
        if (!Collection.class.isAssignableFrom(cls)) {
            return null;
        }
        Type typeF = c.d.e.a0.a.f(type, cls, Collection.class);
        if (typeF instanceof WildcardType) {
            typeF = ((WildcardType) typeF).getUpperBounds()[0];
        }
        Type type2 = typeF instanceof ParameterizedType ? ((ParameterizedType) typeF).getActualTypeArguments()[0] : Object.class;
        return new a(iVar, type2, iVar.c(new c.d.e.b0.a<>(type2)), this.f10536b.a(aVar));
    }
}
