package c.d.b.a.e.d;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class m2 extends l2<Long> {
    public m2(q2 q2Var, String str, Long l) {
        super(q2Var, str, l, true, null);
    }

    @Override // c.d.b.a.e.d.l2
    public final Long a(Object obj) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof String) {
            try {
                return Long.valueOf(Long.parseLong((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        String strC = c();
        String strValueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(strValueOf.length() + String.valueOf(strC).length() + 25);
        sb.append("Invalid long value for ");
        sb.append(strC);
        sb.append(": ");
        sb.append(strValueOf);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}
