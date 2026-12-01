package c.d.b.a.e.a;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class gk0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p40 f4798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y50 f4799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k60 f4800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v60 f4801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d80 f4802e;
    public final Executor f;
    public final na0 g;
    public final kx h;
    public final c.d.b.a.a.v.d i;
    public final yj j;
    public final ga2 k;
    public final t70 l;
    public final uu0 m;
    public final el1 n;
    public final xm0 o;
    public final mk1 p;

    public gk0(p40 p40Var, y50 y50Var, k60 k60Var, v60 v60Var, d80 d80Var, Executor executor, na0 na0Var, kx kxVar, c.d.b.a.a.v.d dVar, yj yjVar, ga2 ga2Var, t70 t70Var, uu0 uu0Var, el1 el1Var, xm0 xm0Var, mk1 mk1Var) {
        this.f4798a = p40Var;
        this.f4799b = y50Var;
        this.f4800c = k60Var;
        this.f4801d = v60Var;
        this.f4802e = d80Var;
        this.f = executor;
        this.g = na0Var;
        this.h = kxVar;
        this.i = dVar;
        this.j = yjVar;
        this.k = ga2Var;
        this.l = t70Var;
        this.m = uu0Var;
        this.n = el1Var;
        this.o = xm0Var;
        this.p = mk1Var;
    }

    public static final ct1<?> b(ir irVar, String str, String str2) {
        final dn dnVar = new dn();
        ((pr) irVar.L0()).h = new ss(dnVar) { // from class: c.d.b.a.e.a.ek0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final dn f4348b;

            {
                this.f4348b = dnVar;
            }

            @Override // c.d.b.a.e.a.ss
            public final void a(boolean z) {
                dn dnVar2 = this.f4348b;
                if (z) {
                    dnVar2.a(null);
                } else {
                    dnVar2.b(new Exception("Ad Web View failed to load."));
                }
            }
        };
        irVar.G0(str, str2, null);
        return dnVar;
    }

    public final void a(final ir irVar, boolean z, i8 i8Var) {
        b82 b82Var;
        ((pr) irVar.L0()).b(new tr2(this) { // from class: c.d.b.a.e.a.xj0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final gk0 f8388b;

            {
                this.f8388b = this;
            }

            @Override // c.d.b.a.e.a.tr2
            public final void z() {
                this.f8388b.f4798a.K0(o40.f6409a);
            }
        }, this.f4800c, this.f4801d, new l7(this) { // from class: c.d.b.a.e.a.yj0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final gk0 f8564b;

            {
                this.f8564b = this;
            }

            @Override // c.d.b.a.e.a.l7
            public final void Z(String str, String str2) {
                this.f8564b.f4802e.Z(str, str2);
            }
        }, new c.d.b.a.a.v.a.y(this) { // from class: c.d.b.a.e.a.zj0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final gk0 f8773b;

            {
                this.f8773b = this;
            }

            @Override // c.d.b.a.a.v.a.y
            public final void d() {
                this.f8773b.f4799b.K0(s50.f7216a);
            }
        }, z, i8Var, this.i, new fk0(this), this.j, this.m, this.n, this.o, this.p, null);
        irVar.setOnTouchListener(new View.OnTouchListener(this) { // from class: c.d.b.a.e.a.ak0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final gk0 f3510b;

            {
                this.f3510b = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                this.f3510b.i.f3152b = true;
                return false;
            }
        });
        irVar.setOnClickListener(new View.OnClickListener(this) { // from class: c.d.b.a.e.a.bk0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final gk0 f3738b;

            {
                this.f3738b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f3738b.i.f3152b = true;
            }
        });
        if (((Boolean) ct2.j.f.a(w2.s1)).booleanValue() && (b82Var = this.k.f4733b) != null) {
            b82Var.e(irVar.J());
        }
        this.g.E0(irVar, this.f);
        this.g.E0(new gl2(irVar) { // from class: c.d.b.a.e.a.ck0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ir f3911b;

            {
                this.f3911b = irVar;
            }

            @Override // c.d.b.a.e.a.gl2
            public final void Y(fl2 fl2Var) {
                us usVarL0 = this.f3911b.L0();
                Rect rect = fl2Var.f4589d;
                ((pr) usVarL0).i(rect.left, rect.top, false);
            }
        }, this.f);
        this.g.M0(irVar.J());
        irVar.G("/trackActiveViewUnit", new f8(this, irVar) { // from class: c.d.b.a.e.a.dk0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final gk0 f4124a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ir f4125b;

            {
                this.f4124a = this;
                this.f4125b = irVar;
            }

            @Override // c.d.b.a.e.a.f8
            public final void a(Object obj, Map map) {
                gk0 gk0Var = this.f4124a;
                ir irVar2 = this.f4125b;
                kx kxVar = gk0Var.h;
                synchronized (kxVar) {
                    kxVar.f5739d.add(irVar2);
                    fx fxVar = kxVar.f5737b;
                    irVar2.G("/updateActiveView", fxVar.f4659e);
                    irVar2.G("/untrackActiveViewUnit", fxVar.f);
                }
            }
        });
        kx kxVar = this.h;
        Objects.requireNonNull(kxVar);
        kxVar.k = new WeakReference<>(irVar);
    }
}
