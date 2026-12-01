package c.d.b.a.e.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class vs2 extends bt2<t> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ hs2 f8021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xc f8023e;
    public final /* synthetic */ at2 f;

    public vs2(at2 at2Var, Context context, hs2 hs2Var, String str, xc xcVar) {
        this.f = at2Var;
        this.f8020b = context;
        this.f8021c = hs2Var;
        this.f8022d = str;
        this.f8023e = xcVar;
    }

    @Override // c.d.b.a.e.a.bt2
    public final /* bridge */ /* synthetic */ t a() {
        at2.b(this.f8020b, "banner");
        return new v1();
    }

    @Override // c.d.b.a.e.a.bt2
    public final /* synthetic */ t b() {
        return this.f.f3579a.c(this.f8020b, this.f8021c, this.f8022d, this.f8023e, 1);
    }

    @Override // c.d.b.a.e.a.bt2
    public final t c(b0 b0Var) {
        return b0Var.H0(new c.d.b.a.c.b(this.f8020b), this.f8021c, this.f8022d, this.f8023e, 210402000);
    }
}
