package c.d.b.a.e.a;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Stack;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class lg2 implements jf2 {
    public static final int v = hk2.g("seig");
    public static final byte[] w = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public int i;
    public int j;
    public long k;
    public int l;
    public dk2 m;
    public long n;
    public jg2 p;
    public int q;
    public int r;
    public int s;
    public yh2 t;
    public boolean u;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dk2 f5854e = new dk2(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dk2 f5851b = new dk2(ak2.f3511a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dk2 f5852c = new dk2(5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dk2 f5853d = new dk2(1);
    public final byte[] f = new byte[16];
    public final Stack<zf2> g = new Stack<>();
    public final LinkedList<ig2> h = new LinkedList<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<jg2> f5850a = new SparseArray<>();
    public long o = -9223372036854775807L;

    public lg2(int i) {
        a();
    }

    public static void g(dk2 dk2Var, int i, sg2 sg2Var) throws qd2 {
        dk2Var.f(i + 8);
        int iL = dk2Var.l();
        int i2 = bg2.f3710b;
        int i3 = iL & 16777215;
        if ((i3 & 1) != 0) {
            throw new qd2("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (i3 & 2) != 0;
        int iN = dk2Var.n();
        int i4 = sg2Var.f7285e;
        if (iN != i4) {
            throw new qd2(c.a.a.a.a.p(41, "Length mismatch: ", iN, ", ", i4));
        }
        Arrays.fill(sg2Var.m, 0, iN, z);
        sg2Var.a(dk2Var.c());
        dk2Var.h(sg2Var.p.f4128a, 0, sg2Var.o);
        sg2Var.p.f(0);
        sg2Var.q = false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    public static ff2 h(List<ag2> list) {
        Pair pairCreate;
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ag2 ag2Var = list.get(i);
            int i2 = ag2Var.f3714a;
            int i3 = bg2.V;
            if (i2 == i3) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = ag2Var.P0.f4128a;
                dk2 dk2Var = new dk2(bArr);
                if (dk2Var.f4130c < 32) {
                    pairCreate = null;
                } else {
                    dk2Var.f(0);
                    if (dk2Var.l() == dk2Var.c() + 4 && dk2Var.l() == i3) {
                        int iL = (dk2Var.l() >> 24) & 255;
                        if (iL > 1) {
                            StringBuilder sb = new StringBuilder(37);
                            sb.append("Unsupported pssh version: ");
                            sb.append(iL);
                            Log.w("PsshAtomUtil", sb.toString());
                        } else {
                            UUID uuid = new UUID(dk2Var.m(), dk2Var.m());
                            if (iL == 1) {
                                dk2Var.g(dk2Var.n() * 16);
                            }
                            int iN = dk2Var.n();
                            if (iN == dk2Var.c()) {
                                byte[] bArr2 = new byte[iN];
                                System.arraycopy(dk2Var.f4128a, dk2Var.f4129b, bArr2, 0, iN);
                                dk2Var.f4129b += iN;
                                pairCreate = Pair.create(uuid, bArr2);
                            }
                        }
                        pairCreate = null;
                    } else {
                        pairCreate = null;
                    }
                }
                UUID uuid2 = pairCreate == null ? null : (UUID) pairCreate.first;
                if (uuid2 == null) {
                    Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new ef2(uuid2, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new ff2(false, (ef2[]) arrayList.toArray(new ef2[arrayList.size()]));
    }

    public final void a() {
        this.i = 0;
        this.l = 0;
    }

    @Override // c.d.b.a.e.a.jf2
    public final void b(long j, long j2) {
        int size = this.f5850a.size();
        for (int i = 0; i < size; i++) {
            this.f5850a.valueAt(i).a();
        }
        this.h.clear();
        this.g.clear();
        a();
    }

    @Override // c.d.b.a.e.a.jf2
    public final void c(yh2 yh2Var) {
        this.t = yh2Var;
    }

    @Override // c.d.b.a.e.a.jf2
    public final boolean d(if2 if2Var) {
        return pg2.a(if2Var, true);
    }

    @Override // c.d.b.a.e.a.jf2
    public final int e(if2 if2Var, mf2 mf2Var) throws InterruptedException, qd2, EOFException {
        rg2 rg2Var;
        qf2 qf2Var;
        int i;
        int i2;
        long j;
        long jO;
        long jO2;
        while (true) {
            int i3 = this.i;
            int i4 = 0;
            if (i3 == 0) {
                if (this.l == 0) {
                    if (!if2Var.a(this.f5854e.f4128a, 0, 8, true)) {
                        return -1;
                    }
                    this.l = 8;
                    this.f5854e.f(0);
                    this.k = this.f5854e.k();
                    this.j = this.f5854e.l();
                }
                long jO3 = this.k;
                if (jO3 == 1) {
                    if2Var.a(this.f5854e.f4128a, 8, 8, false);
                    this.l += 8;
                    jO3 = this.f5854e.o();
                    this.k = jO3;
                }
                long j2 = this.l;
                if (jO3 < j2) {
                    throw new qd2("Atom size less than header length (unsupported).");
                }
                long j3 = if2Var.f5175c - j2;
                if (this.j == bg2.L) {
                    int size = this.f5850a.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        sg2 sg2Var = this.f5850a.valueAt(i5).f5403a;
                        sg2Var.f7283c = j3;
                        sg2Var.f7282b = j3;
                    }
                }
                int i6 = this.j;
                if (i6 == bg2.i) {
                    this.p = null;
                    this.n = j3 + this.k;
                    if (!this.u) {
                        yh2 yh2Var = this.t;
                        yh2Var.q = new nf2(this.o);
                        yh2Var.n.post(yh2Var.l);
                        this.u = true;
                    }
                    this.i = 2;
                } else if (i6 == bg2.C || i6 == bg2.E || i6 == bg2.F || i6 == bg2.G || i6 == bg2.H || i6 == bg2.L || i6 == bg2.M || i6 == bg2.N || i6 == bg2.Q) {
                    j = (if2Var.f5175c + this.k) - 8;
                    this.g.add(new zf2(this.j, j));
                    if (this.k == this.l) {
                        f(j);
                    } else {
                        a();
                    }
                } else {
                    if (i6 == bg2.T || i6 == bg2.S || i6 == bg2.D || i6 == bg2.B || i6 == bg2.U || i6 == bg2.x || i6 == bg2.y || i6 == bg2.P || i6 == bg2.z || i6 == bg2.A || i6 == bg2.V || i6 == bg2.d0 || i6 == bg2.e0 || i6 == bg2.i0 || i6 == bg2.h0 || i6 == bg2.f0 || i6 == bg2.g0 || i6 == bg2.R || i6 == bg2.O || i6 == bg2.G0) {
                        if (this.l != 8) {
                            throw new qd2("Leaf atom defines extended atom size (unsupported).");
                        }
                        long j4 = this.k;
                        if (j4 > 2147483647L) {
                            throw new qd2("Leaf atom with length > 2147483647 (unsupported).");
                        }
                        dk2 dk2Var = new dk2((int) j4);
                        this.m = dk2Var;
                        System.arraycopy(this.f5854e.f4128a, 0, dk2Var.f4128a, 0, 8);
                    } else {
                        if (this.k > 2147483647L) {
                            throw new qd2("Skipping atom with length > 2147483647 (unsupported).");
                        }
                        this.m = null;
                    }
                    i2 = 1;
                    this.i = i2;
                }
            } else if (i3 != 1) {
                long j5 = Long.MAX_VALUE;
                if (i3 != 2) {
                    if (i3 == 3) {
                        if (this.p == null) {
                            SparseArray<jg2> sparseArray = this.f5850a;
                            int size2 = sparseArray.size();
                            jg2 jg2Var = null;
                            for (int i7 = 0; i7 < size2; i7++) {
                                jg2 jg2VarValueAt = sparseArray.valueAt(i7);
                                int i8 = jg2VarValueAt.g;
                                sg2 sg2Var2 = jg2VarValueAt.f5403a;
                                if (i8 != sg2Var2.f7284d) {
                                    long j6 = sg2Var2.f[i8];
                                    if (j6 < j5) {
                                        jg2Var = jg2VarValueAt;
                                        j5 = j6;
                                    }
                                }
                            }
                            if (jg2Var == null) {
                                int i9 = (int) (this.n - if2Var.f5175c);
                                if (i9 < 0) {
                                    throw new qd2("Offset to end of mdat was negative.");
                                }
                                if2Var.b(i9, false);
                                a();
                            } else {
                                int i10 = (int) (jg2Var.f5403a.f[jg2Var.g] - if2Var.f5175c);
                                if (i10 < 0) {
                                    Log.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                    i10 = 0;
                                }
                                if2Var.b(i10, false);
                                this.p = jg2Var;
                            }
                        }
                        jg2 jg2Var2 = this.p;
                        sg2 sg2Var3 = jg2Var2.f5403a;
                        int[] iArr = sg2Var3.h;
                        int i11 = jg2Var2.f5407e;
                        int i12 = iArr[i11];
                        this.q = i12;
                        if (sg2Var3.l) {
                            dk2 dk2Var2 = sg2Var3.p;
                            int i13 = sg2Var3.f7281a.f4990a;
                            rg2 rg2Var2 = sg2Var3.n;
                            if (rg2Var2 == null) {
                                rg2Var2 = jg2Var2.f5405c.h[i13];
                            }
                            int i14 = rg2Var2.f7094a;
                            boolean z = sg2Var3.m[i11];
                            dk2 dk2Var3 = this.f5853d;
                            dk2Var3.f4128a[0] = (byte) ((true != z ? 0 : 128) | i14);
                            dk2Var3.f(0);
                            ni2 ni2Var = jg2Var2.f5404b;
                            ni2Var.b(this.f5853d, 1);
                            ni2Var.b(dk2Var2, i14);
                            if (z) {
                                int iJ = dk2Var2.j();
                                dk2Var2.g(-2);
                                int i15 = (iJ * 6) + 2;
                                ni2Var.b(dk2Var2, i15);
                                i = i14 + 1 + i15;
                            } else {
                                i = i14 + 1;
                            }
                            this.r = i;
                            i12 = this.q + i;
                            this.q = i12;
                        } else {
                            this.r = 0;
                        }
                        if (this.p.f5405c.g == 1) {
                            this.q = i12 - 8;
                            if2Var.b(8, false);
                        }
                        this.i = 4;
                        this.s = 0;
                    }
                    jg2 jg2Var3 = this.p;
                    sg2 sg2Var4 = jg2Var3.f5403a;
                    qg2 qg2Var = jg2Var3.f5405c;
                    ni2 ni2Var2 = jg2Var3.f5404b;
                    int i16 = jg2Var3.f5407e;
                    int i17 = qg2Var.k;
                    if (i17 == 0) {
                        while (true) {
                            int i18 = this.r;
                            int i19 = this.q;
                            if (i18 >= i19) {
                                break;
                            }
                            this.r += ni2Var2.d(if2Var, i19 - i18, false);
                        }
                    } else {
                        byte[] bArr = this.f5852c.f4128a;
                        bArr[0] = 0;
                        bArr[1] = 0;
                        bArr[2] = 0;
                        int i20 = i17 + 1;
                        int i21 = 4 - i17;
                        while (this.r < this.q) {
                            int i22 = this.s;
                            if (i22 == 0) {
                                if2Var.a(bArr, i21, i20, false);
                                this.f5852c.f(0);
                                this.s = this.f5852c.n() - 1;
                                this.f5851b.f(0);
                                ni2Var2.b(this.f5851b, 4);
                                ni2Var2.b(this.f5852c, 1);
                                this.r += 5;
                                this.q += i21;
                            } else {
                                int iD = ni2Var2.d(if2Var, i22, false);
                                this.r += iD;
                                this.s -= iD;
                            }
                        }
                    }
                    long j7 = 1000 * (sg2Var4.j[i16] + ((long) sg2Var4.i[i16]));
                    boolean z2 = sg2Var4.l;
                    int i23 = (true != z2 ? 0 : 1073741824) | (sg2Var4.k[i16] ? 1 : 0);
                    if (z2) {
                        rg2Var = sg2Var4.n;
                        if (rg2Var == null) {
                            rg2Var = qg2Var.h[sg2Var4.f7281a.f4990a];
                        }
                        jg2 jg2Var4 = this.p;
                        qf2Var = rg2Var != jg2Var4.i ? new qf2(rg2Var.f7095b) : jg2Var4.h;
                    } else {
                        rg2Var = null;
                        qf2Var = null;
                    }
                    jg2 jg2Var5 = this.p;
                    jg2Var5.h = qf2Var;
                    jg2Var5.i = rg2Var;
                    ni2Var2.c(j7, i23, this.q, qf2Var);
                    if (!this.h.isEmpty()) {
                        Objects.requireNonNull(this.h.removeFirst());
                        throw null;
                    }
                    jg2 jg2Var6 = this.p;
                    jg2Var6.f5407e++;
                    int i24 = jg2Var6.f + 1;
                    jg2Var6.f = i24;
                    int[] iArr2 = sg2Var4.g;
                    int i25 = jg2Var6.g;
                    if (i24 == iArr2[i25]) {
                        jg2Var6.g = i25 + 1;
                        jg2Var6.f = 0;
                        this.p = null;
                    }
                    this.i = 3;
                    return 0;
                }
                int size3 = this.f5850a.size();
                jg2 jg2VarValueAt2 = null;
                for (int i26 = 0; i26 < size3; i26++) {
                    sg2 sg2Var5 = this.f5850a.valueAt(i26).f5403a;
                    if (sg2Var5.q) {
                        long j8 = sg2Var5.f7283c;
                        if (j8 < j5) {
                            jg2VarValueAt2 = this.f5850a.valueAt(i26);
                            j5 = j8;
                        }
                    }
                }
                if (jg2VarValueAt2 == null) {
                    i2 = 3;
                    this.i = i2;
                } else {
                    int i27 = (int) (j5 - if2Var.f5175c);
                    if (i27 < 0) {
                        throw new qd2("Offset to encryption data was negative.");
                    }
                    if2Var.b(i27, false);
                    sg2 sg2Var6 = jg2VarValueAt2.f5403a;
                    if2Var.a(sg2Var6.p.f4128a, 0, sg2Var6.o, false);
                    sg2Var6.p.f(0);
                    sg2Var6.q = false;
                }
            } else {
                int i28 = ((int) this.k) - this.l;
                dk2 dk2Var4 = this.m;
                if (dk2Var4 != null) {
                    if2Var.a(dk2Var4.f4128a, 8, i28, false);
                    ag2 ag2Var = new ag2(this.j, this.m);
                    long j9 = if2Var.f5175c;
                    if (!this.g.isEmpty()) {
                        this.g.peek().Q0.add(ag2Var);
                    } else if (ag2Var.f3714a == bg2.B) {
                        dk2 dk2Var5 = ag2Var.P0;
                        dk2Var5.f(8);
                        int iL = dk2Var5.l();
                        dk2Var5.g(4);
                        long jK = dk2Var5.k();
                        if (((iL >> 24) & 255) == 0) {
                            jO = dk2Var5.k();
                            jO2 = dk2Var5.k();
                        } else {
                            jO = dk2Var5.o();
                            jO2 = dk2Var5.o();
                        }
                        long j10 = jO;
                        long j11 = j9 + jO2;
                        long jE = hk2.e(j10, 1000000L, jK);
                        dk2Var5.g(2);
                        int iJ2 = dk2Var5.j();
                        int[] iArr3 = new int[iJ2];
                        long[] jArr = new long[iJ2];
                        long[] jArr2 = new long[iJ2];
                        long[] jArr3 = new long[iJ2];
                        long jE2 = jE;
                        while (i4 < iJ2) {
                            int iL2 = dk2Var5.l();
                            if ((Integer.MIN_VALUE & iL2) != 0) {
                                throw new qd2("Unhandled indirect reference");
                            }
                            long jK2 = dk2Var5.k();
                            iArr3[i4] = iL2 & Integer.MAX_VALUE;
                            jArr[i4] = j11;
                            jArr3[i4] = jE2;
                            j10 += jK2;
                            int i29 = iJ2;
                            long[] jArr4 = jArr2;
                            long[] jArr5 = jArr3;
                            jE2 = hk2.e(j10, 1000000L, jK);
                            jArr4[i4] = jE2 - jArr5[i4];
                            dk2Var5.g(4);
                            j11 += (long) iArr3[i4];
                            i4++;
                            jArr3 = jArr5;
                            jArr2 = jArr4;
                            iJ2 = i29;
                        }
                        Pair pairCreate = Pair.create(Long.valueOf(jE), new hf2(iArr3, jArr, jArr2, jArr3));
                        ((Long) pairCreate.first).longValue();
                        this.t.q((pf2) pairCreate.second);
                        this.u = true;
                    }
                } else {
                    if2Var.b(i28, false);
                }
                j = if2Var.f5175c;
                f(j);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x035f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0362  */
    /* JADX WARN: Code duplicated, block: B:124:0x0368 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x036a  */
    /* JADX WARN: Code duplicated, block: B:126:0x036f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0373  */
    /* JADX WARN: Code duplicated, block: B:129:0x037c  */
    /* JADX WARN: Code duplicated, block: B:131:0x0382  */
    /* JADX WARN: Code duplicated, block: B:133:0x0385  */
    /* JADX WARN: Code duplicated, block: B:134:0x038a A[DONT_INVERT, PHI: r10
      0x038a: PHI (r10v21 int) = (r10v19 int), (r10v24 int) binds: [B:130:0x0380, B:132:0x0383] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:135:0x038c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0395  */
    /* JADX WARN: Code duplicated, block: B:139:0x039d  */
    /* JADX WARN: Code duplicated, block: B:140:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:143:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:144:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:220:0x058d  */
    /* JADX WARN: Code duplicated, block: B:231:0x05ce  */
    public final void f(long j) throws qd2 {
        qg2 qg2VarA;
        byte[] bArr;
        zf2 zf2Var;
        SparseArray<jg2> sparseArray;
        int i;
        int i2;
        sg2 sg2Var;
        int i3;
        byte[] bArr2;
        int i4;
        int i5;
        long jE;
        int[] iArr;
        int[] iArr2;
        long[] jArr;
        boolean[] zArr;
        int i6;
        long j2;
        long j3;
        long j4;
        int i7;
        int iN;
        int iN2;
        int iL;
        boolean z;
        loop0: while (true) {
            lg2 lg2Var = this;
            while (true) {
                if (lg2Var.g.isEmpty() || lg2Var.g.peek().P0 != j) {
                    break loop0;
                }
                zf2 zf2VarPop = lg2Var.g.pop();
                int i8 = zf2VarPop.f3714a;
                int i9 = 12;
                int i10 = 8;
                if (i8 == bg2.C) {
                    ff2 ff2VarH = h(zf2VarPop.Q0);
                    zf2 zf2VarC = zf2VarPop.c(bg2.N);
                    SparseArray sparseArray2 = new SparseArray();
                    int size = zf2VarC.Q0.size();
                    int i11 = 0;
                    long jK = -9223372036854775807L;
                    while (i11 < size) {
                        ag2 ag2Var = zf2VarC.Q0.get(i11);
                        int i12 = ag2Var.f3714a;
                        if (i12 == bg2.z) {
                            dk2 dk2Var = ag2Var.P0;
                            dk2Var.f(i9);
                            Pair pairCreate = Pair.create(Integer.valueOf(dk2Var.l()), new hg2(dk2Var.n() - 1, dk2Var.n(), dk2Var.n(), dk2Var.l()));
                            sparseArray2.put(((Integer) pairCreate.first).intValue(), (hg2) pairCreate.second);
                        } else if (i12 == bg2.O) {
                            dk2 dk2Var2 = ag2Var.P0;
                            dk2Var2.f(8);
                            jK = ((dk2Var2.l() >> 24) & 255) == 0 ? dk2Var2.k() : dk2Var2.o();
                        }
                        i11++;
                        i9 = 12;
                    }
                    SparseArray sparseArray3 = new SparseArray();
                    int size2 = zf2VarPop.R0.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        zf2 zf2Var2 = zf2VarPop.R0.get(i13);
                        if (zf2Var2.f3714a == bg2.E && (qg2VarA = gg2.a(zf2Var2, zf2VarPop.b(bg2.D), jK, ff2VarH, false)) != null) {
                            sparseArray3.put(qg2VarA.f6869a, qg2VarA);
                        }
                    }
                    int size3 = sparseArray3.size();
                    if (lg2Var.f5850a.size() == 0) {
                        for (int i14 = 0; i14 < size3; i14++) {
                            qg2 qg2Var = (qg2) sparseArray3.valueAt(i14);
                            jg2 jg2Var = new jg2(lg2Var.t.o(i14, qg2Var.f6870b));
                            hg2 hg2Var = (hg2) sparseArray2.get(qg2Var.f6869a);
                            jg2Var.f5405c = qg2Var;
                            Objects.requireNonNull(hg2Var);
                            jg2Var.f5406d = hg2Var;
                            jg2Var.f5404b.a(qg2Var.f);
                            jg2Var.a();
                            lg2Var.f5850a.put(qg2Var.f6869a, jg2Var);
                            lg2Var.o = Math.max(lg2Var.o, qg2Var.f6873e);
                        }
                        lg2Var.t.p();
                    } else {
                        wh1.h1(lg2Var.f5850a.size() == size3);
                        for (int i15 = 0; i15 < size3; i15++) {
                            qg2 qg2Var2 = (qg2) sparseArray3.valueAt(i15);
                            jg2 jg2Var2 = lg2Var.f5850a.get(qg2Var2.f6869a);
                            hg2 hg2Var2 = (hg2) sparseArray2.get(qg2Var2.f6869a);
                            Objects.requireNonNull(jg2Var2);
                            jg2Var2.f5405c = qg2Var2;
                            Objects.requireNonNull(hg2Var2);
                            jg2Var2.f5406d = hg2Var2;
                            jg2Var2.f5404b.a(qg2Var2.f);
                            jg2Var2.a();
                        }
                    }
                } else if (i8 == bg2.L) {
                    SparseArray<jg2> sparseArray4 = lg2Var.f5850a;
                    byte[] bArr3 = lg2Var.f;
                    int size4 = zf2VarPop.R0.size();
                    int i16 = 0;
                    int i17 = 1;
                    while (i16 < size4) {
                        zf2 zf2Var3 = zf2VarPop.R0.get(i16);
                        if (zf2Var3.f3714a == bg2.M) {
                            dk2 dk2Var3 = zf2Var3.b(bg2.y).P0;
                            dk2Var3.f(i10);
                            int iL2 = dk2Var3.l() & 16777215;
                            jg2 jg2Var3 = sparseArray4.get(dk2Var3.l());
                            if (jg2Var3 == null) {
                                jg2Var3 = null;
                            } else {
                                if ((iL2 & 1) != 0) {
                                    long jO = dk2Var3.o();
                                    sg2 sg2Var2 = jg2Var3.f5403a;
                                    sg2Var2.f7282b = jO;
                                    sg2Var2.f7283c = jO;
                                }
                                hg2 hg2Var3 = jg2Var3.f5406d;
                                jg2Var3.f5403a.f7281a = new hg2((iL2 & 2) != 0 ? dk2Var3.n() - 1 : hg2Var3.f4990a, (iL2 & 8) != 0 ? dk2Var3.n() : hg2Var3.f4991b, (iL2 & 16) != 0 ? dk2Var3.n() : hg2Var3.f4992c, (iL2 & 32) != 0 ? dk2Var3.n() : hg2Var3.f4993d);
                            }
                            if (jg2Var3 == null) {
                                bArr = bArr3;
                                zf2Var = zf2VarPop;
                                sparseArray = sparseArray4;
                                i = size4;
                                i2 = i16;
                            } else {
                                sg2 sg2Var3 = jg2Var3.f5403a;
                                long jO2 = sg2Var3.r;
                                jg2Var3.a();
                                int i18 = bg2.x;
                                if (zf2Var3.b(i18) != null) {
                                    dk2 dk2Var4 = zf2Var3.b(i18).P0;
                                    dk2Var4.f(i10);
                                    jO2 = ((dk2Var4.l() >> 24) & 255) == i17 ? dk2Var4.o() : dk2Var4.k();
                                }
                                List<ag2> list = zf2Var3.Q0;
                                int size5 = list.size();
                                int i19 = 0;
                                int i20 = 0;
                                int i21 = 0;
                                while (i21 < size5) {
                                    SparseArray<jg2> sparseArray5 = sparseArray4;
                                    ag2 ag2Var2 = list.get(i21);
                                    int i22 = size4;
                                    long j5 = jO2;
                                    if (ag2Var2.f3714a == bg2.A) {
                                        dk2 dk2Var5 = ag2Var2.P0;
                                        dk2Var5.f(12);
                                        int iN3 = dk2Var5.n();
                                        if (iN3 > 0) {
                                            i19 += iN3;
                                            i20++;
                                        }
                                    }
                                    i21++;
                                    size4 = i22;
                                    sparseArray4 = sparseArray5;
                                    jO2 = j5;
                                }
                                sparseArray = sparseArray4;
                                i = size4;
                                long j6 = jO2;
                                jg2Var3.g = 0;
                                jg2Var3.f = 0;
                                jg2Var3.f5407e = 0;
                                sg2 sg2Var4 = jg2Var3.f5403a;
                                sg2Var4.f7284d = i20;
                                sg2Var4.f7285e = i19;
                                int[] iArr3 = sg2Var4.g;
                                if (iArr3 == null || iArr3.length < i20) {
                                    sg2Var4.f = new long[i20];
                                    sg2Var4.g = new int[i20];
                                }
                                int[] iArr4 = sg2Var4.h;
                                if (iArr4 == null || iArr4.length < i19) {
                                    int i23 = (i19 * 125) / 100;
                                    sg2Var4.h = new int[i23];
                                    sg2Var4.i = new int[i23];
                                    sg2Var4.j = new long[i23];
                                    sg2Var4.k = new boolean[i23];
                                    sg2Var4.m = new boolean[i23];
                                }
                                int i24 = 0;
                                int i25 = 0;
                                int i26 = 0;
                                while (i24 < size5) {
                                    ag2 ag2Var3 = list.get(i24);
                                    if (ag2Var3.f3714a == bg2.A) {
                                        int i27 = i26 + 1;
                                        dk2 dk2Var6 = ag2Var3.P0;
                                        dk2Var6.f(8);
                                        int iL3 = dk2Var6.l() & 16777215;
                                        qg2 qg2Var3 = jg2Var3.f5405c;
                                        sg2 sg2Var5 = jg2Var3.f5403a;
                                        hg2 hg2Var4 = sg2Var5.f7281a;
                                        sg2Var5.g[i26] = dk2Var6.n();
                                        long[] jArr2 = sg2Var5.f;
                                        long j7 = sg2Var5.f7282b;
                                        jArr2[i26] = j7;
                                        if ((iL3 & 1) != 0) {
                                            jArr2[i26] = j7 + ((long) dk2Var6.l());
                                        }
                                        int i28 = iL3 & 4;
                                        int iN4 = hg2Var4.f4993d;
                                        if (i28 != 0) {
                                            iN4 = dk2Var6.n();
                                        }
                                        int i29 = iL3 & 256;
                                        int i30 = iL3 & 512;
                                        int i31 = iL3 & 1024;
                                        int i32 = iL3 & 2048;
                                        long[] jArr3 = qg2Var3.i;
                                        int i33 = iN4;
                                        if (jArr3 != null) {
                                            i5 = i16;
                                            if (jArr3.length == 1 && jArr3[0] == 0) {
                                                jE = hk2.e(qg2Var3.j[0], 1000L, qg2Var3.f6871c);
                                            }
                                            iArr = sg2Var5.h;
                                            iArr2 = sg2Var5.i;
                                            jArr = sg2Var5.j;
                                            zArr = sg2Var5.k;
                                            i6 = sg2Var5.g[i26] + i25;
                                            int i34 = i25;
                                            j2 = qg2Var3.f6871c;
                                            j3 = jE;
                                            if (i26 > 0) {
                                                j4 = sg2Var5.r;
                                            } else {
                                                j4 = j6;
                                            }
                                            i7 = i34;
                                            while (i7 < i6) {
                                                if (i29 != 0) {
                                                    iN = dk2Var6.n();
                                                } else {
                                                    iN = hg2Var4.f4991b;
                                                }
                                                if (i30 != 0) {
                                                    iN2 = dk2Var6.n();
                                                } else {
                                                    iN2 = hg2Var4.f4992c;
                                                }
                                                if (i7 == 0) {
                                                    i7 = 0;
                                                    if (i28 != 0) {
                                                        iL = i33;
                                                    } else if (i31 != 0) {
                                                        iL = dk2Var6.l();
                                                    } else {
                                                        iL = hg2Var4.f4993d;
                                                    }
                                                } else if (i31 != 0) {
                                                    iL = dk2Var6.l();
                                                } else {
                                                    iL = hg2Var4.f4993d;
                                                }
                                                int i35 = i32;
                                                if (i32 != 0) {
                                                    iArr2[i7] = (int) (((long) (dk2Var6.l() * 1000)) / j2);
                                                } else {
                                                    iArr2[i7] = 0;
                                                }
                                                jArr[i7] = hk2.e(j4, 1000L, j2) - j3;
                                                iArr[i7] = iN2;
                                                if (1 != (((iL >> 16) & 1) ^ 1)) {
                                                    z = false;
                                                } else {
                                                    z = true;
                                                }
                                                zArr[i7] = z;
                                                j4 += (long) iN;
                                                i7++;
                                                i29 = i29;
                                                i28 = i28;
                                                i32 = i35;
                                                hg2Var4 = hg2Var4;
                                                i30 = i30;
                                            }
                                            sg2Var5.r = j4;
                                            i25 = i6;
                                            i26 = i27;
                                        } else {
                                            i5 = i16;
                                        }
                                        jE = 0;
                                        iArr = sg2Var5.h;
                                        iArr2 = sg2Var5.i;
                                        jArr = sg2Var5.j;
                                        zArr = sg2Var5.k;
                                        i6 = sg2Var5.g[i26] + i25;
                                        int i36 = i25;
                                        j2 = qg2Var3.f6871c;
                                        j3 = jE;
                                        if (i26 > 0) {
                                            j4 = sg2Var5.r;
                                        } else {
                                            j4 = j6;
                                        }
                                        i7 = i36;
                                        while (i7 < i6) {
                                            if (i29 != 0) {
                                                iN = dk2Var6.n();
                                            } else {
                                                iN = hg2Var4.f4991b;
                                            }
                                            if (i30 != 0) {
                                                iN2 = dk2Var6.n();
                                            } else {
                                                iN2 = hg2Var4.f4992c;
                                            }
                                            if (i7 == 0) {
                                                i7 = 0;
                                                if (i28 != 0) {
                                                    iL = i33;
                                                } else if (i31 != 0) {
                                                    iL = dk2Var6.l();
                                                } else {
                                                    iL = hg2Var4.f4993d;
                                                }
                                            } else if (i31 != 0) {
                                                iL = dk2Var6.l();
                                            } else {
                                                iL = hg2Var4.f4993d;
                                            }
                                            int i37 = i32;
                                            if (i32 != 0) {
                                                iArr2[i7] = (int) (((long) (dk2Var6.l() * 1000)) / j2);
                                            } else {
                                                iArr2[i7] = 0;
                                            }
                                            jArr[i7] = hk2.e(j4, 1000L, j2) - j3;
                                            iArr[i7] = iN2;
                                            if (1 != (((iL >> 16) & 1) ^ 1)) {
                                                z = false;
                                            } else {
                                                z = true;
                                            }
                                            zArr[i7] = z;
                                            j4 += (long) iN;
                                            i7++;
                                            i29 = i29;
                                            i28 = i28;
                                            i32 = i37;
                                            hg2Var4 = hg2Var4;
                                            i30 = i30;
                                        }
                                        sg2Var5.r = j4;
                                        i25 = i6;
                                        i26 = i27;
                                    } else {
                                        zf2VarPop = zf2VarPop;
                                        i5 = i16;
                                        zf2Var3 = zf2Var3;
                                        sg2Var3 = sg2Var3;
                                    }
                                    i24++;
                                    list = list;
                                    size5 = size5;
                                    bArr3 = bArr3;
                                    zf2VarPop = zf2VarPop;
                                    zf2Var3 = zf2Var3;
                                    sg2Var3 = sg2Var3;
                                    i16 = i5;
                                    jg2Var3 = jg2Var3;
                                }
                                byte[] bArr4 = bArr3;
                                zf2Var = zf2VarPop;
                                i2 = i16;
                                sg2 sg2Var6 = sg2Var3;
                                jg2 jg2Var4 = jg2Var3;
                                ag2 ag2VarB = zf2Var3.b(bg2.d0);
                                if (ag2VarB != null) {
                                    sg2Var = sg2Var6;
                                    rg2 rg2Var = jg2Var4.f5405c.h[sg2Var.f7281a.f4990a];
                                    dk2 dk2Var7 = ag2VarB.P0;
                                    int i38 = rg2Var.f7094a;
                                    dk2Var7.f(8);
                                    if ((dk2Var7.l() & 16777215 & 1) == 1) {
                                        dk2Var7.g(8);
                                    }
                                    int i39 = dk2Var7.i();
                                    int iN5 = dk2Var7.n();
                                    int i40 = sg2Var.f7285e;
                                    if (iN5 != i40) {
                                        throw new qd2(c.a.a.a.a.p(41, "Length mismatch: ", iN5, ", ", i40));
                                    }
                                    if (i39 == 0) {
                                        boolean[] zArr2 = sg2Var.m;
                                        i4 = 0;
                                        for (int i41 = 0; i41 < iN5; i41++) {
                                            int i42 = dk2Var7.i();
                                            i4 += i42;
                                            zArr2[i41] = i42 > i38;
                                        }
                                    } else {
                                        i4 = i39 * iN5;
                                        Arrays.fill(sg2Var.m, 0, iN5, i39 > i38);
                                    }
                                    sg2Var.a(i4);
                                } else {
                                    sg2Var = sg2Var6;
                                }
                                ag2 ag2VarB2 = zf2Var3.b(bg2.e0);
                                if (ag2VarB2 != null) {
                                    dk2 dk2Var8 = ag2VarB2.P0;
                                    dk2Var8.f(8);
                                    int iL4 = dk2Var8.l();
                                    if ((16777215 & iL4 & 1) == 1) {
                                        dk2Var8.g(8);
                                    }
                                    int iN6 = dk2Var8.n();
                                    if (iN6 != 1) {
                                        throw new qd2(c.a.a.a.a.o(40, "Unexpected saio entry count: ", iN6));
                                    }
                                    sg2Var.f7283c += ((iL4 >> 24) & 255) == 0 ? dk2Var8.k() : dk2Var8.o();
                                }
                                ag2 ag2VarB3 = zf2Var3.b(bg2.i0);
                                if (ag2VarB3 != null) {
                                    g(ag2VarB3.P0, 0, sg2Var);
                                }
                                ag2 ag2VarB4 = zf2Var3.b(bg2.f0);
                                ag2 ag2VarB5 = zf2Var3.b(bg2.g0);
                                if (ag2VarB4 == null || ag2VarB5 == null) {
                                    i3 = 1;
                                } else {
                                    dk2 dk2Var9 = ag2VarB4.P0;
                                    dk2 dk2Var10 = ag2VarB5.P0;
                                    dk2Var9.f(8);
                                    int iL5 = dk2Var9.l();
                                    int iL6 = dk2Var9.l();
                                    int i43 = v;
                                    if (iL6 != i43) {
                                        i3 = 1;
                                    } else {
                                        i3 = 1;
                                        if (((iL5 >> 24) & 255) == 1) {
                                            dk2Var9.g(4);
                                        }
                                        if (dk2Var9.l() != 1) {
                                            throw new qd2("Entry count in sbgp != 1 (unsupported).");
                                        }
                                        dk2Var10.f(8);
                                        int iL7 = dk2Var10.l();
                                        if (dk2Var10.l() == i43) {
                                            int i44 = (iL7 >> 24) & 255;
                                            if (i44 == 1) {
                                                if (dk2Var10.k() == 0) {
                                                    throw new qd2("Variable length decription in sgpd found (unsupported)");
                                                }
                                            } else if (i44 >= 2) {
                                                dk2Var10.g(4);
                                            }
                                            if (dk2Var10.k() != 1) {
                                                throw new qd2("Entry count in sgpd != 1 (unsupported).");
                                            }
                                            dk2Var10.g(2);
                                            i3 = 1;
                                            if (dk2Var10.i() == 1) {
                                                int i45 = dk2Var10.i();
                                                byte[] bArr5 = new byte[16];
                                                System.arraycopy(dk2Var10.f4128a, dk2Var10.f4129b, bArr5, 0, 16);
                                                dk2Var10.f4129b += 16;
                                                sg2Var.l = true;
                                                sg2Var.n = new rg2(i45, bArr5);
                                            }
                                        }
                                    }
                                }
                                int size6 = zf2Var3.Q0.size();
                                int i46 = 0;
                                while (i46 < size6) {
                                    ag2 ag2Var4 = zf2Var3.Q0.get(i46);
                                    if (ag2Var4.f3714a == bg2.h0) {
                                        dk2 dk2Var11 = ag2Var4.P0;
                                        dk2Var11.f(8);
                                        bArr2 = bArr4;
                                        dk2Var11.h(bArr2, 0, 16);
                                        if (Arrays.equals(bArr2, w)) {
                                            g(dk2Var11, 16, sg2Var);
                                        }
                                    } else {
                                        bArr2 = bArr4;
                                    }
                                    i46++;
                                    bArr4 = bArr2;
                                }
                                bArr = bArr4;
                                i17 = i3;
                                i10 = 8;
                            }
                        } else {
                            bArr = bArr3;
                            zf2Var = zf2VarPop;
                            sparseArray = sparseArray4;
                            i = size4;
                            i2 = i16;
                        }
                        i16 = i2 + 1;
                        bArr3 = bArr;
                        size4 = i;
                        sparseArray4 = sparseArray;
                        zf2VarPop = zf2Var;
                    }
                    int i47 = 0;
                    ff2 ff2VarH2 = h(zf2VarPop.Q0);
                    if (ff2VarH2 != null) {
                        lg2 lg2Var2 = this;
                        for (int size7 = lg2Var2.f5850a.size(); i47 < size7; size7 = size7) {
                            jg2 jg2VarValueAt = lg2Var2.f5850a.valueAt(i47);
                            ni2 ni2Var = jg2VarValueAt.f5404b;
                            nd2 nd2Var = jg2VarValueAt.f5405c.f;
                            ni2Var.a(new nd2(nd2Var.f6247b, nd2Var.f, nd2Var.g, nd2Var.f6249d, nd2Var.f6248c, nd2Var.h, nd2Var.k, nd2Var.l, nd2Var.m, nd2Var.n, nd2Var.o, nd2Var.q, nd2Var.p, nd2Var.r, nd2Var.s, nd2Var.t, nd2Var.u, nd2Var.v, nd2Var.w, nd2Var.y, nd2Var.z, nd2Var.A, nd2Var.x, nd2Var.i, ff2VarH2, nd2Var.f6250e));
                            i47++;
                            lg2Var2 = this;
                        }
                        lg2Var = this;
                    }
                } else if (!lg2Var.g.isEmpty()) {
                    lg2Var.g.peek().R0.add(zf2VarPop);
                }
            }
        }
        a();
    }
}
