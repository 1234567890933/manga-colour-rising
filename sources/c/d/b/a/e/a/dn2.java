package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.DeadObjectException;

/* JADX INFO: loaded from: classes.dex */
public final class dn2 implements c.d.b.a.b.i.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fn2 f4153a;

    public dn2(fn2 fn2Var) {
        this.f4153a = fn2Var;
    }

    @Override // c.d.b.a.b.i.b.a
    public final void a(int i) {
        synchronized (this.f4153a.f4604b) {
            fn2 fn2Var = this.f4153a;
            fn2Var.f4607e = null;
            fn2Var.f4604b.notifyAll();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.b.i.b.a
    public final void c(Bundle bundle) {
        synchronized (this.f4153a.f4604b) {
            try {
                fn2 fn2Var = this.f4153a;
                in2 in2Var = fn2Var.f4605c;
                if (in2Var != null) {
                    fn2Var.f4607e = (ln2) in2Var.f();
                }
            } catch (DeadObjectException e2) {
                b.v.c.p1("Unable to obtain a cache service instance.", e2);
                fn2.c(this.f4153a);
            }
            this.f4153a.f4604b.notifyAll();
        }
    }
}
