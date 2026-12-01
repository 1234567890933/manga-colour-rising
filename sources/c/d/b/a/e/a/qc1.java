package c.d.b.a.e.a;

import c.d.b.a.e.a.b40;
import c.d.b.a.e.a.x00;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class qc1<R extends b40<AdT>, AdT extends x00> implements pd1<R, zh1<AdT>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public R f6849a;

    @Override // c.d.b.a.e.a.pd1
    public final ct1<zh1<AdT>> a(qd1 qd1Var, od1<R> od1Var) {
        a40<R> a40VarA = od1Var.a(qd1Var.f6853b);
        a40VarA.c(new ud1());
        R rD = a40VarA.d();
        this.f6849a = rD;
        final b20 b20VarB = rD.b();
        final zh1 zh1Var = new zh1();
        xh xhVar = qd1Var.f6852a;
        qs1 qs1VarX = qs1.x(xhVar != null ? b20VarB.a(hu0.a(xhVar)) : b20VarB.b());
        is1 is1Var = new is1(this, zh1Var, b20VarB) { // from class: c.d.b.a.e.a.oc1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final zh1 f6446a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final b20 f6447b;

            {
                this.f6446a = zh1Var;
                this.f6447b = b20VarB;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                zh1 zh1Var2 = this.f6446a;
                b20 b20Var = this.f6447b;
                hg1 hg1Var = (hg1) obj;
                zh1Var2.f8760b = hg1Var;
                Iterator<wf1> it = hg1Var.f4989b.f4769a.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Iterator<String> it2 = it.next().f8143a.iterator();
                    while (it2.hasNext()) {
                        if (!it2.next().contains("FirstPartyRenderer")) {
                            return hu0.a(null);
                        }
                        z = true;
                    }
                }
                if (z) {
                    return b20Var.c(hu0.a(hg1Var));
                }
                return hu0.a(null);
            }
        };
        ns1 ns1Var = ns1.INSTANCE;
        return hu0.t(hu0.s(qs1VarX, is1Var, ns1Var), new tp1(zh1Var) { // from class: c.d.b.a.e.a.pc1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final zh1 f6649a;

            {
                this.f6649a = zh1Var;
            }

            @Override // c.d.b.a.e.a.tp1
            public final Object a(Object obj) {
                zh1 zh1Var2 = this.f6649a;
                zh1Var2.f8761c = (AdT) obj;
                return zh1Var2;
            }
        }, ns1Var);
    }

    @Override // c.d.b.a.e.a.pd1
    public final /* bridge */ /* synthetic */ Object b() {
        return this.f6849a;
    }
}
