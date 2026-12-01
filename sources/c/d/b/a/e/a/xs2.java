package c.d.b.a.e.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class xs2 extends bt2<t> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ hs2 f8431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xc f8433e;
    public final /* synthetic */ at2 f;

    public xs2(at2 at2Var, Context context, hs2 hs2Var, String str, xc xcVar) {
        this.f = at2Var;
        this.f8430b = context;
        this.f8431c = hs2Var;
        this.f8432d = str;
        this.f8433e = xcVar;
    }

    @Override // c.d.b.a.e.a.bt2
    public final /* bridge */ /* synthetic */ t a() {
        at2.b(this.f8430b, "interstitial");
        return new v1();
    }

    @Override // c.d.b.a.e.a.bt2
    public final /* synthetic */ t b() {
        return this.f.f3579a.c(this.f8430b, this.f8431c, this.f8432d, this.f8433e, 2);
    }

    @Override // c.d.b.a.e.a.bt2
    public final t c(b0 b0Var) {
        return b0Var.A1(new c.d.b.a.c.b(this.f8430b), this.f8431c, this.f8432d, this.f8433e, 210402000);
    }
}
