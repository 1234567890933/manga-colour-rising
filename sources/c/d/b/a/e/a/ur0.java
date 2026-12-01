package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ur0 implements wr0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, w92<wr0>> f7772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dt1 f7773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i70 f7774c;

    public ur0(Map<String, w92<wr0>> map, dt1 dt1Var, i70 i70Var) {
        this.f7772a = map;
        this.f7773b = dt1Var;
        this.f7774c = i70Var;
    }

    @Override // c.d.b.a.e.a.wr0
    public final ct1<hg1> a(final xh xhVar) {
        this.f7774c.K0(new g70(xhVar));
        ct1<hg1> xs1Var = new xs1<>(new wp0(3));
        for (String str : ((String) ct2.j.f.a(w2.I4)).split(",")) {
            final w92<wr0> w92Var = this.f7772a.get(str.trim());
            if (w92Var != null) {
                xs1Var = hu0.q(xs1Var, wp0.class, new is1(w92Var, xhVar) { // from class: c.d.b.a.e.a.sr0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final w92 f7349a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final xh f7350b;

                    {
                        this.f7349a = w92Var;
                        this.f7350b = xhVar;
                    }

                    @Override // c.d.b.a.e.a.is1
                    public final ct1 a(Object obj) {
                        w92 w92Var2 = this.f7349a;
                        return ((wr0) w92Var2.a()).a(this.f7350b);
                    }
                }, this.f7773b);
            }
        }
        xs1Var.d(new vs1(xs1Var, new tr0(this)), zm.f);
        return xs1Var;
    }
}
