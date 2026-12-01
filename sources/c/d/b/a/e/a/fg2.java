package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class fg2 implements cg2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dk2 f4550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4554e;

    public fg2(ag2 ag2Var) {
        dk2 dk2Var = ag2Var.P0;
        this.f4550a = dk2Var;
        dk2Var.f(12);
        this.f4552c = dk2Var.n() & 255;
        this.f4551b = dk2Var.n();
    }

    @Override // c.d.b.a.e.a.cg2
    public final int a() {
        int i = this.f4552c;
        if (i == 8) {
            return this.f4550a.i();
        }
        if (i == 16) {
            return this.f4550a.j();
        }
        int i2 = this.f4553d;
        this.f4553d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.f4554e & 15;
        }
        int i3 = this.f4550a.i();
        this.f4554e = i3;
        return (i3 & 240) >> 4;
    }

    @Override // c.d.b.a.e.a.cg2
    public final boolean b() {
        return false;
    }

    @Override // c.d.b.a.e.a.cg2
    public final int zza() {
        return this.f4551b;
    }
}
