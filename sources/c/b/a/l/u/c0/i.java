package c.b.a.l.u.c0;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class i implements c.b.a.l.u.c0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g<a, Object> f2411a = new g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f2412b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<Class<?>, NavigableMap<Integer, Integer>> f2413c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<Class<?>, c.b.a.l.u.c0.a<?>> f2414d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2415e;
    public int f;

    public static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f2416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Class<?> f2418c;

        public a(b bVar) {
            this.f2416a = bVar;
        }

        @Override // c.b.a.l.u.c0.l
        public void a() {
            this.f2416a.c(this);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2417b == aVar.f2417b && this.f2418c == aVar.f2418c;
        }

        public int hashCode() {
            int i = this.f2417b * 31;
            Class<?> cls = this.f2418c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sbJ = c.a.a.a.a.j("Key{size=");
            sbJ.append(this.f2417b);
            sbJ.append("array=");
            sbJ.append(this.f2418c);
            sbJ.append('}');
            return sbJ.toString();
        }
    }

    public static final class b extends c<a> {
        @Override // c.b.a.l.u.c0.c
        public l a() {
            return new a(this);
        }

        public a d(int i, Class<?> cls) {
            a aVarB = b();
            aVarB.f2417b = i;
            aVarB.f2418c = cls;
            return aVarB;
        }
    }

    public i(int i) {
        this.f2415e = i;
    }

    @Override // c.b.a.l.u.c0.b
    public synchronized void a(int i) {
        if (i >= 40) {
            synchronized (this) {
                g(0);
            }
        } else if (i >= 20 || i == 15) {
            g(this.f2415e / 2);
        }
    }

    @Override // c.b.a.l.u.c0.b
    public synchronized void b() {
        g(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.b.a.l.u.c0.b
    public synchronized <T> T c(int i, Class<T> cls) {
        a aVarB;
        aVarB = this.f2412b.b();
        aVarB.f2417b = i;
        aVarB.f2418c = cls;
        return (T) i(aVarB, cls);
    }

    @Override // c.b.a.l.u.c0.b
    public synchronized <T> void d(T t) {
        Class<?> cls = t.getClass();
        c.b.a.l.u.c0.a<T> aVarH = h(cls);
        int iB = aVarH.b(t);
        int iC = aVarH.c() * iB;
        int iIntValue = 1;
        if (iC <= this.f2415e / 2) {
            a aVarD = this.f2412b.d(iB, cls);
            this.f2411a.b(aVarD, t);
            NavigableMap<Integer, Integer> navigableMapJ = j(cls);
            Integer num = (Integer) navigableMapJ.get(Integer.valueOf(aVarD.f2417b));
            Integer numValueOf = Integer.valueOf(aVarD.f2417b);
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapJ.put(numValueOf, Integer.valueOf(iIntValue));
            this.f += iC;
            g(this.f2415e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.b.a.l.u.c0.b
    public synchronized <T> T e(int i, Class<T> cls) {
        a aVarD;
        Integer numCeilingKey = j(cls).ceilingKey(Integer.valueOf(i));
        boolean z = true;
        if (numCeilingKey == null) {
            z = false;
        } else {
            int i2 = this.f;
            if (!(i2 == 0 || this.f2415e / i2 >= 2) && numCeilingKey.intValue() > i * 8) {
                z = false;
            }
        }
        if (z) {
            aVarD = this.f2412b.d(numCeilingKey.intValue(), cls);
        } else {
            a aVarB = this.f2412b.b();
            aVarB.f2417b = i;
            aVarB.f2418c = cls;
            aVarD = aVarB;
        }
        return (T) i(aVarD, cls);
    }

    public final void f(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapJ = j(cls);
        Integer num = (Integer) navigableMapJ.get(Integer.valueOf(i));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
        }
        int iIntValue = num.intValue();
        Integer numValueOf = Integer.valueOf(i);
        if (iIntValue == 1) {
            navigableMapJ.remove(numValueOf);
        } else {
            navigableMapJ.put(numValueOf, Integer.valueOf(num.intValue() - 1));
        }
    }

    public final void g(int i) {
        while (this.f > i) {
            Object objC = this.f2411a.c();
            Objects.requireNonNull(objC, "Argument must not be null");
            c.b.a.l.u.c0.a aVarH = h(objC.getClass());
            this.f -= aVarH.c() * aVarH.b(objC);
            f(aVarH.b(objC), objC.getClass());
            if (Log.isLoggable(aVarH.a(), 2)) {
                String strA = aVarH.a();
                StringBuilder sbJ = c.a.a.a.a.j("evicted: ");
                sbJ.append(aVarH.b(objC));
                Log.v(strA, sbJ.toString());
            }
        }
    }

    public final <T> c.b.a.l.u.c0.a<T> h(Class<T> cls) {
        c.b.a.l.u.c0.a<T> fVar = (c.b.a.l.u.c0.a) this.f2414d.get(cls);
        if (fVar == null) {
            if (cls.equals(int[].class)) {
                fVar = new h();
            } else {
                if (!cls.equals(byte[].class)) {
                    StringBuilder sbJ = c.a.a.a.a.j("No array pool found for: ");
                    sbJ.append(cls.getSimpleName());
                    throw new IllegalArgumentException(sbJ.toString());
                }
                fVar = new f();
            }
            this.f2414d.put(cls, fVar);
        }
        return fVar;
    }

    public final <T> T i(a aVar, Class<T> cls) {
        c.b.a.l.u.c0.a<T> aVarH = h(cls);
        T t = (T) this.f2411a.a(aVar);
        if (t != null) {
            this.f -= aVarH.c() * aVarH.b(t);
            f(aVarH.b(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(aVarH.a(), 2)) {
            String strA = aVarH.a();
            StringBuilder sbJ = c.a.a.a.a.j("Allocated ");
            sbJ.append(aVar.f2417b);
            sbJ.append(" bytes");
            Log.v(strA, sbJ.toString());
        }
        return aVarH.newArray(aVar.f2417b);
    }

    public final NavigableMap<Integer, Integer> j(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f2413c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f2413c.put(cls, treeMap);
        return treeMap;
    }
}
