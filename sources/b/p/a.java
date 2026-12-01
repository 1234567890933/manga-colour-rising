package b.p;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f1867c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, C0038a> f1868a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, Boolean> f1869b = new HashMap();

    /* JADX INFO: renamed from: b.p.a$a, reason: collision with other inner class name */
    public static class C0038a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<d.a, List<b>> f1870a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<b, d.a> f1871b;

        public C0038a(Map<b, d.a> map) {
            this.f1871b = map;
            for (Map.Entry<b, d.a> entry : map.entrySet()) {
                d.a value = entry.getValue();
                List<b> arrayList = this.f1870a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f1870a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        public static void a(List<b> list, g gVar, d.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    b bVar = list.get(size);
                    Objects.requireNonNull(bVar);
                    try {
                        int i = bVar.f1872a;
                        if (i == 0) {
                            bVar.f1873b.invoke(obj, new Object[0]);
                        } else if (i == 1) {
                            bVar.f1873b.invoke(obj, gVar);
                        } else if (i == 2) {
                            bVar.f1873b.invoke(obj, gVar, aVar);
                        }
                    } catch (IllegalAccessException e2) {
                        throw new RuntimeException(e2);
                    } catch (InvocationTargetException e3) {
                        throw new RuntimeException("Failed to call observer method", e3.getCause());
                    }
                }
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f1873b;

        public b(int i, Method method) {
            this.f1872a = i;
            this.f1873b = method;
            method.setAccessible(true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f1872a == bVar.f1872a && this.f1873b.getName().equals(bVar.f1873b.getName());
        }

        public int hashCode() {
            return this.f1873b.getName().hashCode() + (this.f1872a * 31);
        }
    }

    public final C0038a a(Class<?> cls, Method[] methodArr) {
        int i;
        C0038a c0038aB;
        Class<?> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (c0038aB = b(superclass)) != null) {
            map.putAll(c0038aB.f1871b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, d.a> entry : b(cls2).f1871b.entrySet()) {
                c(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e2) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            o oVar = (o) method.getAnnotation(o.class);
            if (oVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!parameterTypes[0].isAssignableFrom(g.class)) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                d.a aVarValue = oVar.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(d.a.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != d.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                c(map, new b(i, method), aVarValue, cls);
                z = true;
            }
        }
        C0038a c0038a = new C0038a(map);
        this.f1868a.put(cls, c0038a);
        this.f1869b.put(cls, Boolean.valueOf(z));
        return c0038a;
    }

    public C0038a b(Class<?> cls) {
        C0038a c0038a = this.f1868a.get(cls);
        return c0038a != null ? c0038a : a(cls, null);
    }

    public final void c(Map<b, d.a> map, b bVar, d.a aVar, Class<?> cls) {
        d.a aVar2 = map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        Method method = bVar.f1873b;
        StringBuilder sbJ = c.a.a.a.a.j("Method ");
        sbJ.append(method.getName());
        sbJ.append(" in ");
        sbJ.append(cls.getName());
        sbJ.append(" already declared with different @OnLifecycleEvent value: previous value ");
        sbJ.append(aVar2);
        sbJ.append(", new value ");
        sbJ.append(aVar);
        throw new IllegalArgumentException(sbJ.toString());
    }
}
