package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class sz implements q92<la0<v70>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<e70> f7383a;

    public sz(fz fzVar, w92<e70> w92Var) {
        this.f7383a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        final e70 e70Var = ((r00) this.f7383a).f6986a.f6783a;
        return new la0(new v70(e70Var) { // from class: c.d.b.a.e.a.ez

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final e70 f4442b;

            {
                this.f4442b = e70Var;
            }

            @Override // c.d.b.a.e.a.v70
            public final void zza() {
                e70 e70Var2 = this.f4442b;
                synchronized (e70Var2) {
                    e70Var2.g = false;
                    e70Var2.N0(0L);
                }
            }
        }, zm.f);
    }
}
