package c.d.b.a.e.a;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

/* JADX INFO: loaded from: classes.dex */
public final class qz0 implements lc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hk0 f6982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mg1 f6983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final tm f6984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wf1 f6985e;
    public final ct1<nj0> f;
    public final ir g;
    public final i8 h;
    public final boolean i;

    public /* synthetic */ qz0(Context context, hk0 hk0Var, mg1 mg1Var, tm tmVar, wf1 wf1Var, ct1 ct1Var, ir irVar, i8 i8Var, boolean z) {
        this.f6981a = context;
        this.f6982b = hk0Var;
        this.f6983c = mg1Var;
        this.f6984d = tmVar;
        this.f6985e = wf1Var;
        this.f = ct1Var;
        this.g = irVar;
        this.h = i8Var;
        this.i = z;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x008a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0092  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b5  */
    @Override // c.d.b.a.e.a.lc0
    public final void a(boolean z, Context context) {
        ir irVar;
        boolean zA;
        boolean zB;
        float fC;
        nj0 nj0Var = (nj0) hu0.y(this.f);
        try {
            wf1 wf1Var = this.f6985e;
            if (this.g.L()) {
                if (((Boolean) ct2.j.f.a(w2.u0)).booleanValue()) {
                    final ir irVarA = this.f6982b.a(this.f6983c.f6046e, null, null);
                    irVarA.G("/reward", new v8(nj0Var.k()));
                    final lk0 lk0Var = new lk0();
                    irVarA.J();
                    nj0Var.l().a(irVarA, true, this.i ? this.h : null);
                    ((pr) irVarA.L0()).h = new ss(lk0Var, irVarA) { // from class: c.d.b.a.e.a.oz0

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final lk0 f6572b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final ir f6573c;

                        {
                            this.f6572b = lk0Var;
                            this.f6573c = irVarA;
                        }

                        @Override // c.d.b.a.e.a.ss
                        public final void a(boolean z2) {
                            lk0 lk0Var2 = this.f6572b;
                            ir irVar2 = this.f6573c;
                            lk0Var2.a();
                            irVar2.q0();
                            ((pr) irVar2.L0()).n();
                        }
                    };
                    ((pr) irVarA.L0()).i = new ts(irVarA) { // from class: c.d.b.a.e.a.pz0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final ir f6782a;

                        {
                            this.f6782a = irVarA;
                        }

                        @Override // c.d.b.a.e.a.ts
                        public final void a() {
                            this.f6782a.F();
                        }
                    };
                    bg1 bg1Var = wf1Var.r;
                    irVarA.G0(bg1Var.f3707b, bg1Var.f3706a, null);
                    irVar = irVarA;
                }
                irVar.C0(true);
                if (this.i) {
                    zA = this.h.a(false);
                } else {
                    zA = false;
                }
                c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                boolean zI = c.d.b.a.a.v.b.g1.i(this.f6981a);
                if (this.i) {
                    zB = this.h.b();
                } else {
                    zB = false;
                }
                if (this.i) {
                    fC = this.h.c();
                } else {
                    fC = 0.0f;
                }
                float f = fC;
                wf1 wf1Var2 = this.f6985e;
                c.d.b.a.a.v.l lVar = new c.d.b.a.a.v.l(zA, zI, zB, f, z, wf1Var2.J, wf1Var2.K);
                bc0 bc0VarJ = nj0Var.j();
                wf1 wf1Var3 = this.f6985e;
                int i = wf1Var3.L;
                tm tmVar = this.f6984d;
                String str = wf1Var3.A;
                bg1 bg1Var2 = wf1Var3.r;
                c.d.b.a.a.v.a.p.a(context, new AdOverlayInfoParcel(bc0VarJ, irVar, i, tmVar, str, lVar, bg1Var2.f3707b, bg1Var2.f3706a, this.f6983c.f), true);
            }
            irVar = this.g;
            irVar.C0(true);
            if (this.i) {
                zA = this.h.a(false);
            } else {
                zA = false;
            }
            c.d.b.a.a.v.b.g1 g1Var2 = c.d.b.a.a.v.u.B.f3184c;
            boolean zI2 = c.d.b.a.a.v.b.g1.i(this.f6981a);
            if (this.i) {
                zB = this.h.b();
            } else {
                zB = false;
            }
            if (this.i) {
                fC = this.h.c();
            } else {
                fC = 0.0f;
            }
            float f2 = fC;
            wf1 wf1Var4 = this.f6985e;
            c.d.b.a.a.v.l lVar2 = new c.d.b.a.a.v.l(zA, zI2, zB, f2, z, wf1Var4.J, wf1Var4.K);
            bc0 bc0VarJ2 = nj0Var.j();
            wf1 wf1Var5 = this.f6985e;
            int i2 = wf1Var5.L;
            tm tmVar2 = this.f6984d;
            String str2 = wf1Var5.A;
            bg1 bg1Var3 = wf1Var5.r;
            c.d.b.a.a.v.a.p.a(context, new AdOverlayInfoParcel(bc0VarJ2, irVar, i2, tmVar2, str2, lVar2, bg1Var3.f3707b, bg1Var3.f3706a, this.f6983c.f), true);
        } catch (tr e2) {
            b.v.c.p1("", e2);
        }
    }
}
