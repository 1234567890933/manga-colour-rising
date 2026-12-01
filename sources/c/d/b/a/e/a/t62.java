package c.d.b.a.e.a;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class t62 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f7418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f72<?, ?> f7419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f72<?, ?> f7420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f72<?, ?> f7421d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f7418a = cls;
        f7419b = v(false);
        f7420c = v(true);
        f7421d = new h72();
    }

    public static int A(List<Long> list) {
        int iV;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof r52) {
            r52 r52Var = (r52) list;
            iV = 0;
            while (i < size) {
                long j = r52Var.j(i);
                iV += f42.v((j >> 63) ^ (j + j));
                i++;
            }
        } else {
            iV = 0;
            while (i < size) {
                long jLongValue = list.get(i).longValue();
                iV += f42.v((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
        }
        return iV;
    }

    public static int B(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (f42.s(i) * size) + A(list);
    }

    public static int C(List<Integer> list) {
        int iT;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y42) {
            y42 y42Var = (y42) list;
            iT = 0;
            while (i < size) {
                iT += f42.t(y42Var.j(i));
                i++;
            }
        } else {
            iT = 0;
            while (i < size) {
                iT += f42.t(list.get(i).intValue());
                i++;
            }
        }
        return iT;
    }

    public static int D(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (f42.s(i) * size) + C(list);
    }

    public static int E(List<Integer> list) {
        int iT;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y42) {
            y42 y42Var = (y42) list;
            iT = 0;
            while (i < size) {
                iT += f42.t(y42Var.j(i));
                i++;
            }
        } else {
            iT = 0;
            while (i < size) {
                iT += f42.t(list.get(i).intValue());
                i++;
            }
        }
        return iT;
    }

    public static int F(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (f42.s(i) * size) + E(list);
    }

    public static int G(List<Integer> list) {
        int iU;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y42) {
            y42 y42Var = (y42) list;
            iU = 0;
            while (i < size) {
                iU += f42.u(y42Var.j(i));
                i++;
            }
        } else {
            iU = 0;
            while (i < size) {
                iU += f42.u(list.get(i).intValue());
                i++;
            }
        }
        return iU;
    }

    public static int H(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (f42.s(i) * size) + G(list);
    }

    public static int I(List<Integer> list) {
        int iU;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y42) {
            y42 y42Var = (y42) list;
            iU = 0;
            while (i < size) {
                int iJ = y42Var.j(i);
                iU += f42.u((iJ >> 31) ^ (iJ + iJ));
                i++;
            }
        } else {
            iU = 0;
            while (i < size) {
                int iIntValue = list.get(i).intValue();
                iU += f42.u((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
        }
        return iU;
    }

    public static int J(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (f42.s(i) * size) + I(list);
    }

    public static int K(List<?> list) {
        return list.size() * 4;
    }

    public static int L(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (f42.u(i << 3) + 4) * size;
    }

    public static int M(List<?> list) {
        return list.size() * 8;
    }

    public static int N(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (f42.u(i << 3) + 8) * size;
    }

    public static int O(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (f42.u(i << 3) + 1) * size;
    }

    public static int P(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iS = f42.s(i) * size;
        if (list instanceof n52) {
            n52 n52Var = (n52) list;
            while (i2 < size) {
                Object objE0 = n52Var.e0(i2);
                iS = (objE0 instanceof x32 ? f42.a((x32) objE0) : f42.w((String) objE0)) + iS;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                iS = (obj instanceof x32 ? f42.a((x32) obj) : f42.w((String) obj)) + iS;
                i2++;
            }
        }
        return iS;
    }

    public static int Q(int i, Object obj, r62 r62Var) {
        if (!(obj instanceof l52)) {
            return f42.b((b62) obj, r62Var) + f42.u(i << 3);
        }
        int iU = f42.u(i << 3);
        int iA = ((l52) obj).a();
        return f42.u(iA) + iA + iU;
    }

    public static int R(int i, List<?> list, r62 r62Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS = f42.s(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof l52) {
                int iA = ((l52) obj).a();
                iS += f42.u(iA) + iA;
            } else {
                iS = f42.b((b62) obj, r62Var) + iS;
            }
        }
        return iS;
    }

    public static int S(int i, List<x32> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS = f42.s(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            iS += f42.a(list.get(i2));
        }
        return iS;
    }

    public static int T(int i, List<b62> list, r62 r62Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iC += f42.c(i, list.get(i2), r62Var);
        }
        return iC;
    }

    public static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static <UT, UB> UB b(int i, List<Integer> list, a52 a52Var, UB ub, f72<UT, UB> f72Var) {
        if (a52Var == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (a52Var.b(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    if (ub == null) {
                        ub = f72Var.g();
                    }
                    f72Var.b(ub, i, iIntValue);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
                return ub;
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!a52Var.b(iIntValue2)) {
                    if (ub == null) {
                        ub = f72Var.g();
                    }
                    f72Var.b(ub, i, iIntValue2);
                    it.remove();
                }
            }
        }
        return ub;
    }

    public static <UT, UB> UB c(int i, int i2, UB ub, f72<UT, UB> f72Var) {
        if (ub == null) {
            ub = f72Var.g();
        }
        f72Var.b(ub, i, i2);
        return ub;
    }

    public static void d(int i, List<Double> list, g42 g42Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g42Var.f4699a.i(i, Double.doubleToRawLongBits(list.get(i2).doubleValue()));
                i2++;
            }
            return;
        }
        g42Var.f4699a.d(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).doubleValue();
            i3 += 8;
        }
        g42Var.f4699a.o(i3);
        while (i2 < list.size()) {
            g42Var.f4699a.r(Double.doubleToRawLongBits(list.get(i2).doubleValue()));
            i2++;
        }
    }

    public static void e(int i, List<Float> list, g42 g42Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g42Var.f4699a.g(i, Float.floatToRawIntBits(list.get(i2).floatValue()));
                i2++;
            }
            return;
        }
        g42Var.f4699a.d(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).floatValue();
            i3 += 4;
        }
        g42Var.f4699a.o(i3);
        while (i2 < list.size()) {
            g42Var.f4699a.p(Float.floatToRawIntBits(list.get(i2).floatValue()));
            i2++;
        }
    }

    public static void f(int i, List<Long> list, g42 g42Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g42Var.f4699a.h(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        g42Var.f4699a.d(i, 2);
        int iV = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iV += f42.v(list.get(i3).longValue());
        }
        g42Var.f4699a.o(iV);
        while (i2 < list.size()) {
            g42Var.f4699a.q(list.get(i2).longValue());
            i2++;
        }
    }

    public static void g(int i, List<Long> list, g42 g42Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g42Var.f4699a.h(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        g42Var.f4699a.d(i, 2);
        int iV = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iV += f42.v(list.get(i3).longValue());
        }
        g42Var.f4699a.o(iV);
        while (i2 < list.size()) {
            g42Var.f4699a.q(list.get(i2).longValue());
            i2++;
        }
    }

    public static void h(int i, List<Long> list, g42 g42Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f42 f42Var = g42Var.f4699a;
                long jLongValue = list.get(i2).longValue();
                f42Var.h(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        g42Var.f4699a.d(i, 2);
        int iV = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = list.get(i3).longValue();
            iV += f42.v((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        g42Var.f4699a.o(iV);
        while (i2 < list.size()) {
            f42 f42Var2 = g42Var.f4699a;
            long jLongValue3 = list.get(i2).longValue();
            f42Var2.q((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    public static void i(int i, List<Long> list, g42 g42Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g42Var.f4699a.i(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        g42Var.f4699a.d(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).longValue();
            i3 += 8;
        }
        g42Var.f4699a.o(i3);
        while (i2 < list.size()) {
            g42Var.f4699a.r(list.get(i2).longValue());
            i2++;
        }
    }

    public static void j(int i, List<Long> list, g42 g42Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g42Var.f4699a.i(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        g42Var.f4699a.d(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).longValue();
            i3 += 8;
        }
        g42Var.f4699a.o(i3);
        while (i2 < list.size()) {
            g42Var.f4699a.r(list.get(i2).longValue());
            i2++;
        }
    }

    public static void k(int i, List<Integer> list, g42 g42Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g42Var.f4699a.e(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        g42Var.f4699a.d(i, 2);
        int iT = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iT += f42.t(list.get(i3).intValue());
        }
        g42Var.f4699a.o(iT);
        while (i2 < list.size()) {
            g42Var.f4699a.n(list.get(i2).intValue());
            i2++;
        }
    }

    public static void l(int i, List<Integer> list, g42 g42Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g42Var.f4699a.f(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        g42Var.f4699a.d(i, 2);
        int iU = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iU += f42.u(list.get(i3).intValue());
        }
        g42Var.f4699a.o(iU);
        while (i2 < list.size()) {
            g42Var.f4699a.o(list.get(i2).intValue());
            i2++;
        }
    }

    public static void m(int i, List<Integer> list, g42 g42Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f42 f42Var = g42Var.f4699a;
                int iIntValue = list.get(i2).intValue();
                f42Var.f(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return;
        }
        g42Var.f4699a.d(i, 2);
        int iU = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = list.get(i3).intValue();
            iU += f42.u((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        g42Var.f4699a.o(iU);
        while (i2 < list.size()) {
            f42 f42Var2 = g42Var.f4699a;
            int iIntValue3 = list.get(i2).intValue();
            f42Var2.o((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i2++;
        }
    }

    public static void n(int i, List<Integer> list, g42 g42Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g42Var.f4699a.g(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        g42Var.f4699a.d(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).intValue();
            i3 += 4;
        }
        g42Var.f4699a.o(i3);
        while (i2 < list.size()) {
            g42Var.f4699a.p(list.get(i2).intValue());
            i2++;
        }
    }

    public static void o(int i, List<Integer> list, g42 g42Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g42Var.f4699a.g(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        g42Var.f4699a.d(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).intValue();
            i3 += 4;
        }
        g42Var.f4699a.o(i3);
        while (i2 < list.size()) {
            g42Var.f4699a.p(list.get(i2).intValue());
            i2++;
        }
    }

    public static void p(int i, List<Integer> list, g42 g42Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g42Var.f4699a.e(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        g42Var.f4699a.d(i, 2);
        int iT = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iT += f42.t(list.get(i3).intValue());
        }
        g42Var.f4699a.o(iT);
        while (i2 < list.size()) {
            g42Var.f4699a.n(list.get(i2).intValue());
            i2++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void q(int i, List<Boolean> list, g42 g42Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                g42Var.f4699a.j(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        g42Var.f4699a.d(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).booleanValue();
            i3++;
        }
        g42Var.f4699a.o(i3);
        while (i2 < list.size()) {
            g42Var.f4699a.m(list.get(i2).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void r(int i, List<String> list, g42 g42Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        int i2 = 0;
        if (!(list instanceof n52)) {
            while (i2 < list.size()) {
                g42Var.f4699a.k(i, list.get(i2));
                i2++;
            }
            return;
        }
        n52 n52Var = (n52) list;
        while (i2 < list.size()) {
            Object objE0 = n52Var.e0(i2);
            if (objE0 instanceof String) {
                g42Var.f4699a.k(i, (String) objE0);
            } else {
                g42Var.f4699a.l(i, (x32) objE0);
            }
            i2++;
        }
    }

    public static void s(int i, List<x32> list, g42 g42Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Objects.requireNonNull(g42Var);
        for (int i2 = 0; i2 < list.size(); i2++) {
            g42Var.f4699a.l(i, list.get(i2));
        }
    }

    public static void t(int i, List<?> list, g42 g42Var, r62 r62Var) throws e42 {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            g42Var.e(i, list.get(i2), r62Var);
        }
    }

    public static void u(int i, List<?> list, g42 g42Var, r62 r62Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            g42Var.f(i, list.get(i2), r62Var);
        }
    }

    public static f72<?, ?> v(boolean z) {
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
            return (f72) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static int w(List<Long> list) {
        int iV;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof r52) {
            r52 r52Var = (r52) list;
            iV = 0;
            while (i < size) {
                iV += f42.v(r52Var.j(i));
                i++;
            }
        } else {
            iV = 0;
            while (i < size) {
                iV += f42.v(list.get(i).longValue());
                i++;
            }
        }
        return iV;
    }

    public static int x(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (f42.s(i) * list.size()) + w(list);
    }

    public static int y(List<Long> list) {
        int iV;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof r52) {
            r52 r52Var = (r52) list;
            iV = 0;
            while (i < size) {
                iV += f42.v(r52Var.j(i));
                i++;
            }
        } else {
            iV = 0;
            while (i < size) {
                iV += f42.v(list.get(i).longValue());
                i++;
            }
        }
        return iV;
    }

    public static int z(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (f42.s(i) * size) + y(list);
    }
}
