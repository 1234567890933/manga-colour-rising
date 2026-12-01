package c.d.b.a.f.b;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class s9 extends k9 {
    public s9(m9 m9Var) {
        super(m9Var);
    }

    public static String A(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    public static List<Long> B(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i << 6) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static List<c.d.b.a.e.d.c1> D(Bundle[] bundleArr) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : bundleArr) {
            if (bundle != null) {
                c.d.b.a.e.d.c1.a aVarN = c.d.b.a.e.d.c1.N();
                for (String str : bundle.keySet()) {
                    c.d.b.a.e.d.c1.a aVarN2 = c.d.b.a.e.d.c1.N();
                    aVarN2.m(str);
                    Object obj = bundle.get(str);
                    if (obj instanceof Long) {
                        aVarN2.l(((Long) obj).longValue());
                    } else if (obj instanceof String) {
                        aVarN2.n((String) obj);
                    } else if (obj instanceof Double) {
                        aVarN2.k(((Double) obj).doubleValue());
                    }
                    if (aVarN.f9197d) {
                        aVarN.h();
                        aVarN.f9197d = false;
                    }
                    c.d.b.a.e.d.c1.u((c.d.b.a.e.d.c1) aVarN.f9196c, (c.d.b.a.e.d.c1) ((c.d.b.a.e.d.u4) aVarN2.j()));
                }
                if (((c.d.b.a.e.d.c1) aVarN.f9196c).M() > 0) {
                    arrayList.add((c.d.b.a.e.d.c1) ((c.d.b.a.e.d.u4) aVarN.j()));
                }
            }
        }
        return arrayList;
    }

    public static void E(c.d.b.a.e.d.a1.a aVar, String str, Object obj) {
        List<c.d.b.a.e.d.c1> listP = aVar.p();
        int i = 0;
        while (true) {
            if (i >= listP.size()) {
                i = -1;
                break;
            } else if (str.equals(listP.get(i).y())) {
                break;
            } else {
                i++;
            }
        }
        c.d.b.a.e.d.c1.a aVarN = c.d.b.a.e.d.c1.N();
        aVarN.m(str);
        if (obj instanceof Long) {
            aVarN.l(((Long) obj).longValue());
        } else if (obj instanceof String) {
            aVarN.n((String) obj);
        } else if (obj instanceof Double) {
            aVarN.k(((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            List<c.d.b.a.e.d.c1> listD = D((Bundle[]) obj);
            if (aVarN.f9197d) {
                aVarN.h();
                aVarN.f9197d = false;
            }
            c.d.b.a.e.d.c1.v((c.d.b.a.e.d.c1) aVarN.f9196c, listD);
        }
        if (i < 0) {
            aVar.m(aVarN);
            return;
        }
        if (aVar.f9197d) {
            aVar.h();
            aVar.f9197d = false;
        }
        c.d.b.a.e.d.a1.v((c.d.b.a.e.d.a1) aVar.f9196c, i, (c.d.b.a.e.d.c1) ((c.d.b.a.e.d.u4) aVarN.j()));
    }

    public static void H(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    public static void J(StringBuilder sb, int i, String str, c.d.b.a.e.d.n0 n0Var) {
        if (n0Var == null) {
            return;
        }
        H(sb, i);
        sb.append(str);
        sb.append(" {\n");
        if (n0Var.r()) {
            L(sb, i, "comparison_type", n0Var.s().name());
        }
        if (n0Var.t()) {
            L(sb, i, "match_as_float", Boolean.valueOf(n0Var.u()));
        }
        if (n0Var.v()) {
            L(sb, i, "comparison_value", n0Var.w());
        }
        if (n0Var.x()) {
            L(sb, i, "min_comparison_value", n0Var.y());
        }
        if (n0Var.z()) {
            L(sb, i, "max_comparison_value", n0Var.A());
        }
        H(sb, i);
        sb.append("}\n");
    }

    public static void K(StringBuilder sb, int i, String str, c.d.b.a.e.d.g1 g1Var) {
        if (g1Var == null) {
            return;
        }
        H(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (g1Var.D() != 0) {
            H(sb, 4);
            sb.append("results: ");
            int i2 = 0;
            for (Long l : g1Var.B()) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i2 = i3;
            }
            sb.append('\n');
        }
        if (g1Var.w() != 0) {
            H(sb, 4);
            sb.append("status: ");
            int i4 = 0;
            for (Long l2 : g1Var.s()) {
                int i5 = i4 + 1;
                if (i4 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i4 = i5;
            }
            sb.append('\n');
        }
        if (g1Var.G() != 0) {
            H(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i6 = 0;
            for (c.d.b.a.e.d.z0 z0Var : g1Var.F()) {
                int i7 = i6 + 1;
                if (i6 != 0) {
                    sb.append(", ");
                }
                sb.append(z0Var.t() ? Integer.valueOf(z0Var.u()) : null);
                sb.append(":");
                sb.append(z0Var.v() ? Long.valueOf(z0Var.w()) : null);
                i6 = i7;
            }
            sb.append("}\n");
        }
        if (g1Var.I() != 0) {
            H(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i8 = 0;
            for (c.d.b.a.e.d.h1 h1Var : g1Var.H()) {
                int i9 = i8 + 1;
                if (i8 != 0) {
                    sb.append(", ");
                }
                sb.append(h1Var.u() ? Integer.valueOf(h1Var.v()) : null);
                sb.append(": [");
                Iterator<Long> it = h1Var.w().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    int i11 = i10 + 1;
                    if (i10 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i10 = i11;
                }
                sb.append("]");
                i8 = i9;
            }
            sb.append("}\n");
        }
        H(sb, 3);
        sb.append("}\n");
    }

    public static void L(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        H(sb, i + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    public static boolean O(p pVar, ba baVar) {
        Objects.requireNonNull(pVar, "null reference");
        return (TextUtils.isEmpty(baVar.f9318c) && TextUtils.isEmpty(baVar.s)) ? false : true;
    }

    public static boolean P(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static boolean Q(List<Long> list, int i) {
        if (i < (((c.d.b.a.e.d.s5) list).f9170d << 6)) {
            return ((1 << (i % 64)) & ((Long) ((c.d.b.a.e.d.s5) list).get(i / 64)).longValue()) != 0;
        }
        return false;
    }

    public static Object R(c.d.b.a.e.d.a1 a1Var, String str) {
        c.d.b.a.e.d.c1 c1VarW = w(a1Var, str);
        if (c1VarW == null) {
            return null;
        }
        if (c1VarW.C()) {
            return c1VarW.D();
        }
        if (c1VarW.F()) {
            return Long.valueOf(c1VarW.G());
        }
        if (c1VarW.J()) {
            return Double.valueOf(c1VarW.K());
        }
        if (c1VarW.M() <= 0) {
            return null;
        }
        List<c.d.b.a.e.d.c1> listL = c1VarW.L();
        ArrayList arrayList = new ArrayList();
        for (c.d.b.a.e.d.c1 c1Var : listL) {
            if (c1Var != null) {
                Bundle bundle = new Bundle();
                for (c.d.b.a.e.d.c1 c1Var2 : c1Var.L()) {
                    if (c1Var2.C()) {
                        bundle.putString(c1Var2.y(), c1Var2.D());
                    } else if (c1Var2.F()) {
                        bundle.putLong(c1Var2.y(), c1Var2.G());
                    } else if (c1Var2.J()) {
                        bundle.putDouble(c1Var2.y(), c1Var2.K());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static int s(c.d.b.a.e.d.e1.a aVar, String str) {
        for (int i = 0; i < ((c.d.b.a.e.d.e1) aVar.f9196c).O0(); i++) {
            if (str.equals(((c.d.b.a.e.d.e1) aVar.f9196c).f0(i).A())) {
                return i;
            }
        }
        return -1;
    }

    public static c.d.b.a.e.d.c1 w(c.d.b.a.e.d.a1 a1Var, String str) {
        for (c.d.b.a.e.d.c1 c1Var : a1Var.s()) {
            if (c1Var.y().equals(str)) {
                return c1Var;
            }
        }
        return null;
    }

    public static <Builder extends c.d.b.a.e.d.d6> Builder x(Builder builder, byte[] bArr) throws c.d.b.a.e.d.e5 {
        c.d.b.a.e.d.h4 h4VarB = c.d.b.a.e.d.h4.f8991c;
        if (h4VarB == null) {
            synchronized (c.d.b.a.e.d.h4.class) {
                h4VarB = c.d.b.a.e.d.h4.f8991c;
                if (h4VarB == null) {
                    h4VarB = c.d.b.a.e.d.s4.b(c.d.b.a.e.d.h4.class);
                    c.d.b.a.e.d.h4.f8991c = h4VarB;
                }
            }
        }
        c.d.b.a.e.d.n3 n3Var = (c.d.b.a.e.d.n3) builder;
        if (h4VarB != null) {
            Objects.requireNonNull(n3Var);
            c.d.b.a.e.d.u4.b bVar = (c.d.b.a.e.d.u4.b) n3Var;
            bVar.g(bArr, bArr.length, h4VarB);
            return bVar;
        }
        Objects.requireNonNull(n3Var);
        c.d.b.a.e.d.u4.b bVar2 = (c.d.b.a.e.d.u4.b) n3Var;
        bVar2.g(bArr, bArr.length, c.d.b.a.e.d.h4.a());
        return bVar2;
    }

    public final List<Long> C(List<Long> list, List<Integer> list2) {
        int i;
        ArrayList arrayList = new ArrayList(list);
        for (Integer num : list2) {
            if (num.intValue() < 0) {
                l().i.b("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    l().i.c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    public final void F(c.d.b.a.e.d.c1.a aVar, Object obj) {
        Objects.requireNonNull(obj, "null reference");
        if (aVar.f9197d) {
            aVar.h();
            aVar.f9197d = false;
        }
        c.d.b.a.e.d.c1.r((c.d.b.a.e.d.c1) aVar.f9196c);
        if (aVar.f9197d) {
            aVar.h();
            aVar.f9197d = false;
        }
        c.d.b.a.e.d.c1.z((c.d.b.a.e.d.c1) aVar.f9196c);
        if (aVar.f9197d) {
            aVar.h();
            aVar.f9197d = false;
        }
        c.d.b.a.e.d.c1.B((c.d.b.a.e.d.c1) aVar.f9196c);
        if (aVar.f9197d) {
            aVar.h();
            aVar.f9197d = false;
        }
        c.d.b.a.e.d.c1.E((c.d.b.a.e.d.c1) aVar.f9196c);
        if (obj instanceof String) {
            aVar.n((String) obj);
            return;
        }
        if (obj instanceof Long) {
            aVar.l(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            aVar.k(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            l().f.b("Ignoring invalid (type) event param value", obj);
            return;
        }
        List<c.d.b.a.e.d.c1> listD = D((Bundle[]) obj);
        if (aVar.f9197d) {
            aVar.h();
            aVar.f9197d = false;
        }
        c.d.b.a.e.d.c1.v((c.d.b.a.e.d.c1) aVar.f9196c, listD);
    }

    public final void G(c.d.b.a.e.d.i1.a aVar, Object obj) {
        Objects.requireNonNull(obj, "null reference");
        if (aVar.f9197d) {
            aVar.h();
            aVar.f9197d = false;
        }
        c.d.b.a.e.d.i1.r((c.d.b.a.e.d.i1) aVar.f9196c);
        if (aVar.f9197d) {
            aVar.h();
            aVar.f9197d = false;
        }
        c.d.b.a.e.d.i1.x((c.d.b.a.e.d.i1) aVar.f9196c);
        if (aVar.f9197d) {
            aVar.h();
            aVar.f9197d = false;
        }
        c.d.b.a.e.d.i1.B((c.d.b.a.e.d.i1) aVar.f9196c);
        if (obj instanceof String) {
            String str = (String) obj;
            if (aVar.f9197d) {
                aVar.h();
                aVar.f9197d = false;
            }
            c.d.b.a.e.d.i1.z((c.d.b.a.e.d.i1) aVar.f9196c, str);
            return;
        }
        if (obj instanceof Long) {
            aVar.m(((Long) obj).longValue());
            return;
        }
        if (!(obj instanceof Double)) {
            l().f.b("Ignoring invalid (type) user attribute value", obj);
            return;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        if (aVar.f9197d) {
            aVar.h();
            aVar.f9197d = false;
        }
        c.d.b.a.e.d.i1.s((c.d.b.a.e.d.i1) aVar.f9196c, dDoubleValue);
    }

    public final void I(StringBuilder sb, int i, c.d.b.a.e.d.m0 m0Var) {
        if (m0Var == null) {
            return;
        }
        H(sb, i);
        sb.append("filter {\n");
        if (m0Var.w()) {
            L(sb, i, "complement", Boolean.valueOf(m0Var.x()));
        }
        if (m0Var.y()) {
            L(sb, i, "param_name", e().x(m0Var.z()));
        }
        if (m0Var.s()) {
            int i2 = i + 1;
            c.d.b.a.e.d.p0 p0VarT = m0Var.t();
            if (p0VarT != null) {
                H(sb, i2);
                sb.append("string_filter");
                sb.append(" {\n");
                if (p0VarT.r()) {
                    L(sb, i2, "match_type", p0VarT.s().name());
                }
                if (p0VarT.t()) {
                    L(sb, i2, "expression", p0VarT.u());
                }
                if (p0VarT.v()) {
                    L(sb, i2, "case_sensitive", Boolean.valueOf(p0VarT.w()));
                }
                if (p0VarT.y() > 0) {
                    H(sb, i2 + 1);
                    sb.append("expression_list {\n");
                    for (String str : p0VarT.x()) {
                        H(sb, i2 + 2);
                        sb.append(str);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                H(sb, i2);
                sb.append("}\n");
            }
        }
        if (m0Var.u()) {
            J(sb, i + 1, "number_filter", m0Var.v());
        }
        H(sb, i);
        sb.append("}\n");
    }

    public final void M(StringBuilder sb, int i, List<c.d.b.a.e.d.c1> list) {
        if (list == null) {
            return;
        }
        int i2 = i + 1;
        for (c.d.b.a.e.d.c1 c1Var : list) {
            if (c1Var != null) {
                H(sb, i2);
                sb.append("param {\n");
                L(sb, i2, "name", c1Var.x() ? e().x(c1Var.y()) : null);
                L(sb, i2, "string_value", c1Var.C() ? c1Var.D() : null);
                L(sb, i2, "int_value", c1Var.F() ? Long.valueOf(c1Var.G()) : null);
                L(sb, i2, "double_value", c1Var.J() ? Double.valueOf(c1Var.K()) : null);
                if (c1Var.M() > 0) {
                    M(sb, i2, c1Var.L());
                }
                H(sb, i2);
                sb.append("}\n");
            }
        }
    }

    public final boolean N(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(this.f9757a.n.a() - j) > j2;
    }

    public final byte[] S(byte[] bArr) throws IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i = gZIPInputStream.read(bArr2);
                if (i <= 0) {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, i);
            }
        } catch (IOException e2) {
            l().f.b("Failed to ungzip content", e2);
            throw e2;
        }
    }

    public final byte[] T(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            l().f.b("Failed to gzip content", e2);
            throw e2;
        }
    }

    public final List<Integer> U() {
        Context context = this.f9542b.j.f9794a;
        List<l3<?>> list = r.f9689a;
        c.d.b.a.e.d.y1 y1VarA = c.d.b.a.e.d.y1.a(context.getContentResolver(), c.d.b.a.e.d.i2.a("com.google.android.gms.measurement"));
        Map<String, String> mapEmptyMap = y1VarA == null ? Collections.emptyMap() : y1VarA.b();
        if (mapEmptyMap == null || mapEmptyMap.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iIntValue = r.P.a(null).intValue();
        for (Map.Entry<String, String> entry : mapEmptyMap.entrySet()) {
            if (entry.getKey().startsWith("measurement.id.")) {
                try {
                    int i = Integer.parseInt(entry.getValue());
                    if (i != 0) {
                        arrayList.add(Integer.valueOf(i));
                        if (arrayList.size() >= iIntValue) {
                            l().i.b("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                            break;
                        }
                        continue;
                    } else {
                        continue;
                    }
                } catch (NumberFormatException e2) {
                    l().i.b("Experiment ID NumberFormatException", e2);
                }
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return arrayList;
    }

    @Override // c.d.b.a.f.b.k9
    public final boolean p() {
        return false;
    }

    public final long t(byte[] bArr) {
        f().b();
        MessageDigest messageDigestX0 = w9.x0();
        if (messageDigestX0 != null) {
            return w9.w(messageDigestX0.digest(bArr));
        }
        l().f.a("Failed to get MD5");
        return 0L;
    }

    public final <T extends Parcelable> T u(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return creator.createFromParcel(parcelObtain);
        } catch (c.d.b.a.b.i.k.b unused) {
            l().f.a("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    public final c.d.b.a.e.d.a1 v(m mVar) {
        c.d.b.a.e.d.a1.a aVarJ = c.d.b.a.e.d.a1.J();
        long j = mVar.f9580e;
        if (aVarJ.f9197d) {
            aVarJ.h();
            aVarJ.f9197d = false;
        }
        c.d.b.a.e.d.a1.B((c.d.b.a.e.d.a1) aVarJ.f9196c, j);
        o oVar = mVar.f;
        Objects.requireNonNull(oVar);
        for (String str : oVar.f9632b.keySet()) {
            c.d.b.a.e.d.c1.a aVarN = c.d.b.a.e.d.c1.N();
            aVarN.m(str);
            F(aVarN, mVar.f.t(str));
            aVarJ.m(aVarN);
        }
        return (c.d.b.a.e.d.a1) ((c.d.b.a.e.d.u4) aVarJ.j());
    }

    public final String y(c.d.b.a.e.d.o0 o0Var) {
        StringBuilder sbJ = c.a.a.a.a.j("\nproperty_filter {\n");
        if (o0Var.s()) {
            L(sbJ, 0, "filter_id", Integer.valueOf(o0Var.t()));
        }
        L(sbJ, 0, "property_name", e().y(o0Var.u()));
        String strA = A(o0Var.w(), o0Var.x(), o0Var.z());
        if (!strA.isEmpty()) {
            L(sbJ, 0, "filter_type", strA);
        }
        I(sbJ, 1, o0Var.v());
        sbJ.append("}\n");
        return sbJ.toString();
    }

    public final String z(c.d.b.a.e.d.d1 d1Var) {
        StringBuilder sbJ = c.a.a.a.a.j("\nbatch {\n");
        for (c.d.b.a.e.d.e1 e1Var : d1Var.s()) {
            if (e1Var != null) {
                H(sbJ, 1);
                sbJ.append("bundle {\n");
                if (e1Var.B()) {
                    L(sbJ, 1, "protocol_version", Integer.valueOf(e1Var.e0()));
                }
                L(sbJ, 1, "platform", e1Var.x1());
                if (e1Var.H1()) {
                    L(sbJ, 1, "gmp_version", Long.valueOf(e1Var.C()));
                }
                if (e1Var.E()) {
                    L(sbJ, 1, "uploading_gmp_version", Long.valueOf(e1Var.F()));
                }
                if (e1Var.o0()) {
                    L(sbJ, 1, "dynamite_version", Long.valueOf(e1Var.p0()));
                }
                if (e1Var.Y()) {
                    L(sbJ, 1, "config_version", Long.valueOf(e1Var.Z()));
                }
                L(sbJ, 1, "gmp_app_id", e1Var.P());
                L(sbJ, 1, "admob_app_id", e1Var.n0());
                L(sbJ, 1, "app_id", e1Var.F1());
                L(sbJ, 1, "app_version", e1Var.G1());
                if (e1Var.U()) {
                    L(sbJ, 1, "app_version_major", Integer.valueOf(e1Var.V()));
                }
                L(sbJ, 1, "firebase_instance_id", e1Var.T());
                if (e1Var.K()) {
                    L(sbJ, 1, "dev_cert_hash", Long.valueOf(e1Var.L()));
                }
                L(sbJ, 1, "app_store", e1Var.E1());
                if (e1Var.X0()) {
                    L(sbJ, 1, "upload_timestamp_millis", Long.valueOf(e1Var.Y0()));
                }
                if (e1Var.f1()) {
                    L(sbJ, 1, "start_timestamp_millis", Long.valueOf(e1Var.g1()));
                }
                if (e1Var.m1()) {
                    L(sbJ, 1, "end_timestamp_millis", Long.valueOf(e1Var.n1()));
                }
                if (e1Var.r1()) {
                    L(sbJ, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(e1Var.s1()));
                }
                if (e1Var.u1()) {
                    L(sbJ, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(e1Var.v1()));
                }
                L(sbJ, 1, "app_instance_id", e1Var.J());
                L(sbJ, 1, "resettable_device_id", e1Var.G());
                L(sbJ, 1, "device_id", e1Var.W());
                L(sbJ, 1, "ds_id", e1Var.c0());
                if (e1Var.H()) {
                    L(sbJ, 1, "limited_ad_tracking", Boolean.valueOf(e1Var.I()));
                }
                L(sbJ, 1, "os_version", e1Var.z1());
                L(sbJ, 1, "device_model", e1Var.A1());
                L(sbJ, 1, "user_default_language", e1Var.B1());
                if (e1Var.C1()) {
                    L(sbJ, 1, "time_zone_offset_minutes", Integer.valueOf(e1Var.D1()));
                }
                if (e1Var.M()) {
                    L(sbJ, 1, "bundle_sequential_index", Integer.valueOf(e1Var.N()));
                }
                if (e1Var.Q()) {
                    L(sbJ, 1, "service_upload", Boolean.valueOf(e1Var.R()));
                }
                L(sbJ, 1, "health_monitor", e1Var.O());
                if (!this.f9757a.g.j(r.y0) && e1Var.a0() && e1Var.b0() != 0) {
                    L(sbJ, 1, "android_id", Long.valueOf(e1Var.b0()));
                }
                if (e1Var.d0()) {
                    L(sbJ, 1, "retry_counter", Integer.valueOf(e1Var.m0()));
                }
                if (e1Var.r0()) {
                    L(sbJ, 1, "consent_signals", e1Var.s0());
                }
                List<c.d.b.a.e.d.i1> listJ0 = e1Var.J0();
                if (listJ0 != null) {
                    for (c.d.b.a.e.d.i1 i1Var : listJ0) {
                        if (i1Var != null) {
                            H(sbJ, 2);
                            sbJ.append("user_property {\n");
                            L(sbJ, 2, "set_timestamp_millis", i1Var.v() ? Long.valueOf(i1Var.w()) : null);
                            L(sbJ, 2, "name", e().y(i1Var.A()));
                            L(sbJ, 2, "string_value", i1Var.D());
                            L(sbJ, 2, "int_value", i1Var.E() ? Long.valueOf(i1Var.F()) : null);
                            L(sbJ, 2, "double_value", i1Var.G() ? Double.valueOf(i1Var.H()) : null);
                            H(sbJ, 2);
                            sbJ.append("}\n");
                        }
                    }
                }
                List<c.d.b.a.e.d.y0> listS = e1Var.S();
                if (listS != null) {
                    for (c.d.b.a.e.d.y0 y0Var : listS) {
                        if (y0Var != null) {
                            H(sbJ, 2);
                            sbJ.append("audience_membership {\n");
                            if (y0Var.u()) {
                                L(sbJ, 2, "audience_id", Integer.valueOf(y0Var.v()));
                            }
                            if (y0Var.A()) {
                                L(sbJ, 2, "new_audience", Boolean.valueOf(y0Var.B()));
                            }
                            K(sbJ, 2, "current_data", y0Var.x());
                            if (y0Var.y()) {
                                K(sbJ, 2, "previous_data", y0Var.z());
                            }
                            H(sbJ, 2);
                            sbJ.append("}\n");
                        }
                    }
                }
                List<c.d.b.a.e.d.a1> listX0 = e1Var.x0();
                if (listX0 != null) {
                    for (c.d.b.a.e.d.a1 a1Var : listX0) {
                        if (a1Var != null) {
                            H(sbJ, 2);
                            sbJ.append("event {\n");
                            L(sbJ, 2, "name", e().u(a1Var.C()));
                            if (a1Var.D()) {
                                L(sbJ, 2, "timestamp_millis", Long.valueOf(a1Var.E()));
                            }
                            if (a1Var.F()) {
                                L(sbJ, 2, "previous_timestamp_millis", Long.valueOf(a1Var.G()));
                            }
                            if (a1Var.H()) {
                                L(sbJ, 2, "count", Integer.valueOf(a1Var.I()));
                            }
                            if (a1Var.A() != 0) {
                                M(sbJ, 2, a1Var.s());
                            }
                            H(sbJ, 2);
                            sbJ.append("}\n");
                        }
                    }
                }
                H(sbJ, 1);
                sbJ.append("}\n");
            }
        }
        sbJ.append("}\n");
        return sbJ.toString();
    }
}
