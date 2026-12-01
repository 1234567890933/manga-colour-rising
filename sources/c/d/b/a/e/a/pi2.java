package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class pi2 extends xd2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f6681d = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6683c;

    public pi2(long j) {
        this.f6682b = j;
        this.f6683c = j;
    }

    @Override // c.d.b.a.e.a.xd2
    public final int a() {
        return 1;
    }

    @Override // c.d.b.a.e.a.xd2
    public final wd2 b(int i, wd2 wd2Var, boolean z, long j) {
        wh1.I0(i, 1);
        wd2Var.f8132a = this.f6683c;
        return wd2Var;
    }

    @Override // c.d.b.a.e.a.xd2
    public final int c() {
        return 1;
    }

    @Override // c.d.b.a.e.a.xd2
    public final vd2 d(int i, vd2 vd2Var, boolean z) {
        wh1.I0(i, 1);
        Object obj = z ? f6681d : null;
        long j = this.f6682b;
        vd2Var.f7904a = obj;
        vd2Var.f7905b = obj;
        vd2Var.f7906c = j;
        return vd2Var;
    }

    @Override // c.d.b.a.e.a.xd2
    public final int e(Object obj) {
        return f6681d.equals(obj) ? 0 : -1;
    }
}
