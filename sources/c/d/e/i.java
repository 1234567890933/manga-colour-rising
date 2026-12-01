package c.d.e;

import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static final c.d.e.b0.a<?> i = new c.d.e.b0.a<>(Object.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadLocal<Map<c.d.e.b0.a<?>, a<?>>> f10615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<c.d.e.b0.a<?>, x<?>> f10616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.d.e.a0.g f10617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.d.e.a0.z.d f10618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<y> f10619e;
    public final boolean f;
    public final List<y> g;
    public final List<y> h;

    public static class a<T> extends x<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public x<T> f10620a;

        @Override // c.d.e.x
        public T a(c.d.e.c0.a aVar) {
            x<T> xVar = this.f10620a;
            if (xVar != null) {
                return xVar.a(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, T t) {
            x<T> xVar = this.f10620a;
            if (xVar == null) {
                throw new IllegalStateException();
            }
            xVar.b(cVar, t);
        }
    }

    public i() {
        c.d.e.a0.o oVar = c.d.e.a0.o.f10503d;
        c cVar = c.f10597b;
        Map mapEmptyMap = Collections.emptyMap();
        List<y> listEmptyList = Collections.emptyList();
        List<y> listEmptyList2 = Collections.emptyList();
        List listEmptyList3 = Collections.emptyList();
        this.f10615a = new ThreadLocal<>();
        this.f10616b = new ConcurrentHashMap();
        c.d.e.a0.g gVar = new c.d.e.a0.g(mapEmptyMap);
        this.f10617c = gVar;
        this.f = true;
        this.g = listEmptyList;
        this.h = listEmptyList2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c.d.e.a0.z.o.Y);
        arrayList.add(c.d.e.a0.z.h.f10548b);
        arrayList.add(oVar);
        arrayList.addAll(listEmptyList3);
        arrayList.add(c.d.e.a0.z.o.D);
        arrayList.add(c.d.e.a0.z.o.m);
        arrayList.add(c.d.e.a0.z.o.g);
        arrayList.add(c.d.e.a0.z.o.i);
        arrayList.add(c.d.e.a0.z.o.k);
        x<Number> xVar = c.d.e.a0.z.o.t;
        arrayList.add(new c.d.e.a0.z.q(Long.TYPE, Long.class, xVar));
        arrayList.add(new c.d.e.a0.z.q(Double.TYPE, Double.class, new e(this)));
        arrayList.add(new c.d.e.a0.z.q(Float.TYPE, Float.class, new f(this)));
        arrayList.add(c.d.e.a0.z.o.x);
        arrayList.add(c.d.e.a0.z.o.o);
        arrayList.add(c.d.e.a0.z.o.q);
        arrayList.add(new c.d.e.a0.z.p(AtomicLong.class, new w(new g(xVar))));
        arrayList.add(new c.d.e.a0.z.p(AtomicLongArray.class, new w(new h(xVar))));
        arrayList.add(c.d.e.a0.z.o.s);
        arrayList.add(c.d.e.a0.z.o.z);
        arrayList.add(c.d.e.a0.z.o.F);
        arrayList.add(c.d.e.a0.z.o.H);
        arrayList.add(new c.d.e.a0.z.p(BigDecimal.class, c.d.e.a0.z.o.B));
        arrayList.add(new c.d.e.a0.z.p(BigInteger.class, c.d.e.a0.z.o.C));
        arrayList.add(c.d.e.a0.z.o.J);
        arrayList.add(c.d.e.a0.z.o.L);
        arrayList.add(c.d.e.a0.z.o.P);
        arrayList.add(c.d.e.a0.z.o.R);
        arrayList.add(c.d.e.a0.z.o.W);
        arrayList.add(c.d.e.a0.z.o.N);
        arrayList.add(c.d.e.a0.z.o.f10576d);
        arrayList.add(c.d.e.a0.z.c.f10539b);
        arrayList.add(c.d.e.a0.z.o.U);
        arrayList.add(c.d.e.a0.z.l.f10563b);
        arrayList.add(c.d.e.a0.z.k.f10561b);
        arrayList.add(c.d.e.a0.z.o.S);
        arrayList.add(c.d.e.a0.z.a.f10533c);
        arrayList.add(c.d.e.a0.z.o.f10574b);
        arrayList.add(new c.d.e.a0.z.b(gVar));
        arrayList.add(new c.d.e.a0.z.g(gVar, false));
        c.d.e.a0.z.d dVar = new c.d.e.a0.z.d(gVar);
        this.f10618d = dVar;
        arrayList.add(dVar);
        arrayList.add(c.d.e.a0.z.o.Z);
        arrayList.add(new c.d.e.a0.z.j(gVar, cVar, oVar, dVar));
        this.f10619e = Collections.unmodifiableList(arrayList);
    }

    public static void a(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            throw new IllegalArgumentException(d2 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public <T> T b(String str, Type type) {
        T tA = null;
        if (str == null) {
            return null;
        }
        c.d.e.c0.a aVar = new c.d.e.c0.a(new StringReader(str));
        aVar.f10602c = false;
        boolean z = true;
        aVar.f10602c = true;
        try {
            try {
                try {
                    aVar.x();
                    try {
                        tA = c(new c.d.e.b0.a<>(type)).a(aVar);
                    } catch (EOFException e2) {
                        e = e2;
                        z = false;
                        if (!z) {
                            throw new v(e);
                        }
                    }
                } catch (Throwable th) {
                    aVar.f10602c = false;
                    throw th;
                }
            } catch (EOFException e3) {
                e = e3;
            }
            aVar.f10602c = false;
            if (tA != null) {
                try {
                    if (aVar.x() != c.d.e.c0.b.END_DOCUMENT) {
                        throw new o("JSON document was not fully consumed.");
                    }
                } catch (c.d.e.c0.d e4) {
                    throw new v(e4);
                } catch (IOException e5) {
                    throw new o(e5);
                }
            }
            return tA;
        } catch (IOException e6) {
            throw new v(e6);
        } catch (AssertionError e7) {
            AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e7.getMessage());
            assertionError.initCause(e7);
            throw assertionError;
        } catch (IllegalStateException e8) {
            throw new v(e8);
        }
    }

    public <T> x<T> c(c.d.e.b0.a<T> aVar) {
        x<T> xVar = (x) this.f10616b.get(aVar);
        if (xVar != null) {
            return xVar;
        }
        Map<c.d.e.b0.a<?>, a<?>> map = this.f10615a.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.f10615a.set(map);
            z = true;
        }
        a<?> aVar2 = map.get(aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            a<?> aVar3 = new a<>();
            map.put(aVar, aVar3);
            Iterator<y> it = this.f10619e.iterator();
            while (it.hasNext()) {
                x<T> xVarA = it.next().a(this, aVar);
                if (xVarA != null) {
                    if (aVar3.f10620a != null) {
                        throw new AssertionError();
                    }
                    aVar3.f10620a = xVarA;
                    this.f10616b.put(aVar, xVarA);
                    map.remove(aVar);
                    if (z) {
                        this.f10615a.remove();
                    }
                    return xVarA;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.6) cannot handle " + aVar);
        } catch (Throwable th) {
            map.remove(aVar);
            if (z) {
                this.f10615a.remove();
            }
            throw th;
        }
    }

    public <T> x<T> d(y yVar, c.d.e.b0.a<T> aVar) {
        if (!this.f10619e.contains(yVar)) {
            yVar = this.f10618d;
        }
        boolean z = false;
        for (y yVar2 : this.f10619e) {
            if (z) {
                x<T> xVarA = yVar2.a(this, aVar);
                if (xVarA != null) {
                    return xVarA;
                }
            } else if (yVar2 == yVar) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public c.d.e.c0.c e(Writer writer) {
        c.d.e.c0.c cVar = new c.d.e.c0.c(writer);
        cVar.j = false;
        return cVar;
    }

    public String f(Object obj) {
        if (obj == null) {
            n nVar = p.f10622a;
            StringWriter stringWriter = new StringWriter();
            try {
                g(nVar, e(stringWriter));
                return stringWriter.toString();
            } catch (IOException e2) {
                throw new o(e2);
            }
        }
        Type type = obj.getClass();
        StringWriter stringWriter2 = new StringWriter();
        try {
            h(obj, type, e(stringWriter2));
            return stringWriter2.toString();
        } catch (IOException e3) {
            throw new o(e3);
        }
    }

    public void g(n nVar, c.d.e.c0.c cVar) {
        boolean z = cVar.g;
        cVar.g = true;
        boolean z2 = cVar.h;
        cVar.h = this.f;
        boolean z3 = cVar.j;
        cVar.j = false;
        try {
            try {
                c.d.e.a0.z.o.X.b(cVar, nVar);
                cVar.g = z;
                cVar.h = z2;
                cVar.j = z3;
            } catch (IOException e2) {
                throw new o(e2);
            } catch (AssertionError e3) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e3.getMessage());
                assertionError.initCause(e3);
                throw assertionError;
            }
        } catch (Throwable th) {
            cVar.g = z;
            cVar.h = z2;
            cVar.j = z3;
            throw th;
        }
    }

    public void h(Object obj, Type type, c.d.e.c0.c cVar) {
        x xVarC = c(new c.d.e.b0.a(type));
        boolean z = cVar.g;
        cVar.g = true;
        boolean z2 = cVar.h;
        cVar.h = this.f;
        boolean z3 = cVar.j;
        cVar.j = false;
        try {
            try {
                try {
                    xVarC.b(cVar, obj);
                    cVar.g = z;
                    cVar.h = z2;
                    cVar.j = z3;
                } catch (IOException e2) {
                    throw new o(e2);
                }
            } catch (AssertionError e3) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e3.getMessage());
                assertionError.initCause(e3);
                throw assertionError;
            }
        } catch (Throwable th) {
            cVar.g = z;
            cVar.h = z2;
            cVar.j = z3;
            throw th;
        }
    }

    public String toString() {
        return "{serializeNulls:false,factories:" + this.f10619e + ",instanceCreators:" + this.f10617c + "}";
    }
}
