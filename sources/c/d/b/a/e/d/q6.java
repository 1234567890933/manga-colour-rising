package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class q6 implements c6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e6 f9127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f9129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9130d;

    public q6(e6 e6Var, String str, Object[] objArr) {
        this.f9127a = e6Var;
        this.f9128b = str;
        this.f9129c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f9130d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.f9130d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    @Override // c.d.b.a.e.d.c6
    public final boolean a() {
        return (this.f9130d & 2) == 2;
    }

    @Override // c.d.b.a.e.d.c6
    public final e6 b() {
        return this.f9127a;
    }

    @Override // c.d.b.a.e.d.c6
    public final int zza() {
        return (this.f9130d & 1) == 1 ? 1 : 2;
    }
}
