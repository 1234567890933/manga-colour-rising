package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class h01 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4892a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kv0 f4893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ dn f4894c;

    public h01(i01 i01Var, kv0 kv0Var, dn dnVar) {
        this.f4893b = kv0Var;
        this.f4894c = dnVar;
    }

    public final void a(int i) {
        if (this.f4892a) {
            return;
        }
        b(new xr2(i, i01.c(this.f4893b.f5729a, i), "undefined", null, null));
    }

    public final void b(xr2 xr2Var) {
        this.f4894c.b(new lv0(true == ((Boolean) ct2.j.f.a(w2.b3)).booleanValue() ? 3 : 1, xr2Var));
    }
}
