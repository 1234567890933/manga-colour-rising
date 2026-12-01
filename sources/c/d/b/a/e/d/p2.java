package c.d.b.a.e.d;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class p2 extends l2<Boolean> {
    public p2(q2 q2Var, String str, Boolean bool) {
        super(q2Var, str, bool, true, null);
    }

    @Override // c.d.b.a.e.d.l2
    public final /* synthetic */ Boolean a(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (u1.f9192c.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (u1.f9193d.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        String strC = c();
        String strValueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(strValueOf.length() + String.valueOf(strC).length() + 28);
        sb.append("Invalid boolean value for ");
        sb.append(strC);
        sb.append(": ");
        sb.append(strValueOf);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}
