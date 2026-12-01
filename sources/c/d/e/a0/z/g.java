package c.d.e.a0.z;

import c.d.e.a0.t;
import c.d.e.v;
import c.d.e.x;
import c.d.e.y;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public final class g implements y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.e.a0.g f10542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10543c;

    public final class a<K, V> extends x<Map<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x<K> f10544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x<V> f10545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final t<? extends Map<K, V>> f10546c;

        public a(c.d.e.i iVar, Type type, x<K> xVar, Type type2, x<V> xVar2, t<? extends Map<K, V>> tVar) {
            this.f10544a = new n(iVar, xVar, type);
            this.f10545b = new n(iVar, xVar2, type2);
            this.f10546c = tVar;
        }

        @Override // c.d.e.x
        public Object a(c.d.e.c0.a aVar) throws IOException {
            int i;
            c.d.e.c0.b bVarX = aVar.x();
            if (bVarX == c.d.e.c0.b.NULL) {
                aVar.t();
                return null;
            }
            Map<K, V> mapA = this.f10546c.a();
            if (bVarX == c.d.e.c0.b.BEGIN_ARRAY) {
                aVar.a();
                while (aVar.k()) {
                    aVar.a();
                    K kA = this.f10544a.a(aVar);
                    if (mapA.put(kA, this.f10545b.a(aVar)) != null) {
                        throw new v("duplicate key: " + kA);
                    }
                    aVar.g();
                }
                aVar.g();
            } else {
                aVar.c();
                while (aVar.k()) {
                    Objects.requireNonNull((c.d.e.c0.a.C0104a) c.d.e.a0.q.f10512a);
                    if (aVar instanceof e) {
                        e eVar = (e) aVar;
                        eVar.E(c.d.e.c0.b.NAME);
                        Map.Entry entry = (Map.Entry) ((Iterator) eVar.F()).next();
                        eVar.H(entry.getValue());
                        eVar.H(new c.d.e.s((String) entry.getKey()));
                    } else {
                        int iF = aVar.i;
                        if (iF == 0) {
                            iF = aVar.f();
                        }
                        if (iF == 13) {
                            i = 9;
                        } else if (iF == 12) {
                            i = 8;
                        } else {
                            if (iF != 14) {
                                StringBuilder sbJ = c.a.a.a.a.j("Expected a name but was ");
                                sbJ.append(aVar.x());
                                sbJ.append(aVar.m());
                                throw new IllegalStateException(sbJ.toString());
                            }
                            i = 10;
                        }
                        aVar.i = i;
                    }
                    K kA2 = this.f10544a.a(aVar);
                    if (mapA.put(kA2, this.f10545b.a(aVar)) != null) {
                        throw new v("duplicate key: " + kA2);
                    }
                }
                aVar.h();
            }
            return mapA;
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, Object obj) throws IOException {
            String strK;
            Map map = (Map) obj;
            if (map == null) {
                cVar.k();
                return;
            }
            if (g.this.f10543c) {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i = 0;
                boolean z = false;
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    x<K> xVar = this.f10544a;
                    K key = entry.getKey();
                    Objects.requireNonNull(xVar);
                    try {
                        f fVar = new f();
                        xVar.b(fVar, key);
                        if (!fVar.m.isEmpty()) {
                            throw new IllegalStateException("Expected one JSON element but was " + fVar.m);
                        }
                        c.d.e.n nVar = fVar.o;
                        arrayList.add(nVar);
                        arrayList2.add(entry.getValue());
                        Objects.requireNonNull(nVar);
                        z |= (nVar instanceof c.d.e.k) || (nVar instanceof c.d.e.q);
                    } catch (IOException e2) {
                        throw new c.d.e.o(e2);
                    }
                }
                if (z) {
                    cVar.c();
                    int size = arrayList.size();
                    while (i < size) {
                        cVar.c();
                        o.X.b(cVar, (c.d.e.n) arrayList.get(i));
                        this.f10545b.b(cVar, (V) arrayList2.get(i));
                        cVar.g();
                        i++;
                    }
                    cVar.g();
                    return;
                }
                cVar.d();
                int size2 = arrayList.size();
                while (i < size2) {
                    c.d.e.n nVar2 = (c.d.e.n) arrayList.get(i);
                    Objects.requireNonNull(nVar2);
                    if (nVar2 instanceof c.d.e.s) {
                        c.d.e.s sVarD = nVar2.d();
                        Object obj2 = sVarD.f10624a;
                        if (obj2 instanceof Number) {
                            strK = String.valueOf(sVarD.j());
                        } else if (obj2 instanceof Boolean) {
                            strK = Boolean.toString(sVarD.g());
                        } else {
                            if (!(obj2 instanceof String)) {
                                throw new AssertionError();
                            }
                            strK = sVarD.k();
                        }
                    } else {
                        if (!(nVar2 instanceof c.d.e.p)) {
                            throw new AssertionError();
                        }
                        strK = "null";
                    }
                    cVar.i(strK);
                    this.f10545b.b(cVar, (V) arrayList2.get(i));
                    i++;
                }
            } else {
                cVar.d();
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    cVar.i(String.valueOf(entry2.getKey()));
                    this.f10545b.b(cVar, entry2.getValue());
                }
            }
            cVar.h();
        }
    }

    public g(c.d.e.a0.g gVar, boolean z) {
        this.f10542b = gVar;
        this.f10543c = z;
    }

    @Override // c.d.e.y
    public <T> x<T> a(c.d.e.i iVar, c.d.e.b0.a<T> aVar) {
        Type[] actualTypeArguments;
        Type type = aVar.f10595b;
        if (!Map.class.isAssignableFrom(aVar.f10594a)) {
            return null;
        }
        Class<?> clsE = c.d.e.a0.a.e(type);
        if (type == Properties.class) {
            actualTypeArguments = new Type[]{String.class, String.class};
        } else {
            Type typeF = c.d.e.a0.a.f(type, clsE, Map.class);
            actualTypeArguments = typeF instanceof ParameterizedType ? ((ParameterizedType) typeF).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = actualTypeArguments[0];
        return new a(iVar, actualTypeArguments[0], (type2 == Boolean.TYPE || type2 == Boolean.class) ? o.f : iVar.c(new c.d.e.b0.a<>(type2)), actualTypeArguments[1], iVar.c(new c.d.e.b0.a<>(actualTypeArguments[1])), this.f10542b.a(aVar));
    }
}
