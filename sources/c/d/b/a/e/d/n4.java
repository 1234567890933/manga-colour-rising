package c.d.b.a.e.d;

import c.d.b.a.e.d.p4;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class n4<T extends p4<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n4 f9077d = new n4(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t6<T, Object> f9078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9080c;

    public n4() {
        int i = t6.h;
        this.f9078a = new v6(16);
    }

    public static int a(p4<?> p4Var, Object obj) {
        r7 r7VarA = p4Var.a();
        int iZza = p4Var.zza();
        if (!p4Var.e()) {
            return b(r7VarA, iZza, obj);
        }
        int iB = 0;
        List list = (List) obj;
        if (p4Var.c()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iB += g(r7VarA, it.next());
            }
            return e4.D(iZza) + iB + e4.L(iB);
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iB += b(r7VarA, iZza, it2.next());
        }
        return iB;
    }

    public static int b(r7 r7Var, int i, Object obj) {
        int iD = e4.D(i);
        if (r7Var == r7.m) {
            e6 e6Var = (e6) obj;
            if (e6Var instanceof m3) {
            }
            iD <<= 1;
        }
        return g(r7Var, obj) + iD;
    }

    public static Object d(Object obj) {
        if (obj instanceof h6) {
            return ((h6) obj).zza();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x002d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    public static void e(r7 r7Var, Object obj) {
        boolean z;
        Charset charset = w4.f9221a;
        Objects.requireNonNull(obj);
        switch (m4.f9060a[r7Var.f9146b.ordinal()]) {
            case 1:
                z = obj instanceof Integer;
                break;
            case 2:
                z = obj instanceof Long;
                break;
            case 3:
                z = obj instanceof Float;
                break;
            case 4:
                z = obj instanceof Double;
                break;
            case 5:
                z = obj instanceof Boolean;
                break;
            case 6:
                z = obj instanceof String;
                break;
            case 7:
                if ((obj instanceof t3) || (obj instanceof byte[])) {
                    z = true;
                } else {
                    z = false;
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof y4)) {
                    z = true;
                } else {
                    z = false;
                }
                break;
            case 9:
                if ((obj instanceof e6) || (obj instanceof f5)) {
                    z = true;
                } else {
                    z = false;
                }
                break;
            default:
                z = false;
                break;
        }
        if (!z) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public static <T extends p4<T>> boolean f(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.b() == y7.MESSAGE) {
            boolean zE = key.e();
            Object value = entry.getValue();
            if (zE) {
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    if (!((e6) it.next()).h0()) {
                        return false;
                    }
                }
            } else {
                if (!(value instanceof e6)) {
                    if (value instanceof f5) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((e6) value).h0()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int g(r7 r7Var, Object obj) {
        int iB;
        int iL;
        switch (m4.f9061b[r7Var.ordinal()]) {
            case 1:
                ((Double) obj).doubleValue();
                Logger logger = e4.f8931b;
                return 8;
            case 2:
                ((Float) obj).floatValue();
                Logger logger2 = e4.f8931b;
                return 4;
            case 3:
                return e4.F(((Long) obj).longValue());
            case 4:
                return e4.F(((Long) obj).longValue());
            case 5:
                return e4.H(((Integer) obj).intValue());
            case 6:
            case 15:
                ((Long) obj).longValue();
                Logger logger3 = e4.f8931b;
                return 8;
            case 7:
            case 14:
                ((Integer) obj).intValue();
                Logger logger4 = e4.f8931b;
                return 4;
            case 8:
                ((Boolean) obj).booleanValue();
                Logger logger5 = e4.f8931b;
                return 1;
            case 9:
                Logger logger6 = e4.f8931b;
                return ((e6) obj).b();
            case 10:
                if (obj instanceof f5) {
                    Logger logger7 = e4.f8931b;
                    iB = ((f5) obj).a();
                    iL = e4.L(iB);
                } else {
                    Logger logger8 = e4.f8931b;
                    iB = ((e6) obj).b();
                    iL = e4.L(iB);
                }
                return iL + iB;
            case 11:
                return obj instanceof t3 ? e4.p((t3) obj) : e4.q((String) obj);
            case 12:
                if (obj instanceof t3) {
                    return e4.p((t3) obj);
                }
                Logger logger9 = e4.f8931b;
                iB = ((byte[]) obj).length;
                iL = e4.L(iB);
                return iL + iB;
            case 13:
                return e4.L(((Integer) obj).intValue());
            case 16:
                return e4.O(((Integer) obj).intValue());
            case 17:
                return e4.K(((Long) obj).longValue());
            case 18:
                return obj instanceof y4 ? e4.H(((y4) obj).zza()) : e4.H(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int k(Map.Entry<T, Object> entry) {
        int iM;
        int iL;
        int iB;
        int iL2;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.b() != y7.MESSAGE || key.e() || key.c()) {
            return a(key, value);
        }
        boolean z = value instanceof f5;
        int iZza = entry.getKey().zza();
        if (z) {
            iM = e4.M(2, iZza) + (e4.L(8) << 1);
            iL = e4.L(24);
            iB = ((f5) value).a();
            iL2 = e4.L(iB);
        } else {
            iM = e4.M(2, iZza) + (e4.L(8) << 1);
            iL = e4.L(24);
            iB = ((e6) value).b();
            iL2 = e4.L(iB);
        }
        return iL2 + iB + iL + iM;
    }

    public final Object c(T t) {
        Object obj = this.f9078a.get(t);
        if (!(obj instanceof f5)) {
            return obj;
        }
        int i = f5.f8955c;
        throw new NoSuchMethodError();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() {
        n4 n4Var = new n4();
        for (int i = 0; i < this.f9078a.e(); i++) {
            Map.Entry<K, Object> entryD = this.f9078a.d(i);
            n4Var.i((p4) entryD.getKey(), entryD.getValue());
        }
        Iterator it = this.f9078a.g().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            n4Var.i((p4) entry.getKey(), entry.getValue());
        }
        n4Var.f9080c = this.f9080c;
        return n4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n4) {
            return this.f9078a.equals(((n4) obj).f9078a);
        }
        return false;
    }

    public final void h() {
        if (this.f9079b) {
            return;
        }
        this.f9078a.c();
        this.f9079b = true;
    }

    public final int hashCode() {
        return this.f9078a.hashCode();
    }

    public final void i(T t, Object obj) {
        if (!t.e()) {
            e(t.a(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                e(t.a(), obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof f5) {
            this.f9080c = true;
        }
        this.f9078a.put(t, obj);
    }

    public final void j(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof f5) {
            int i = f5.f8955c;
            throw new NoSuchMethodError();
        }
        if (key.e()) {
            Object objC = c(key);
            if (objC == null) {
                objC = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objC).add(d(it.next()));
            }
            this.f9078a.put(key, objC);
            return;
        }
        if (key.b() != y7.MESSAGE) {
            this.f9078a.put(key, d(value));
            return;
        }
        Object objC2 = c(key);
        if (objC2 == null) {
            this.f9078a.put(key, d(value));
        } else {
            this.f9078a.put(key, objC2 instanceof h6 ? key.i((h6) objC2, (h6) value) : ((u4.b) key.h(((e6) objC2).X(), (e6) value)).j());
        }
    }

    public final Iterator<Map.Entry<T, Object>> l() {
        return this.f9080c ? new k5(this.f9078a.entrySet().iterator()) : this.f9078a.entrySet().iterator();
    }

    public final boolean m() {
        for (int i = 0; i < this.f9078a.e(); i++) {
            if (!f(this.f9078a.d(i))) {
                return false;
            }
        }
        Iterator it = this.f9078a.g().iterator();
        while (it.hasNext()) {
            if (!f((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public n4(boolean z) {
        int i = t6.h;
        this.f9078a = new v6(0);
        h();
        h();
    }
}
