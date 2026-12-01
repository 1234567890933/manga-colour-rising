package c.d.b.a.e.a;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class i61 implements o81<j61> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f5128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kp0 f5129b;

    public i61(dt1 dt1Var, kp0 kp0Var) {
        this.f5128a = dt1Var;
        this.f5129b = kp0Var;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<j61> zza() {
        return this.f5128a.d(new Callable(this) { // from class: c.d.b.a.e.a.h61

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final i61 f4929a;

            {
                this.f4929a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                kp0 kp0Var = this.f4929a.f5129b;
                synchronized (kp0Var) {
                    if (((Boolean) ct2.j.f.a(w2.g5)).booleanValue() && kp0Var.k) {
                        if (kp0Var.i < c.d.b.a.a.v.u.B.j.b() / 1000) {
                            kp0Var.h = "{}";
                        } else if (!kp0Var.h.equals("{}")) {
                            str = kp0Var.h;
                        }
                        str = "";
                    } else {
                        str = "";
                    }
                }
                return new j61(str);
            }
        });
    }
}
