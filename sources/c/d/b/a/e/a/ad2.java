package c.d.b.a.e.a;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class ad2 implements sd2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public td2 f3458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public xh2 f3461e;
    public long f;
    public boolean g = true;
    public boolean h;

    public ad2(int i) {
        this.f3457a = i;
    }

    @Override // c.d.b.a.e.a.sd2
    public final void L(int i) {
        this.f3459c = i;
    }

    @Override // c.d.b.a.e.a.sd2
    public final ad2 a() {
        return this;
    }

    @Override // c.d.b.a.e.a.sd2
    public final void b(long j) {
        this.h = false;
        this.g = false;
        v(j, false);
    }

    @Override // c.d.b.a.e.a.sd2
    public final int c() {
        return this.f3460d;
    }

    @Override // c.d.b.a.e.a.sd2
    public final void d(td2 td2Var, nd2[] nd2VarArr, xh2 xh2Var, long j, boolean z, long j2) {
        wh1.h1(this.f3460d == 0);
        this.f3458b = td2Var;
        this.f3460d = 1;
        s(z);
        wh1.h1(!this.h);
        this.f3461e = xh2Var;
        this.g = false;
        this.f = j2;
        t(nd2VarArr, j2);
        v(j, z);
    }

    @Override // c.d.b.a.e.a.sd2
    public zj2 e() {
        return null;
    }

    @Override // c.d.b.a.e.a.sd2
    public final void g() {
        wh1.h1(this.f3460d == 1);
        this.f3460d = 2;
        w();
    }

    @Override // c.d.b.a.e.a.sd2
    public final boolean h() {
        return this.g;
    }

    @Override // c.d.b.a.e.a.sd2
    public final xh2 i() {
        return this.f3461e;
    }

    @Override // c.d.b.a.e.a.sd2
    public final void j() {
        this.h = true;
    }

    @Override // c.d.b.a.e.a.sd2
    public final boolean k() {
        return this.h;
    }

    @Override // c.d.b.a.e.a.sd2
    public final void l(nd2[] nd2VarArr, xh2 xh2Var, long j) {
        wh1.h1(!this.h);
        this.f3461e = xh2Var;
        this.g = false;
        this.f = j;
        t(nd2VarArr, j);
    }

    @Override // c.d.b.a.e.a.sd2
    public final void m() {
        this.f3461e.f8384b.i.b(Integer.MIN_VALUE);
    }

    @Override // c.d.b.a.e.a.sd2
    public final void n() {
        wh1.h1(this.f3460d == 1);
        this.f3460d = 0;
        this.f3461e = null;
        this.h = false;
        z();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:99:0x022f  */
    public final int r(od2 od2Var, bf2 bf2Var, boolean z) {
        int i;
        int i2;
        byte b2;
        int iJ;
        xh2 xh2Var = this.f3461e;
        yh2 yh2Var = xh2Var.f8384b;
        int i3 = xh2Var.f8383a;
        if (yh2Var.u || yh2Var.n()) {
            i = -4;
            i2 = -3;
        } else {
            ni2 ni2VarValueAt = yh2Var.o.valueAt(i3);
            boolean z2 = yh2Var.F;
            long j = yh2Var.C;
            li2 li2Var = ni2VarValueAt.f6276a;
            nd2 nd2Var = ni2VarValueAt.g;
            ki2 ki2Var = ni2VarValueAt.f6277b;
            synchronized (li2Var) {
                if (li2Var.a()) {
                    if (!z) {
                        nd2[] nd2VarArr = li2Var.h;
                        int i4 = li2Var.k;
                        if (nd2VarArr[i4] == nd2Var) {
                            if (bf2Var.f3702c != null) {
                                long j2 = li2Var.f[i4];
                                bf2Var.f3703d = j2;
                                bf2Var.f3700a = li2Var.f5865e[i4];
                                ki2Var.f5651a = li2Var.f5864d[i4];
                                ki2Var.f5652b = li2Var.f5863c[i4];
                                ki2Var.f5654d = li2Var.g[i4];
                                li2Var.m = Math.max(li2Var.m, j2);
                                int i5 = li2Var.i - 1;
                                li2Var.i = i5;
                                int i6 = li2Var.k + 1;
                                li2Var.k = i6;
                                li2Var.j++;
                                if (i6 == li2Var.f5861a) {
                                    li2Var.k = 0;
                                    i6 = 0;
                                }
                                ki2Var.f5653c = i5 > 0 ? li2Var.f5863c[i6] : ki2Var.f5652b + ((long) ki2Var.f5651a);
                                b2 = -4;
                            } else {
                                j = j;
                                b2 = -3;
                            }
                        }
                    }
                    od2Var.f6454a = li2Var.h[li2Var.k];
                    b2 = -5;
                } else if (z2) {
                    bf2Var.f3700a = 4;
                    b2 = -4;
                } else {
                    nd2 nd2Var2 = li2Var.q;
                    if (nd2Var2 == null || (!z && nd2Var2 == nd2Var)) {
                        j = j;
                        b2 = -3;
                    } else {
                        od2Var.f6454a = nd2Var2;
                        b2 = -5;
                    }
                }
            }
            if (b2 == -5) {
                ni2VarValueAt.g = od2Var.f6454a;
                i = -4;
                i2 = -5;
            } else if (b2 != -4) {
                i = -4;
                i2 = -3;
            } else {
                if (!bf2Var.b()) {
                    if (bf2Var.f3703d < j) {
                        bf2Var.f3700a |= Integer.MIN_VALUE;
                    }
                    if (bf2Var.c(1073741824)) {
                        ki2 ki2Var2 = ni2VarValueAt.f6277b;
                        long j3 = ki2Var2.f5652b;
                        ni2VarValueAt.f6278c.a(1);
                        ni2VarValueAt.j(j3, ni2VarValueAt.f6278c.f4128a, 1);
                        long j4 = j3 + 1;
                        byte b3 = ni2VarValueAt.f6278c.f4128a[0];
                        int i7 = b3 & 128;
                        int i8 = b3 & 127;
                        ze2 ze2Var = bf2Var.f3701b;
                        if (ze2Var.f8739a == null) {
                            ze2Var.f8739a = new byte[16];
                        }
                        ni2VarValueAt.j(j4, ze2Var.f8739a, i8);
                        long j5 = j4 + ((long) i8);
                        if (i7 != 0) {
                            ni2VarValueAt.f6278c.a(2);
                            ni2VarValueAt.j(j5, ni2VarValueAt.f6278c.f4128a, 2);
                            j5 += 2;
                            iJ = ni2VarValueAt.f6278c.j();
                        } else {
                            iJ = 1;
                        }
                        ze2 ze2Var2 = bf2Var.f3701b;
                        int[] iArr = ze2Var2.f8742d;
                        if (iArr == null || iArr.length < iJ) {
                            iArr = new int[iJ];
                        }
                        int[] iArr2 = ze2Var2.f8743e;
                        if (iArr2 == null || iArr2.length < iJ) {
                            iArr2 = new int[iJ];
                        }
                        if (i7 != 0) {
                            int i9 = iJ * 6;
                            ni2VarValueAt.f6278c.a(i9);
                            ni2VarValueAt.j(j5, ni2VarValueAt.f6278c.f4128a, i9);
                            j5 += (long) i9;
                            ni2VarValueAt.f6278c.f(0);
                            for (int i10 = 0; i10 < iJ; i10++) {
                                iArr[i10] = ni2VarValueAt.f6278c.j();
                                iArr2[i10] = ni2VarValueAt.f6278c.n();
                            }
                        } else {
                            iArr[0] = 0;
                            iArr2[0] = ki2Var2.f5651a - ((int) (j5 - ki2Var2.f5652b));
                        }
                        qf2 qf2Var = ki2Var2.f5654d;
                        ze2 ze2Var3 = bf2Var.f3701b;
                        byte[] bArr = qf2Var.f6866a;
                        byte[] bArr2 = ze2Var3.f8739a;
                        ze2Var3.f = iJ;
                        ze2Var3.f8742d = iArr;
                        ze2Var3.f8743e = iArr2;
                        ze2Var3.f8740b = bArr;
                        ze2Var3.f8739a = bArr2;
                        ze2Var3.f8741c = 1;
                        int i11 = hk2.f5025a;
                        if (i11 >= 16) {
                            MediaCodec.CryptoInfo cryptoInfo = ze2Var3.g;
                            cryptoInfo.numSubSamples = iJ;
                            cryptoInfo.numBytesOfClearData = iArr;
                            cryptoInfo.numBytesOfEncryptedData = iArr2;
                            cryptoInfo.key = bArr;
                            cryptoInfo.iv = bArr2;
                            cryptoInfo.mode = 1;
                            if (i11 >= 24) {
                                ye2 ye2Var = ze2Var3.h;
                                ye2Var.f8545b.set(0, 0);
                                ye2Var.f8544a.setPattern(ye2Var.f8545b);
                            }
                        }
                        long j6 = ki2Var2.f5652b;
                        int i12 = (int) (j5 - j6);
                        ki2Var2.f5652b = j6 + ((long) i12);
                        ki2Var2.f5651a -= i12;
                    }
                    int i13 = ni2VarValueAt.f6277b.f5651a;
                    ByteBuffer byteBuffer = bf2Var.f3702c;
                    if (byteBuffer == null) {
                        bf2Var.d(i13);
                        throw null;
                    }
                    int iCapacity = byteBuffer.capacity();
                    int iPosition = bf2Var.f3702c.position() + i13;
                    if (iCapacity < iPosition) {
                        bf2Var.d(iPosition);
                        throw null;
                    }
                    ki2 ki2Var3 = ni2VarValueAt.f6277b;
                    long j7 = ki2Var3.f5652b;
                    ByteBuffer byteBuffer2 = bf2Var.f3702c;
                    int i14 = ki2Var3.f5651a;
                    ni2VarValueAt.k(j7);
                    while (i14 > 0) {
                        int i15 = (int) (j7 - ni2VarValueAt.f6280e.f6065a);
                        int iMin = Math.min(i14, 65536 - i15);
                        gj2 gj2Var = ni2VarValueAt.f6280e.f6068d;
                        byteBuffer2.put(gj2Var.f4793a, i15, iMin);
                        j7 += (long) iMin;
                        i14 -= iMin;
                        if (j7 == ni2VarValueAt.f6280e.f6066b) {
                            ni2VarValueAt.k.b(gj2Var);
                            mi2 mi2Var = ni2VarValueAt.f6280e;
                            mi2Var.f6068d = null;
                            ni2VarValueAt.f6280e = mi2Var.f6069e;
                        }
                    }
                    ni2VarValueAt.k(ni2VarValueAt.f6277b.f5653c);
                }
                i = -4;
                i2 = -4;
            }
        }
        if (i2 == i) {
            if (bf2Var.b()) {
                this.g = true;
                if (this.h) {
                    return i;
                }
                return -3;
            }
            bf2Var.f3703d += this.f;
        } else if (i2 == -5) {
            nd2 nd2Var3 = od2Var.f6454a;
            long j8 = nd2Var3.x;
            if (j8 != Long.MAX_VALUE) {
                od2Var.f6454a = new nd2(nd2Var3.f6247b, nd2Var3.f, nd2Var3.g, nd2Var3.f6249d, nd2Var3.f6248c, nd2Var3.h, nd2Var3.k, nd2Var3.l, nd2Var3.m, nd2Var3.n, nd2Var3.o, nd2Var3.q, nd2Var3.p, nd2Var3.r, nd2Var3.s, nd2Var3.t, nd2Var3.u, nd2Var3.v, nd2Var3.w, nd2Var3.y, nd2Var3.z, nd2Var3.A, j8 + this.f, nd2Var3.i, nd2Var3.j, nd2Var3.f6250e);
                return -5;
            }
        }
        return i2;
    }

    public abstract void s(boolean z);

    public void t(nd2[] nd2VarArr, long j) {
    }

    @Override // c.d.b.a.e.a.sd2
    public final void u() {
        wh1.h1(this.f3460d == 2);
        this.f3460d = 1;
        y();
    }

    public abstract void v(long j, boolean z);

    public abstract void w();

    public abstract void y();

    public abstract void z();

    @Override // c.d.b.a.e.a.sd2
    public final int zza() {
        return this.f3457a;
    }
}
