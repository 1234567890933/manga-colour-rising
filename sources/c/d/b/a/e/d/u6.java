package c.d.b.a.e.d;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class u6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f9199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f7<?, ?> f9200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f7<?, ?> f9201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f7<?, ?> f9202d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f9199a = cls;
        f9200b = e(false);
        f9201c = e(true);
        f9202d = new h7();
    }

    public static void A(int i, List<Long> list, x7 x7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g4Var.f8973a.g(i, e4.R(list.get(i2).longValue()));
                i2++;
            }
            return;
        }
        g4Var.f8973a.f(i, 2);
        int iK = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iK += e4.K(list.get(i3).longValue());
        }
        g4Var.f8973a.r(iK);
        while (i2 < list.size()) {
            g4Var.f8973a.m(e4.R(list.get(i2).longValue()));
            i2++;
        }
    }

    public static int B(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (e4.D(i) * size) + C(list);
    }

    public static int C(List<Integer> list) {
        int iL;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof x4) {
            x4 x4Var = (x4) list;
            iL = 0;
            while (i < size) {
                iL += e4.L(x4Var.j(i));
                i++;
            }
        } else {
            iL = 0;
            while (i < size) {
                iL += e4.L(list.get(i).intValue());
                i++;
            }
        }
        return iL;
    }

    public static void D(int i, List<Long> list, x7 x7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g4Var.f8973a.z(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        g4Var.f8973a.f(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).longValue();
            Logger logger = e4.f8931b;
            i3 += 8;
        }
        g4Var.f8973a.r(i3);
        while (i2 < list.size()) {
            g4Var.f8973a.A(list.get(i2).longValue());
            i2++;
        }
    }

    public static int E(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (e4.D(i) * size) + F(list);
    }

    public static int F(List<Integer> list) {
        int iO;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof x4) {
            x4 x4Var = (x4) list;
            iO = 0;
            while (i < size) {
                iO += e4.O(x4Var.j(i));
                i++;
            }
        } else {
            iO = 0;
            while (i < size) {
                iO += e4.O(list.get(i).intValue());
                i++;
            }
        }
        return iO;
    }

    public static void G(int i, List<Long> list, x7 x7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g4Var.f8973a.z(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        g4Var.f8973a.f(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).longValue();
            Logger logger = e4.f8931b;
            i3 += 8;
        }
        g4Var.f8973a.r(i3);
        while (i2 < list.size()) {
            g4Var.f8973a.A(list.get(i2).longValue());
            i2++;
        }
    }

    public static int H(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return e4.S(i) * size;
    }

    public static int I(List<?> list) {
        return list.size() << 2;
    }

    public static void J(int i, List<Integer> list, x7 x7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g4Var.f8973a.s(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        g4Var.f8973a.f(i, 2);
        int iH = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iH += e4.H(list.get(i3).intValue());
        }
        g4Var.f8973a.r(iH);
        while (i2 < list.size()) {
            g4Var.f8973a.e(list.get(i2).intValue());
            i2++;
        }
    }

    public static int K(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return e4.N(i) * size;
    }

    public static int L(List<?> list) {
        return list.size() << 3;
    }

    public static void M(int i, List<Integer> list, x7 x7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g4Var.f8973a.y(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        g4Var.f8973a.f(i, 2);
        int iL = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iL += e4.L(list.get(i3).intValue());
        }
        g4Var.f8973a.r(iL);
        while (i2 < list.size()) {
            g4Var.f8973a.r(list.get(i2).intValue());
            i2++;
        }
    }

    public static void N(int i, List<Integer> list, x7 x7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g4Var.f8973a.y(i, e4.V(list.get(i2).intValue()));
                i2++;
            }
            return;
        }
        g4Var.f8973a.f(i, 2);
        int iO = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iO += e4.O(list.get(i3).intValue());
        }
        g4Var.f8973a.r(iO);
        while (i2 < list.size()) {
            g4Var.f8973a.r(e4.V(list.get(i2).intValue()));
            i2++;
        }
    }

    public static void O(int i, List<Integer> list, x7 x7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g4Var.f8973a.G(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        g4Var.f8973a.f(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).intValue();
            Logger logger = e4.f8931b;
            i3 += 4;
        }
        g4Var.f8973a.r(i3);
        while (i2 < list.size()) {
            g4Var.f8973a.C(list.get(i2).intValue());
            i2++;
        }
    }

    public static void P(int i, List<Integer> list, x7 x7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g4Var.f8973a.G(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        g4Var.f8973a.f(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).intValue();
            Logger logger = e4.f8931b;
            i3 += 4;
        }
        g4Var.f8973a.r(i3);
        while (i2 < list.size()) {
            g4Var.f8973a.C(list.get(i2).intValue());
            i2++;
        }
    }

    public static void Q(int i, List<Integer> list, x7 x7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g4Var.f8973a.s(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        g4Var.f8973a.f(i, 2);
        int iH = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iH += e4.H(list.get(i3).intValue());
        }
        g4Var.f8973a.r(iH);
        while (i2 < list.size()) {
            g4Var.f8973a.e(list.get(i2).intValue());
            i2++;
        }
    }

    public static void R(int i, List<Boolean> list, x7 x7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g4Var.f8973a.l(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        g4Var.f8973a.f(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).booleanValue();
            Logger logger = e4.f8931b;
            i3++;
        }
        g4Var.f8973a.r(i3);
        while (i2 < list.size()) {
            g4Var.f8973a.d(list.get(i2).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static int a(int i, Object obj, s6 s6Var) {
        if (!(obj instanceof j5)) {
            return e4.c((e6) obj, s6Var) + e4.L(i << 3);
        }
        int iL = e4.L(i << 3);
        int iA = ((j5) obj).a();
        return e4.L(iA) + iA + iL;
    }

    public static int b(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iD = e4.D(i) * size;
        if (list instanceof l5) {
            l5 l5Var = (l5) list;
            while (i2 < size) {
                Object objC = l5Var.c(i2);
                iD = (objC instanceof t3 ? e4.p((t3) objC) : e4.q((String) objC)) + iD;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                iD = (obj instanceof t3 ? e4.p((t3) obj) : e4.q((String) obj)) + iD;
                i2++;
            }
        }
        return iD;
    }

    public static int c(int i, List<?> list, s6 s6Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = e4.D(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iD += obj instanceof j5 ? e4.b((j5) obj) : e4.c((e6) obj, s6Var);
        }
        return iD;
    }

    public static int d(List<Long> list) {
        int iF;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof s5) {
            s5 s5Var = (s5) list;
            iF = 0;
            while (i < size) {
                iF += e4.F(s5Var.j(i));
                i++;
            }
        } else {
            iF = 0;
            while (i < size) {
                iF += e4.F(list.get(i).longValue());
                i++;
            }
        }
        return iF;
    }

    public static f7<?, ?> e(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (f7) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void f(int i, List<String> list, x7 x7Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        int i2 = 0;
        if (!(list instanceof l5)) {
            while (i2 < list.size()) {
                g4Var.f8973a.k(i, list.get(i2));
                i2++;
            }
            return;
        }
        l5 l5Var = (l5) list;
        while (i2 < list.size()) {
            Object objC = l5Var.c(i2);
            if (objC instanceof String) {
                g4Var.f8973a.k(i, (String) objC);
            } else {
                g4Var.f8973a.h(i, (t3) objC);
            }
            i2++;
        }
    }

    public static void g(int i, List<?> list, x7 x7Var, s6 s6Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        for (int i2 = 0; i2 < list.size(); i2++) {
            g4Var.f8973a.j(i, (e6) list.get(i2), s6Var);
        }
    }

    public static void h(int i, List<Double> list, x7 x7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                e4 e4Var = g4Var.f8973a;
                double dDoubleValue = list.get(i2).doubleValue();
                Objects.requireNonNull(e4Var);
                e4Var.z(i, Double.doubleToRawLongBits(dDoubleValue));
                i2++;
            }
            return;
        }
        g4Var.f8973a.f(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).doubleValue();
            Logger logger = e4.f8931b;
            i3 += 8;
        }
        g4Var.f8973a.r(i3);
        while (i2 < list.size()) {
            e4 e4Var2 = g4Var.f8973a;
            double dDoubleValue2 = list.get(i2).doubleValue();
            Objects.requireNonNull(e4Var2);
            e4Var2.A(Double.doubleToRawLongBits(dDoubleValue2));
            i2++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static <T, FT extends p4<FT>> void i(j4<FT> j4Var, T t, T t2) {
        n4<T> n4VarB = j4Var.b(t2);
        if (n4VarB.f9078a.isEmpty()) {
            return;
        }
        n4<T> n4VarF = j4Var.f(t);
        Objects.requireNonNull(n4VarF);
        for (int i = 0; i < n4VarB.f9078a.e(); i++) {
            n4VarF.j(n4VarB.f9078a.d(i));
        }
        Iterator<T> it = n4VarB.f9078a.g().iterator();
        while (it.hasNext()) {
            n4VarF.j((Map.Entry) it.next());
        }
    }

    public static boolean j(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int k(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (e4.D(i) * list.size()) + d(list);
    }

    public static int l(int i, List<t3> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = e4.D(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            iD += e4.p(list.get(i2));
        }
        return iD;
    }

    public static int m(int i, List<e6> list, s6 s6Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iX = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iX += e4.x(i, list.get(i2), s6Var);
        }
        return iX;
    }

    public static int n(List<Long> list) {
        int iF;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof s5) {
            s5 s5Var = (s5) list;
            iF = 0;
            while (i < size) {
                iF += e4.F(s5Var.j(i));
                i++;
            }
        } else {
            iF = 0;
            while (i < size) {
                iF += e4.F(list.get(i).longValue());
                i++;
            }
        }
        return iF;
    }

    public static void o(int i, List<t3> list, x7 x7Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        for (int i2 = 0; i2 < list.size(); i2++) {
            g4Var.f8973a.h(i, list.get(i2));
        }
    }

    public static void p(int i, List<?> list, x7 x7Var, s6 s6Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        for (int i2 = 0; i2 < list.size(); i2++) {
            g4Var.e(i, list.get(i2), s6Var);
        }
    }

    public static void q(int i, List<Float> list, x7 x7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                e4 e4Var = g4Var.f8973a;
                float fFloatValue = list.get(i2).floatValue();
                Objects.requireNonNull(e4Var);
                e4Var.G(i, Float.floatToRawIntBits(fFloatValue));
                i2++;
            }
            return;
        }
        g4Var.f8973a.f(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).floatValue();
            Logger logger = e4.f8931b;
            i3 += 4;
        }
        g4Var.f8973a.r(i3);
        while (i2 < list.size()) {
            e4 e4Var2 = g4Var.f8973a;
            float fFloatValue2 = list.get(i2).floatValue();
            Objects.requireNonNull(e4Var2);
            e4Var2.C(Float.floatToRawIntBits(fFloatValue2));
            i2++;
        }
    }

    public static int r(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (e4.D(i) * size) + n(list);
    }

    public static int s(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (e4.D(i) * size) + t(list);
    }

    public static int t(List<Long> list) {
        int iK;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof s5) {
            s5 s5Var = (s5) list;
            iK = 0;
            while (i < size) {
                iK += e4.K(s5Var.j(i));
                i++;
            }
        } else {
            iK = 0;
            while (i < size) {
                iK += e4.K(list.get(i).longValue());
                i++;
            }
        }
        return iK;
    }

    public static void u(int i, List<Long> list, x7 x7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g4Var.f8973a.g(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        g4Var.f8973a.f(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += e4.F(list.get(i3).longValue());
        }
        g4Var.f8973a.r(iF);
        while (i2 < list.size()) {
            g4Var.f8973a.m(list.get(i2).longValue());
            i2++;
        }
    }

    public static int v(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (e4.D(i) * size) + w(list);
    }

    public static int w(List<Integer> list) {
        int iH;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof x4) {
            x4 x4Var = (x4) list;
            iH = 0;
            while (i < size) {
                iH += e4.H(x4Var.j(i));
                i++;
            }
        } else {
            iH = 0;
            while (i < size) {
                iH += e4.H(list.get(i).intValue());
                i++;
            }
        }
        return iH;
    }

    public static void x(int i, List<Long> list, x7 x7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4 g4Var = (g4) x7Var;
        Objects.requireNonNull(g4Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g4Var.f8973a.g(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        g4Var.f8973a.f(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += e4.F(list.get(i3).longValue());
        }
        g4Var.f8973a.r(iF);
        while (i2 < list.size()) {
            g4Var.f8973a.m(list.get(i2).longValue());
            i2++;
        }
    }

    public static int y(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (e4.D(i) * size) + z(list);
    }

    public static int z(List<Integer> list) {
        int iH;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof x4) {
            x4 x4Var = (x4) list;
            iH = 0;
            while (i < size) {
                iH += e4.H(x4Var.j(i));
                i++;
            }
        } else {
            iH = 0;
            while (i < size) {
                iH += e4.H(list.get(i).intValue());
                i++;
            }
        }
        return iH;
    }
}
