package c.d.b.a.e.a;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class zp implements jj2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jj2 f8813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jj2 f8815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f8816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Uri f8817e;

    public zp(jj2 jj2Var, int i, jj2 jj2Var2) {
        this.f8813a = jj2Var;
        this.f8814b = i;
        this.f8815c = jj2Var2;
    }

    @Override // c.d.b.a.e.a.jj2
    public final long a(lj2 lj2Var) {
        lj2 lj2Var2;
        this.f8817e = lj2Var.f5870a;
        long j = lj2Var.f5872c;
        long j2 = this.f8814b;
        lj2 lj2Var3 = null;
        if (j >= j2) {
            lj2Var2 = null;
        } else {
            long j3 = lj2Var.f5873d;
            long jMin = j2 - j;
            if (j3 != -1) {
                jMin = Math.min(j3, jMin);
            }
            lj2Var2 = new lj2(lj2Var.f5870a, null, j, j, jMin);
        }
        long j4 = lj2Var.f5873d;
        if (j4 == -1 || lj2Var.f5872c + j4 > this.f8814b) {
            long jMax = Math.max(this.f8814b, lj2Var.f5872c);
            long j5 = lj2Var.f5873d;
            lj2Var3 = new lj2(lj2Var.f5870a, null, jMax, jMax, j5 != -1 ? Math.min(j5, (lj2Var.f5872c + j5) - this.f8814b) : -1L);
        }
        long jA = lj2Var2 != null ? this.f8813a.a(lj2Var2) : 0L;
        long jA2 = lj2Var3 != null ? this.f8815c.a(lj2Var3) : 0L;
        this.f8816d = lj2Var.f5872c;
        if (jA2 == -1) {
            return -1L;
        }
        return jA + jA2;
    }

    @Override // c.d.b.a.e.a.jj2
    public final Uri b() {
        return this.f8817e;
    }

    @Override // c.d.b.a.e.a.jj2
    public final int d(byte[] bArr, int i, int i2) {
        int i3;
        long j = this.f8816d;
        long j2 = this.f8814b;
        if (j < j2) {
            int iD = this.f8813a.d(bArr, i, (int) Math.min(i2, j2 - j));
            long j3 = this.f8816d + ((long) iD);
            this.f8816d = j3;
            i3 = iD;
            j = j3;
        } else {
            i3 = 0;
        }
        if (j < this.f8814b) {
            return i3;
        }
        int iD2 = this.f8815c.d(bArr, i + i3, i2 - i3);
        this.f8816d += (long) iD2;
        return i3 + iD2;
    }

    @Override // c.d.b.a.e.a.jj2
    public final void e() {
        this.f8813a.e();
        this.f8815c.e();
    }
}
