package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class hf2 implements pf2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f4979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f4980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4981c;

    public hf2(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f4979a = jArr;
        this.f4980b = jArr3;
        int length = iArr.length;
        if (length <= 0) {
            this.f4981c = 0L;
        } else {
            int i = length - 1;
            this.f4981c = jArr2[i] + jArr3[i];
        }
    }

    @Override // c.d.b.a.e.a.pf2
    public final long a() {
        return this.f4981c;
    }

    @Override // c.d.b.a.e.a.pf2
    public final long f(long j) {
        return this.f4979a[hk2.c(this.f4980b, j, true, true)];
    }

    @Override // c.d.b.a.e.a.pf2
    public final boolean zza() {
        return true;
    }
}
