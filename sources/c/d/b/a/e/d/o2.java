package c.d.b.a.e.d;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class o2 extends l2<Double> {
    public o2(q2 q2Var, String str, Double d2) {
        super(q2Var, str, d2, true, null);
    }

    @Override // c.d.b.a.e.d.l2
    public final Double a(Object obj) {
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if (obj instanceof String) {
            try {
                return Double.valueOf(Double.parseDouble((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        String strC = c();
        String strValueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(strValueOf.length() + String.valueOf(strC).length() + 27);
        sb.append("Invalid double value for ");
        sb.append(strC);
        sb.append(": ");
        sb.append(strValueOf);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}
