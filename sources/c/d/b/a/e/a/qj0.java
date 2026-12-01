package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class qj0 implements q92<hv0<mj0>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<i01<mj0, zg1, fx0>> f6888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<i01<mj0, zg1, ex0>> f6889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<mg1> f6890c;

    public qj0(w92<i01<mj0, zg1, fx0>> w92Var, w92<i01<mj0, zg1, ex0>> w92Var2, w92<mg1> w92Var3) {
        this.f6888a = w92Var;
        this.f6889b = w92Var2;
        this.f6890c = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final /* bridge */ /* synthetic */ Object a() {
        w92<i01<mj0, zg1, fx0>> w92Var = this.f6888a;
        w92<i01<mj0, zg1, ex0>> w92Var2 = this.f6889b;
        int i = ((i40) this.f6890c).b().o.f4102a;
        int i2 = i - 1;
        if (i != 0) {
            return i2 != 0 ? ((j01) w92Var2).a() : ((j01) w92Var).a();
        }
        throw null;
    }
}
