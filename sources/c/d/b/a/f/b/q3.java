package c.d.b.a.f.b;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class q3 extends t5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference<String[]> f9670c = new AtomicReference<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReference<String[]> f9671d = new AtomicReference<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReference<String[]> f9672e = new AtomicReference<>();

    public q3(w4 w4Var) {
        super(w4Var);
    }

    public static String v(String str, String[] strArr, String[] strArr2, AtomicReference<String[]> atomicReference) {
        String str2;
        Objects.requireNonNull(atomicReference, "null reference");
        b.v.c.b(strArr.length == strArr2.length);
        for (int i = 0; i < strArr.length; i++) {
            if (w9.q0(str, strArr[i])) {
                synchronized (atomicReference) {
                    String[] strArr3 = atomicReference.get();
                    if (strArr3 == null) {
                        strArr3 = new String[strArr2.length];
                        atomicReference.set(strArr3);
                    }
                    if (strArr3[i] == null) {
                        strArr3[i] = strArr2[i] + "(" + strArr[i] + ")";
                    }
                    str2 = strArr3[i];
                }
                return str2;
            }
        }
        return str;
    }

    @Override // c.d.b.a.f.b.t5
    public final boolean r() {
        return false;
    }

    public final String s(Bundle bundle) {
        String strW;
        if (bundle == null) {
            return null;
        }
        if (!z()) {
            return bundle.toString();
        }
        StringBuilder sbJ = c.a.a.a.a.j("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sbJ.length() != 8) {
                sbJ.append(", ");
            }
            sbJ.append(x(str));
            sbJ.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strW = w(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strW = w((Object[]) obj);
            } else {
                strW = obj instanceof ArrayList ? w(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sbJ.append(strW);
        }
        sbJ.append("}]");
        return sbJ.toString();
    }

    public final String t(p pVar) {
        String string;
        if (!z()) {
            return pVar.toString();
        }
        StringBuilder sbJ = c.a.a.a.a.j("origin=");
        sbJ.append(pVar.f9651d);
        sbJ.append(",name=");
        sbJ.append(u(pVar.f9649b));
        sbJ.append(",params=");
        o oVar = pVar.f9650c;
        if (oVar == null) {
            string = null;
        } else {
            string = !z() ? oVar.toString() : s(oVar.u());
        }
        sbJ.append(string);
        return sbJ.toString();
    }

    public final String u(String str) {
        if (str == null) {
            return null;
        }
        return !z() ? str : v(str, x5.f9824c, x5.f9822a, f9670c);
    }

    public final String w(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sbJ = c.a.a.a.a.j("[");
        for (Object obj : objArr) {
            String strS = obj instanceof Bundle ? s((Bundle) obj) : String.valueOf(obj);
            if (strS != null) {
                if (sbJ.length() != 1) {
                    sbJ.append(", ");
                }
                sbJ.append(strS);
            }
        }
        sbJ.append("]");
        return sbJ.toString();
    }

    public final String x(String str) {
        if (str == null) {
            return null;
        }
        return !z() ? str : v(str, w5.f9800b, w5.f9799a, f9671d);
    }

    public final String y(String str) {
        if (str == null) {
            return null;
        }
        if (!z()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return v(str, z5.f9861b, z5.f9860a, f9672e);
        }
        return "experiment_id(" + str + ")";
    }

    public final boolean z() {
        return this.f9757a.v() && this.f9757a.l().x(3);
    }
}
