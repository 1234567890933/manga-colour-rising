package c.d.b.a.e.a;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class hj2 implements jj2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Uri f5014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5016d;

    public hj2(byte[] bArr) {
        wh1.Y(bArr.length > 0);
        this.f5013a = bArr;
    }

    @Override // c.d.b.a.e.a.jj2
    public final long a(lj2 lj2Var) throws IOException {
        this.f5014b = lj2Var.f5870a;
        long j = lj2Var.f5872c;
        int i = (int) j;
        this.f5015c = i;
        long j2 = lj2Var.f5873d;
        int length = (int) (j2 == -1 ? ((long) this.f5013a.length) - j : j2);
        this.f5016d = length;
        if (length > 0 && i + length <= this.f5013a.length) {
            return length;
        }
        byte[] bArr = this.f5013a;
        StringBuilder sb = new StringBuilder(77);
        sb.append("Unsatisfiable range: [");
        sb.append(i);
        sb.append(", ");
        sb.append(j2);
        sb.append("], length: ");
        sb.append(bArr.length);
        throw new IOException(sb.toString());
    }

    @Override // c.d.b.a.e.a.jj2
    public final Uri b() {
        return this.f5014b;
    }

    @Override // c.d.b.a.e.a.jj2
    public final int d(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f5016d;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        System.arraycopy(this.f5013a, this.f5015c, bArr, i, iMin);
        this.f5015c += iMin;
        this.f5016d -= iMin;
        return iMin;
    }

    @Override // c.d.b.a.e.a.jj2
    public final void e() {
        this.f5014b = null;
    }
}
