package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class eg2 implements cg2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dk2 f4327c;

    public eg2(ag2 ag2Var) {
        dk2 dk2Var = ag2Var.P0;
        this.f4327c = dk2Var;
        dk2Var.f(12);
        this.f4325a = dk2Var.n();
        this.f4326b = dk2Var.n();
    }

    @Override // c.d.b.a.e.a.cg2
    public final int a() {
        int i = this.f4325a;
        return i == 0 ? this.f4327c.n() : i;
    }

    @Override // c.d.b.a.e.a.cg2
    public final boolean b() {
        return this.f4325a != 0;
    }

    @Override // c.d.b.a.e.a.cg2
    public final int zza() {
        return this.f4326b;
    }
}
