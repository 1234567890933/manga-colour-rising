package c.d.b.a.e.a;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class en0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, String> f4374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f4375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final sm f4376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wk1 f4378e;

    public en0(Executor executor, sm smVar, wk1 wk1Var) {
        b4.f3628b.d();
        this.f4374a = new HashMap();
        this.f4375b = executor;
        this.f4376c = smVar;
        o2<Boolean> o2Var = w2.d1;
        ct2 ct2Var = ct2.j;
        this.f4377d = ((Boolean) ct2Var.f.a(o2Var)).booleanValue() ? ((Boolean) ct2Var.f.a(w2.e1)).booleanValue() : ((double) ct2Var.h.nextFloat()) <= b4.f3627a.d().doubleValue();
        this.f4378e = wk1Var;
    }

    public final void a(Map<String, String> map) {
        final String strA = this.f4378e.a(map);
        if (this.f4377d) {
            this.f4375b.execute(new Runnable(this, strA) { // from class: c.d.b.a.e.a.dn0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final en0 f4148b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final String f4149c;

                {
                    this.f4148b = this;
                    this.f4149c = strA;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    en0 en0Var = this.f4148b;
                    en0Var.f4376c.g(this.f4149c);
                }
            });
        }
        b.v.c.w0(strA);
    }
}
