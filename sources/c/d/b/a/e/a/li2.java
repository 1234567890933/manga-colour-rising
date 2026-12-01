package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class li2 {
    public int i;
    public int j;
    public int k;
    public int l;
    public nd2 q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5861a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f5862b = new int[1000];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f5863c = new long[1000];
    public long[] f = new long[1000];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f5865e = new int[1000];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f5864d = new int[1000];
    public qf2[] g = new qf2[1000];
    public nd2[] h = new nd2[1000];
    public long m = Long.MIN_VALUE;
    public long n = Long.MIN_VALUE;
    public boolean p = true;
    public boolean o = true;

    public final synchronized boolean a() {
        return this.i != 0;
    }

    public final synchronized void b(long j, int i, long j2, int i2, qf2 qf2Var) {
        if (this.o) {
            if ((i & 1) == 0) {
                return;
            } else {
                this.o = false;
            }
        }
        wh1.h1(!this.p);
        synchronized (this) {
            this.n = Math.max(this.n, j);
            long[] jArr = this.f;
            int i3 = this.l;
            jArr[i3] = j;
            long[] jArr2 = this.f5863c;
            jArr2[i3] = j2;
            this.f5864d[i3] = i2;
            this.f5865e[i3] = i;
            this.g[i3] = qf2Var;
            this.h[i3] = this.q;
            this.f5862b[i3] = 0;
            int i4 = this.i + 1;
            this.i = i4;
            int i5 = this.f5861a;
            if (i4 != i5) {
                int i6 = i3 + 1;
                this.l = i6;
                if (i6 == i5) {
                    this.l = 0;
                    return;
                }
                return;
            }
            int i7 = i5 + 1000;
            int[] iArr = new int[i7];
            long[] jArr3 = new long[i7];
            long[] jArr4 = new long[i7];
            int[] iArr2 = new int[i7];
            int[] iArr3 = new int[i7];
            qf2[] qf2VarArr = new qf2[i7];
            nd2[] nd2VarArr = new nd2[i7];
            int i8 = this.k;
            int i9 = i5 - i8;
            System.arraycopy(jArr2, i8, jArr3, 0, i9);
            System.arraycopy(this.f, this.k, jArr4, 0, i9);
            System.arraycopy(this.f5865e, this.k, iArr2, 0, i9);
            System.arraycopy(this.f5864d, this.k, iArr3, 0, i9);
            System.arraycopy(this.g, this.k, qf2VarArr, 0, i9);
            System.arraycopy(this.h, this.k, nd2VarArr, 0, i9);
            System.arraycopy(this.f5862b, this.k, iArr, 0, i9);
            int i10 = this.k;
            System.arraycopy(this.f5863c, 0, jArr3, i9, i10);
            System.arraycopy(this.f, 0, jArr4, i9, i10);
            System.arraycopy(this.f5865e, 0, iArr2, i9, i10);
            System.arraycopy(this.f5864d, 0, iArr3, i9, i10);
            System.arraycopy(this.g, 0, qf2VarArr, i9, i10);
            System.arraycopy(this.h, 0, nd2VarArr, i9, i10);
            System.arraycopy(this.f5862b, 0, iArr, i9, i10);
            this.f5863c = jArr3;
            this.f = jArr4;
            this.f5865e = iArr2;
            this.f5864d = iArr3;
            this.g = qf2VarArr;
            this.h = nd2VarArr;
            this.f5862b = iArr;
            this.k = 0;
            int i11 = this.f5861a;
            this.l = i11;
            this.i = i11;
            this.f5861a = i7;
        }
    }
}
