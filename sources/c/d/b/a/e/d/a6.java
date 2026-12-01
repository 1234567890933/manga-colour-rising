package c.d.b.a.e.d;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a6 implements x5 {
    @Override // c.d.b.a.e.d.x5
    public final Map<?, ?> a(Object obj) {
        return (y5) obj;
    }

    @Override // c.d.b.a.e.d.x5
    public final Map<?, ?> b(Object obj) {
        return (y5) obj;
    }

    @Override // c.d.b.a.e.d.x5
    public final Object c(Object obj) {
        ((y5) obj).f9249b = false;
        return obj;
    }

    @Override // c.d.b.a.e.d.x5
    public final boolean d(Object obj) {
        return !((y5) obj).f9249b;
    }

    @Override // c.d.b.a.e.d.x5
    public final Object e(Object obj) {
        y5 y5Var = y5.f9248c;
        return y5Var.isEmpty() ? new y5() : new y5(y5Var);
    }

    @Override // c.d.b.a.e.d.x5
    public final Object f(Object obj, Object obj2) {
        y5 y5Var = (y5) obj;
        y5 y5Var2 = (y5) obj2;
        if (!y5Var2.isEmpty()) {
            if (!y5Var.f9249b) {
                y5Var = y5Var.isEmpty() ? new y5() : new y5(y5Var);
            }
            y5Var.b();
            if (!y5Var2.isEmpty()) {
                y5Var.putAll(y5Var2);
            }
        }
        return y5Var;
    }

    @Override // c.d.b.a.e.d.x5
    public final v5<?, ?> g(Object obj) {
        throw new NoSuchMethodError();
    }

    @Override // c.d.b.a.e.d.x5
    public final int h(int i, Object obj, Object obj2) {
        y5 y5Var = (y5) obj;
        if (y5Var.isEmpty()) {
            return 0;
        }
        Iterator it = y5Var.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }
}
