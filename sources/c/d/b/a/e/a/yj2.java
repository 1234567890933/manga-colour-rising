package c.d.b.a.e.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class yj2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f8568b = new long[32];

    public final void a(long j) {
        int i = this.f8567a;
        long[] jArr = this.f8568b;
        if (i == jArr.length) {
            this.f8568b = Arrays.copyOf(jArr, i + i);
        }
        long[] jArr2 = this.f8568b;
        int i2 = this.f8567a;
        this.f8567a = i2 + 1;
        jArr2[i2] = j;
    }

    public final long b(int i) {
        if (i < 0 || i >= this.f8567a) {
            throw new IndexOutOfBoundsException(c.a.a.a.a.p(46, "Invalid index ", i, ", size is ", this.f8567a));
        }
        return this.f8568b[i];
    }
}
