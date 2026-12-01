package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.util.Pair;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class m21 implements j70, e60, u40, k50, tr2, r40, b70, zc2, g50 {
    public final mk1 j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<g> f5963b = new AtomicReference<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<y> f5964c = new AtomicReference<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference<v0> f5965d = new AtomicReference<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference<j> f5966e = new AtomicReference<>();
    public final AtomicReference<f0> f = new AtomicReference<>();
    public final AtomicBoolean g = new AtomicBoolean(true);
    public final AtomicBoolean h = new AtomicBoolean(false);
    public final AtomicBoolean i = new AtomicBoolean(false);
    public final BlockingQueue<Pair<String, String>> k = new ArrayBlockingQueue(((Integer) ct2.j.f.a(w2.d5)).intValue());

    public m21(mk1 mk1Var) {
        this.j = mk1Var;
    }

    @Override // c.d.b.a.e.a.u40
    public final void Q(final xr2 xr2Var) {
        hu0.d(this.f5963b, new ed1(xr2Var) { // from class: c.d.b.a.e.a.e21

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final xr2 f4238a;

            {
                this.f4238a = xr2Var;
            }

            @Override // c.d.b.a.e.a.ed1
            public final void a(Object obj) {
                ((g) obj).a0(this.f4238a);
            }
        });
        hu0.d(this.f5963b, new ed1(xr2Var) { // from class: c.d.b.a.e.a.f21

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final xr2 f4458a;

            {
                this.f4458a = xr2Var;
            }

            @Override // c.d.b.a.e.a.ed1
            public final void a(Object obj) {
                ((g) obj).L(this.f4458a.f8422b);
            }
        });
        hu0.d(this.f5966e, new ed1(xr2Var) { // from class: c.d.b.a.e.a.g21

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final xr2 f4688a;

            {
                this.f4688a = xr2Var;
            }

            @Override // c.d.b.a.e.a.ed1
            public final void a(Object obj) {
                ((j) obj).g3(this.f4688a);
            }
        });
        this.g.set(false);
        this.k.clear();
    }

    @Override // c.d.b.a.e.a.j70
    public final void R(hg1 hg1Var) {
        this.g.set(true);
        this.i.set(false);
    }

    public final synchronized g a() {
        return this.f5963b.get();
    }

    @Override // c.d.b.a.e.a.r40
    public final void b() {
        hu0.d(this.f5963b, k21.f5526a);
        hu0.d(this.f, l21.f5763a);
        hu0.d(this.f, v11.f7833a);
    }

    @Override // c.d.b.a.e.a.g50
    public final void b0(xr2 xr2Var) {
        hu0.d(this.f, new b21(xr2Var));
    }

    @Override // c.d.b.a.e.a.r40
    public final void c() {
        hu0.d(this.f5963b, h21.f4912a);
    }

    @Override // c.d.b.a.e.a.zc2
    @TargetApi(5)
    public final synchronized void d(final String str, final String str2) {
        if (!this.g.get()) {
            hu0.d(this.f5964c, new ed1(str, str2) { // from class: c.d.b.a.e.a.a21

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final String f3394a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f3395b;

                {
                    this.f3394a = str;
                    this.f3395b = str2;
                }

                @Override // c.d.b.a.e.a.ed1
                public final void a(Object obj) {
                    ((y) obj).K(this.f3394a, this.f3395b);
                }
            });
            return;
        }
        if (!this.k.offer(new Pair<>(str, str2))) {
            b.v.c.h1("The queue for app events is full, dropping the new event.");
            mk1 mk1Var = this.j;
            if (mk1Var != null) {
                lk1 lk1VarA = lk1.a("dae_action");
                lk1VarA.f5877a.put("dae_name", str);
                lk1VarA.f5877a.put("dae_data", str2);
                mk1Var.b(lk1VarA);
            }
        }
    }

    @Override // c.d.b.a.e.a.r40
    public final void e() {
        hu0.d(this.f5963b, u11.f7604a);
        hu0.d(this.f, d21.f4024a);
    }

    @Override // c.d.b.a.e.a.r40
    public final void f() {
    }

    @Override // c.d.b.a.e.a.r40
    public final void g() {
    }

    @Override // c.d.b.a.e.a.k50
    public final void i() {
        hu0.d(this.f5963b, y11.f8468a);
    }

    @Override // c.d.b.a.e.a.b70
    public final void k(js2 js2Var) {
        hu0.d(this.f5965d, new z11(js2Var));
    }

    @Override // c.d.b.a.e.a.e60
    public final synchronized void m() {
        hu0.d(this.f5963b, i21.f5113a);
        hu0.d(this.f5966e, j21.f5306a);
        this.i.set(true);
        n();
    }

    @TargetApi(5)
    public final void n() {
        if (this.h.get() && this.i.get()) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                final Pair pair = (Pair) it.next();
                hu0.d(this.f5964c, new ed1(pair) { // from class: c.d.b.a.e.a.c21

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final Pair f3828a;

                    {
                        this.f3828a = pair;
                    }

                    @Override // c.d.b.a.e.a.ed1
                    public final void a(Object obj) {
                        Pair pair2 = this.f3828a;
                        ((y) obj).K((String) pair2.first, (String) pair2.second);
                    }
                });
            }
            this.k.clear();
            this.g.set(false);
        }
    }

    @Override // c.d.b.a.e.a.r40
    public final void y(mi miVar, String str, String str2) {
    }

    @Override // c.d.b.a.e.a.tr2
    public final void z() {
        hu0.d(this.f5963b, w11.f8069a);
    }

    @Override // c.d.b.a.e.a.j70
    public final void z0(xh xhVar) {
    }
}
