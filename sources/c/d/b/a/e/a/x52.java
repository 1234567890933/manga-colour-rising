package c.d.b.a.e.a;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x52 {
    public static final int a(int i, Object obj, Object obj2) {
        w52 w52Var = (w52) obj;
        if (w52Var.isEmpty()) {
            return 0;
        }
        Iterator it = w52Var.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final Object b(Object obj, Object obj2) {
        w52 w52VarA = (w52) obj;
        w52 w52Var = (w52) obj2;
        if (!w52Var.isEmpty()) {
            if (!w52VarA.f8091b) {
                w52VarA = w52VarA.a();
            }
            w52VarA.c();
            if (!w52Var.isEmpty()) {
                w52VarA.putAll(w52Var);
            }
        }
        return w52VarA;
    }
}
