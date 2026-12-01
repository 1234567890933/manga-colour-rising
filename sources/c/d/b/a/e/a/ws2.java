package c.d.b.a.e.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class ws2 extends bt2<t> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ hs2 f8236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ at2 f8238e;

    public ws2(at2 at2Var, Context context, hs2 hs2Var, String str) {
        this.f8238e = at2Var;
        this.f8235b = context;
        this.f8236c = hs2Var;
        this.f8237d = str;
    }

    @Override // c.d.b.a.e.a.bt2
    public final /* bridge */ /* synthetic */ t a() {
        at2.b(this.f8235b, "search");
        return new v1();
    }

    @Override // c.d.b.a.e.a.bt2
    public final /* synthetic */ t b() {
        return this.f8238e.f3579a.c(this.f8235b, this.f8236c, this.f8237d, null, 3);
    }

    @Override // c.d.b.a.e.a.bt2
    public final t c(b0 b0Var) {
        return b0Var.N0(new c.d.b.a.c.b(this.f8235b), this.f8236c, this.f8237d, 210402000);
    }
}
