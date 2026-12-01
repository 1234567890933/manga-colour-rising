package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class iv0<DelegateT, AdapterT> implements hv0<AdapterT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hv0<DelegateT> f5273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tp1<DelegateT, AdapterT> f5274b;

    public iv0(hv0<DelegateT> hv0Var, tp1<DelegateT, AdapterT> tp1Var) {
        this.f5273a = hv0Var;
        this.f5274b = tp1Var;
    }

    @Override // c.d.b.a.e.a.hv0
    public final boolean a(hg1 hg1Var, wf1 wf1Var) {
        return this.f5273a.a(hg1Var, wf1Var);
    }

    @Override // c.d.b.a.e.a.hv0
    public final ct1<AdapterT> b(hg1 hg1Var, wf1 wf1Var) {
        return hu0.t(this.f5273a.b(hg1Var, wf1Var), this.f5274b, zm.f8791a);
    }
}
