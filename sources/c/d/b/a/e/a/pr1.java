package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class pr1 extends jr1 {
    @Override // c.d.b.a.e.a.jr1
    public final void a(tr1 tr1Var, Thread thread) {
        tr1Var.f7562a = thread;
    }

    @Override // c.d.b.a.e.a.jr1
    public final void b(tr1 tr1Var, tr1 tr1Var2) {
        tr1Var.f7563b = tr1Var2;
    }

    @Override // c.d.b.a.e.a.jr1
    public final boolean c(ur1<?> ur1Var, tr1 tr1Var, tr1 tr1Var2) {
        synchronized (ur1Var) {
            if (((ur1) ur1Var).f7778d != tr1Var) {
                return false;
            }
            ((ur1) ur1Var).f7778d = tr1Var2;
            return true;
        }
    }

    @Override // c.d.b.a.e.a.jr1
    public final boolean d(ur1<?> ur1Var, mr1 mr1Var, mr1 mr1Var2) {
        synchronized (ur1Var) {
            if (((ur1) ur1Var).f7777c != mr1Var) {
                return false;
            }
            ((ur1) ur1Var).f7777c = mr1Var2;
            return true;
        }
    }

    @Override // c.d.b.a.e.a.jr1
    public final boolean e(ur1<?> ur1Var, Object obj, Object obj2) {
        synchronized (ur1Var) {
            if (((ur1) ur1Var).f7776b != obj) {
                return false;
            }
            ((ur1) ur1Var).f7776b = obj2;
            return true;
        }
    }
}
