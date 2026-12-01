package c.d.e.a0.z;

import c.d.e.x;
import c.d.e.y;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a<E> extends x<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f10533c = new C0101a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<E> f10534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x<E> f10535b;

    /* JADX INFO: renamed from: c.d.e.a0.z.a$a, reason: collision with other inner class name */
    public class C0101a implements y {
        @Override // c.d.e.y
        public <T> x<T> a(c.d.e.i iVar, c.d.e.b0.a<T> aVar) {
            Type type = aVar.f10595b;
            boolean z = type instanceof GenericArrayType;
            if (!z && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type genericComponentType = z ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
            return new a(iVar, iVar.c(new c.d.e.b0.a<>(genericComponentType)), c.d.e.a0.a.e(genericComponentType));
        }
    }

    public a(c.d.e.i iVar, x<E> xVar, Class<E> cls) {
        this.f10535b = new n(iVar, xVar, cls);
        this.f10534a = cls;
    }

    @Override // c.d.e.x
    public Object a(c.d.e.c0.a aVar) {
        if (aVar.x() == c.d.e.c0.b.NULL) {
            aVar.t();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.k()) {
            arrayList.add(this.f10535b.a(aVar));
        }
        aVar.g();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.f10534a, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }

    @Override // c.d.e.x
    public void b(c.d.e.c0.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.k();
            return;
        }
        cVar.c();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f10535b.b(cVar, (E) Array.get(obj, i));
        }
        cVar.g();
    }
}
