package c.d.b.a.e.a;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class xw implements us1<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zw f8447a;

    public xw(zw zwVar) {
        this.f8447a = zwVar;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        zw zwVar = this.f8447a;
        ug1 ug1Var = zwVar.h;
        bl1 bl1Var = zwVar.g;
        hg1 hg1Var = zwVar.f8860e;
        wf1 wf1Var = zwVar.f;
        List<String> listB = bl1Var.b(hg1Var, wf1Var, false, "", "failure_click_attok", wf1Var.f8145c);
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        ug1Var.b(listB, true == c.d.b.a.a.v.b.g1.f(this.f8447a.f8857b) ? 2 : 1);
    }

    @Override // c.d.b.a.e.a.us1
    public final void b(String str) {
        String str2 = str;
        zw zwVar = this.f8447a;
        ug1 ug1Var = zwVar.h;
        bl1 bl1Var = zwVar.g;
        hg1 hg1Var = zwVar.f8860e;
        wf1 wf1Var = zwVar.f;
        List<String> listB = bl1Var.b(hg1Var, wf1Var, false, "", str2, wf1Var.f8145c);
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        ug1Var.b(listB, true == c.d.b.a.a.v.b.g1.f(this.f8447a.f8857b) ? 2 : 1);
    }
}
