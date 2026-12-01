package c.d.b.a.e.a;

import android.content.Context;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class q11 extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ct f6791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final lg1 f6792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final te0 f6793e;
    public g f;

    public q11(ct ctVar, Context context, String str) {
        lg1 lg1Var = new lg1();
        this.f6792d = lg1Var;
        this.f6793e = new te0();
        this.f6791c = ctVar;
        lg1Var.f5847c = str;
        this.f6790b = context;
    }

    @Override // c.d.b.a.e.a.p
    public final void C1(g gVar) {
        this.f = gVar;
    }

    @Override // c.d.b.a.e.a.p
    public final void M2(c.d.b.a.a.t.a aVar) {
        lg1 lg1Var = this.f6792d;
        lg1Var.j = aVar;
        if (aVar != null) {
            lg1Var.f5849e = aVar.f2986b;
        }
    }

    @Override // c.d.b.a.e.a.p
    public final void O2(r6 r6Var) {
        this.f6793e.f7470c = r6Var;
    }

    @Override // c.d.b.a.e.a.p
    public final void X1(String str, l6 l6Var, i6 i6Var) {
        te0 te0Var = this.f6793e;
        te0Var.f.put(str, l6Var);
        if (i6Var != null) {
            te0Var.g.put(str, i6Var);
        }
    }

    @Override // c.d.b.a.e.a.p
    public final m c() {
        te0 te0Var = this.f6793e;
        Objects.requireNonNull(te0Var);
        ue0 ue0Var = new ue0(te0Var);
        lg1 lg1Var = this.f6792d;
        ArrayList<String> arrayList = new ArrayList<>();
        if (ue0Var.f7670c != null) {
            arrayList.add(Integer.toString(6));
        }
        if (ue0Var.f7668a != null) {
            arrayList.add(Integer.toString(1));
        }
        if (ue0Var.f7669b != null) {
            arrayList.add(Integer.toString(2));
        }
        if (ue0Var.f.f1180d > 0) {
            arrayList.add(Integer.toString(3));
        }
        if (ue0Var.f7672e != null) {
            arrayList.add(Integer.toString(7));
        }
        lg1Var.f = arrayList;
        lg1 lg1Var2 = this.f6792d;
        ArrayList<String> arrayList2 = new ArrayList<>(ue0Var.f.f1180d);
        int i = 0;
        while (true) {
            b.f.h<String, l6> hVar = ue0Var.f;
            if (i >= hVar.f1180d) {
                break;
            }
            arrayList2.add(hVar.h(i));
            i++;
        }
        lg1Var2.g = arrayList2;
        lg1 lg1Var3 = this.f6792d;
        if (lg1Var3.f5846b == null) {
            lg1Var3.f5846b = hs2.t();
        }
        return new r11(this.f6790b, this.f6791c, this.f6792d, ue0Var, this.f);
    }

    @Override // c.d.b.a.e.a.p
    public final void c1(c0 c0Var) {
        this.f6792d.r = c0Var;
    }

    @Override // c.d.b.a.e.a.p
    public final void f2(d6 d6Var) {
        this.f6793e.f7469b = d6Var;
    }

    @Override // c.d.b.a.e.a.p
    public final void m3(v9 v9Var) {
        lg1 lg1Var = this.f6792d;
        lg1Var.n = v9Var;
        lg1Var.f5848d = new d2(false, true, false);
    }

    @Override // c.d.b.a.e.a.p
    public final void r3(b5 b5Var) {
        this.f6792d.h = b5Var;
    }

    @Override // c.d.b.a.e.a.p
    public final void u1(o6 o6Var, hs2 hs2Var) {
        this.f6793e.f7471d = o6Var;
        this.f6792d.f5846b = hs2Var;
    }

    @Override // c.d.b.a.e.a.p
    public final void v3(f6 f6Var) {
        this.f6793e.f7468a = f6Var;
    }

    @Override // c.d.b.a.e.a.p
    public final void w3(c.d.b.a.a.t.f fVar) {
        lg1 lg1Var = this.f6792d;
        lg1Var.k = fVar;
        if (fVar != null) {
            lg1Var.f5849e = fVar.f2998b;
            lg1Var.l = fVar.f2999c;
        }
    }

    @Override // c.d.b.a.e.a.p
    public final void y2(ca caVar) {
        this.f6793e.f7472e = caVar;
    }
}
