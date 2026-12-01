package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ws {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8228c;

    public ws(int i, int i2, int i3) {
        this.f8226a = i;
        this.f8228c = i2;
        this.f8227b = i3;
    }

    public static ws a(hs2 hs2Var) {
        if (hs2Var.f5076e) {
            return new ws(3, 0, 0);
        }
        if (hs2Var.j) {
            return new ws(2, 0, 0);
        }
        return hs2Var.i ? b() : c(hs2Var.g, hs2Var.f5075d);
    }

    public static ws b() {
        return new ws(0, 0, 0);
    }

    public static ws c(int i, int i2) {
        return new ws(1, i, i2);
    }

    public final boolean d() {
        return this.f8226a == 3;
    }
}
