package c.d.b.a.e.a;

import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes.dex */
public final class db1 implements c31<jy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ eb1 f4074a;

    public db1(eb1 eb1Var) {
        this.f4074a = eb1Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0064  */
    /* JADX WARN: Code duplicated, block: B:12:0x0066  */
    /* JADX WARN: Code duplicated, block: B:15:0x006b  */
    /* JADX WARN: Code duplicated, block: B:16:0x006d  */
    /* JADX WARN: Code duplicated, block: B:19:0x008a  */
    /* JADX WARN: Code duplicated, block: B:20:0x008d  */
    /* JADX WARN: Code duplicated, block: B:26:0x009e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:9:0x0041  */
    /* JADX WARN: Instruction removed from duplicated block: B:9:0x0041, please report this as an issue */
    @Override // c.d.b.a.e.a.c31
    public final void b(jy jyVar) {
        boolean zC;
        int iIntValue;
        int i;
        int i2;
        int i3;
        ir irVar;
        boolean z;
        jy jyVar2 = jyVar;
        jy jyVar3 = this.f4074a.l;
        if (jyVar3 != null) {
            jyVar3.b();
        }
        eb1 eb1Var = this.f4074a;
        eb1Var.l = jyVar2;
        eb1Var.f4293d.removeAllViews();
        this.f4074a.f4293d.addView(jyVar2.i, c.d.b.a.a.v.u.B.f3186e.j());
        if (jyVar2.m) {
            eb1 eb1Var2 = this.f4074a;
            zC = jyVar2.c();
            iIntValue = ((Integer) ct2.j.f.a(w2.H2)).intValue();
            c.d.b.a.a.v.a.s sVar = new c.d.b.a.a.v.a.s();
            sVar.f3037d = 50;
            if (true != zC) {
                i = 0;
            } else {
                i = iIntValue;
            }
            sVar.f3034a = i;
            if (true != zC) {
                i2 = iIntValue;
            } else {
                i2 = 0;
            }
            sVar.f3035b = i2;
            sVar.f3036c = iIntValue;
            c.d.b.a.a.v.a.t tVar = new c.d.b.a.a.v.a.t(eb1Var2.f4292c, sVar, eb1Var2);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(10);
            if (true != jyVar2.c()) {
                i3 = 9;
            } else {
                i3 = 11;
            }
            layoutParams.addRule(i3);
            irVar = jyVar2.j;
            if (irVar == null) {
                z = false;
            } else {
                z = false;
            }
            if (z) {
            }
            tVar.f3038b.setVisibility((z || jyVar2.n) ? false : true ? 8 : 0);
            this.f4074a.f4293d.addView(tVar, layoutParams);
        } else {
            if (this.f4074a.i.f7521d < ((Integer) ct2.j.f.a(w2.W2)).intValue()) {
                eb1 eb1Var3 = this.f4074a;
                zC = jyVar2.c();
                iIntValue = ((Integer) ct2.j.f.a(w2.H2)).intValue();
                c.d.b.a.a.v.a.s sVar2 = new c.d.b.a.a.v.a.s();
                sVar2.f3037d = 50;
                if (true != zC) {
                    i = 0;
                } else {
                    i = iIntValue;
                }
                sVar2.f3034a = i;
                if (true != zC) {
                    i2 = iIntValue;
                } else {
                    i2 = 0;
                }
                sVar2.f3035b = i2;
                sVar2.f3036c = iIntValue;
                c.d.b.a.a.v.a.t tVar2 = new c.d.b.a.a.v.a.t(eb1Var3.f4292c, sVar2, eb1Var3);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(10);
                if (true != jyVar2.c()) {
                    i3 = 9;
                } else {
                    i3 = 11;
                }
                layoutParams2.addRule(i3);
                irVar = jyVar2.j;
                if (irVar == null && irVar.i0()) {
                    z = true;
                } else {
                    z = false;
                }
                tVar2.f3038b.setVisibility((z || jyVar2.n) ? false : true ? 8 : 0);
                this.f4074a.f4293d.addView(tVar2, layoutParams2);
            }
        }
        eb1 eb1Var4 = this.f4074a;
        ir irVar2 = jyVar2.j;
        if (irVar2 != null) {
            irVar2.V(eb1Var4);
        }
        eb1 eb1Var5 = this.f4074a;
        eb1Var5.f4293d.setMinimumHeight(eb1.D3(eb1Var5).f5075d);
        eb1 eb1Var6 = this.f4074a;
        eb1Var6.f4293d.setMinimumWidth(eb1.D3(eb1Var6).g);
        this.f4074a.h.b(new uy(jyVar2, this.f4074a));
        jyVar2.a();
    }

    @Override // c.d.b.a.e.a.c31
    public final void zza() {
        this.f4074a.l = null;
    }
}
