package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class sc0 implements a10<e10> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, hv0<e10>> f7249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, hv0<fe0>> f7250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, vx0<fe0>> f7251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<a10<yy>> f7252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ue0 f7253e;

    public sc0(Map<String, hv0<e10>> map, Map<String, hv0<fe0>> map2, Map<String, vx0<fe0>> map3, w92<a10<yy>> w92Var, ue0 ue0Var) {
        this.f7249a = map;
        this.f7250b = map2;
        this.f7251c = map3;
        this.f7252d = w92Var;
        this.f7253e = ue0Var;
    }

    @Override // c.d.b.a.e.a.a10
    public final hv0<e10> a(int i, String str) {
        hv0<yy> hv0VarA;
        tp1 tp1Var = d10.f4018a;
        hv0<e10> hv0Var = this.f7249a.get(str);
        if (hv0Var != null) {
            return hv0Var;
        }
        if (i == 1) {
            if (this.f7253e.f7671d == null || (hv0VarA = this.f7252d.a().a(i, str)) == null) {
                return null;
            }
            return new iv0(hv0VarA, tp1Var);
        }
        if (i != 4) {
            return null;
        }
        vx0<fe0> vx0Var = this.f7251c.get(str);
        if (vx0Var != null) {
            return new iv0(vx0Var, c10.f3825a);
        }
        hv0<fe0> hv0Var2 = this.f7250b.get(str);
        if (hv0Var2 == null) {
            return null;
        }
        return new iv0(hv0Var2, tp1Var);
    }
}
