package c.d.b.a.e.a;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class es1 extends cs1 {
    @Override // c.d.b.a.e.a.cs1
    public final void a(gs1 gs1Var, Set<Throwable> set, Set<Throwable> set2) {
        synchronized (gs1Var) {
            if (gs1Var.i == null) {
                gs1Var.i = set2;
            }
        }
    }

    @Override // c.d.b.a.e.a.cs1
    public final int b(gs1 gs1Var) {
        int iB;
        synchronized (gs1Var) {
            iB = gs1.B(gs1Var);
        }
        return iB;
    }
}
