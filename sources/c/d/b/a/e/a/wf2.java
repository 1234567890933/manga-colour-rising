package c.d.b.a.e.a;

import android.util.SparseArray;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class wf2 implements jf2 {
    public static final byte[] Z = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] a0 = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    public static final UUID b0 = new UUID(72057594037932032L, -9223371306706625679L);
    public yj2 A;
    public yj2 B;
    public boolean C;
    public int D;
    public long E;
    public long F;
    public int G;
    public int H;
    public int[] I;
    public int J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public byte R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public boolean W;
    public yh2 X;
    public final sf2 Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yf2 f8148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<vf2> f8149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dk2 f8151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dk2 f8152e;
    public final dk2 f;
    public final dk2 g;
    public final dk2 h;
    public final dk2 i;
    public final dk2 j;
    public final dk2 k;
    public final dk2 l;
    public ByteBuffer m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public vf2 s;
    public boolean t;
    public int u;
    public long v;
    public boolean w;
    public long x;
    public long y;
    public long z;

    public wf2(int i) {
        sf2 sf2Var = new sf2();
        this.o = -1L;
        this.p = -9223372036854775807L;
        this.q = -9223372036854775807L;
        this.r = -9223372036854775807L;
        this.x = -1L;
        this.y = -1L;
        this.z = -9223372036854775807L;
        this.Y = sf2Var;
        sf2Var.g = new uf2(this);
        this.f8150c = true;
        this.f8148a = new yf2();
        this.f8149b = new SparseArray<>();
        this.f = new dk2(4);
        this.g = new dk2(ByteBuffer.allocate(4).putInt(-1).array());
        this.h = new dk2(4);
        this.f8151d = new dk2(ak2.f3511a);
        this.f8152e = new dk2(4);
        this.i = new dk2();
        this.j = new dk2();
        this.k = new dk2(8);
        this.l = new dk2();
    }

    public static int[] l(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        int length = iArr.length;
        return length >= i ? iArr : new int[Math.max(length + length, i)];
    }

    public final void a(int i, long j) {
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder(55);
            sb.append("ContentEncodingOrder ");
            sb.append(j);
            sb.append(" not supported");
            throw new qd2(sb.toString());
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("ContentEncodingScope ");
            sb2.append(j);
            sb2.append(" not supported");
            throw new qd2(sb2.toString());
        }
        switch (i) {
            case 131:
                this.s.f7923c = (int) j;
                return;
            case 136:
                this.s.L = j == 1;
                return;
            case 155:
                this.F = k(j);
                return;
            case 159:
                this.s.G = (int) j;
                return;
            case 176:
                this.s.j = (int) j;
                return;
            case 179:
                this.A.a(k(j));
                return;
            case 186:
                this.s.k = (int) j;
                return;
            case 215:
                this.s.f7922b = (int) j;
                return;
            case 231:
                this.z = k(j);
                return;
            case 241:
                if (this.C) {
                    return;
                }
                this.B.a(j);
                this.C = true;
                return;
            case 251:
                this.W = true;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                StringBuilder sb3 = new StringBuilder(50);
                sb3.append("ContentCompAlgo ");
                sb3.append(j);
                sb3.append(" not supported");
                throw new qd2(sb3.toString());
            case 17029:
                if (j < 1 || j > 2) {
                    StringBuilder sb4 = new StringBuilder(53);
                    sb4.append("DocTypeReadVersion ");
                    sb4.append(j);
                    sb4.append(" not supported");
                    throw new qd2(sb4.toString());
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                StringBuilder sb5 = new StringBuilder(50);
                sb5.append("EBMLReadVersion ");
                sb5.append(j);
                sb5.append(" not supported");
                throw new qd2(sb5.toString());
            case 18401:
                if (j == 5) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder(49);
                sb6.append("ContentEncAlgo ");
                sb6.append(j);
                sb6.append(" not supported");
                throw new qd2(sb6.toString());
            case 18408:
                if (j == 1) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder(56);
                sb7.append("AESSettingsCipherMode ");
                sb7.append(j);
                sb7.append(" not supported");
                throw new qd2(sb7.toString());
            case 21420:
                this.v = j + this.o;
                return;
            case 21432:
                int i2 = (int) j;
                if (i2 == 0) {
                    this.s.p = 0;
                    return;
                }
                if (i2 == 1) {
                    this.s.p = 2;
                    return;
                } else if (i2 == 3) {
                    this.s.p = 1;
                    return;
                } else {
                    if (i2 != 15) {
                        return;
                    }
                    this.s.p = 3;
                    return;
                }
            case 21680:
                this.s.l = (int) j;
                return;
            case 21682:
                this.s.n = (int) j;
                return;
            case 21690:
                this.s.m = (int) j;
                return;
            case 21930:
                this.s.M = j == 1;
                return;
            case 22186:
                this.s.J = j;
                return;
            case 22203:
                this.s.K = j;
                return;
            case 25188:
                this.s.H = (int) j;
                return;
            case 2352003:
                this.s.f7924d = (int) j;
                return;
            case 2807729:
                this.p = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        int i3 = (int) j;
                        if (i3 == 1) {
                            this.s.t = 2;
                            return;
                        } else {
                            if (i3 != 2) {
                                return;
                            }
                            this.s.t = 1;
                            return;
                        }
                    case 21946:
                        int i4 = (int) j;
                        if (i4 != 1) {
                            if (i4 == 16) {
                                this.s.s = 6;
                                return;
                            } else if (i4 == 18) {
                                this.s.s = 7;
                                return;
                            } else if (i4 != 6 && i4 != 7) {
                                return;
                            }
                        }
                        this.s.s = 3;
                        return;
                    case 21947:
                        vf2 vf2Var = this.s;
                        vf2Var.q = true;
                        int i5 = (int) j;
                        if (i5 == 1) {
                            vf2Var.r = 1;
                            return;
                        }
                        if (i5 == 9) {
                            vf2Var.r = 6;
                            return;
                        } else {
                            if (i5 == 4 || i5 == 5 || i5 == 6 || i5 == 7) {
                                vf2Var.r = 2;
                                return;
                            }
                            return;
                        }
                    case 21948:
                        this.s.u = (int) j;
                        return;
                    case 21949:
                        this.s.v = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // c.d.b.a.e.a.jf2
    public final void b(long j, long j2) {
        this.z = -9223372036854775807L;
        this.D = 0;
        sf2 sf2Var = this.Y;
        sf2Var.f7272d = 0;
        sf2Var.f7270b.clear();
        yf2 yf2Var = sf2Var.f7271c;
        yf2Var.f8553b = 0;
        yf2Var.f8554c = 0;
        yf2 yf2Var2 = this.f8148a;
        yf2Var2.f8553b = 0;
        yf2Var2.f8554c = 0;
        j();
    }

    @Override // c.d.b.a.e.a.jf2
    public final void c(yh2 yh2Var) {
        this.X = yh2Var;
    }

    @Override // c.d.b.a.e.a.jf2
    public final boolean d(if2 if2Var) throws InterruptedException, EOFException {
        xf2 xf2Var = new xf2();
        long j = if2Var.f5174b;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        if2Var.c(xf2Var.f8365a.f4128a, 0, 4);
        xf2Var.f8366b = 4;
        for (long jK = xf2Var.f8365a.k(); jK != 440786851; jK = ((jK << 8) & (-256)) | ((long) (xf2Var.f8365a.f4128a[0] & 255))) {
            int i2 = xf2Var.f8366b + 1;
            xf2Var.f8366b = i2;
            if (i2 == i) {
                return false;
            }
            if2Var.c(xf2Var.f8365a.f4128a, 0, 1);
        }
        long jA = xf2Var.a(if2Var);
        long j3 = xf2Var.f8366b;
        if (jA == Long.MIN_VALUE) {
            return false;
        }
        if (j != -1 && j3 + jA >= j) {
            return false;
        }
        while (true) {
            long j4 = xf2Var.f8366b;
            long j5 = j3 + jA;
            if (j4 >= j5) {
                return j4 == j5;
            }
            if (xf2Var.a(if2Var) == Long.MIN_VALUE) {
                return false;
            }
            long jA2 = xf2Var.a(if2Var);
            if (jA2 < 0) {
                return false;
            }
            if (jA2 != 0) {
                if2Var.d((int) jA2, false);
                xf2Var.f8366b = (int) (((long) xf2Var.f8366b) + jA2);
            }
        }
    }

    @Override // c.d.b.a.e.a.jf2
    public final int e(if2 if2Var, mf2 mf2Var) {
        this.V = false;
        while (!this.V) {
            if (!this.Y.a(if2Var)) {
                return -1;
            }
            long j = if2Var.f5175c;
            if (this.w) {
                this.y = j;
                mf2Var.f6040a = this.x;
                this.w = false;
                return 1;
            }
            if (this.t) {
                long j2 = this.y;
                if (j2 != -1) {
                    mf2Var.f6040a = j2;
                    this.y = -1L;
                    return 1;
                }
            }
        }
        return 0;
    }

    public final void f(int i, double d2) {
        if (i == 181) {
            this.s.I = (int) d2;
            return;
        }
        if (i == 17545) {
            this.q = (long) d2;
            return;
        }
        switch (i) {
            case 21969:
                this.s.w = (float) d2;
                break;
            case 21970:
                this.s.x = (float) d2;
                break;
            case 21971:
                this.s.y = (float) d2;
                break;
            case 21972:
                this.s.z = (float) d2;
                break;
            case 21973:
                this.s.A = (float) d2;
                break;
            case 21974:
                this.s.B = (float) d2;
                break;
            case 21975:
                this.s.C = (float) d2;
                break;
            case 21976:
                this.s.D = (float) d2;
                break;
            case 21977:
                this.s.E = (float) d2;
                break;
            case 21978:
                this.s.F = (float) d2;
                break;
        }
    }

    public final void g(int i, String str) {
        if (i == 134) {
            this.s.f7921a = str;
            return;
        }
        if (i != 17026) {
            if (i != 2274716) {
                return;
            }
            this.s.N = str;
        } else if (!"webm".equals(str) && !"matroska".equals(str)) {
            throw new qd2(c.a.a.a.a.g(new StringBuilder(str.length() + 22), "DocType ", str, " not supported"));
        }
    }

    public final void h(int i, int i2, if2 if2Var) {
        long j;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 163;
        int i8 = 0;
        if (i != 161 && i != 163) {
            if (i == 16981) {
                byte[] bArr = new byte[i2];
                this.s.f = bArr;
                if2Var.a(bArr, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr2 = new byte[i2];
                if2Var.a(bArr2, 0, i2, false);
                this.s.g = new qf2(bArr2);
                return;
            }
            if (i == 21419) {
                Arrays.fill(this.h.f4128a, (byte) 0);
                if2Var.a(this.h.f4128a, 4 - i2, i2, false);
                this.h.f(0);
                this.u = (int) this.h.k();
                return;
            }
            if (i == 25506) {
                byte[] bArr3 = new byte[i2];
                this.s.h = bArr3;
                if2Var.a(bArr3, 0, i2, false);
                return;
            } else {
                if (i != 30322) {
                    throw new qd2(c.a.a.a.a.o(26, "Unexpected id: ", i));
                }
                byte[] bArr4 = new byte[i2];
                this.s.o = bArr4;
                if2Var.a(bArr4, 0, i2, false);
                return;
            }
        }
        if (this.D == 0) {
            this.J = (int) this.f8148a.c(if2Var, false, true, 8);
            this.K = this.f8148a.f8554c;
            this.F = -9223372036854775807L;
            this.D = 1;
            dk2 dk2Var = this.f;
            dk2Var.f4129b = 0;
            dk2Var.f4130c = 0;
        }
        vf2 vf2Var = this.f8149b.get(this.J);
        if (vf2Var == null) {
            if2Var.b(i2 - this.K, false);
            this.D = 0;
            return;
        }
        if (this.D == 1) {
            m(if2Var, 3);
            int i9 = (this.f.f4128a[2] & 6) >> 1;
            byte b2 = 255;
            if (i9 == 0) {
                this.H = 1;
                int[] iArrL = l(this.I, 1);
                this.I = iArrL;
                iArrL[0] = (i2 - this.K) - 3;
            } else {
                if (i != 163) {
                    throw new qd2("Lacing only supported in SimpleBlocks.");
                }
                int i10 = 4;
                m(if2Var, 4);
                int i11 = (this.f.f4128a[3] & 255) + 1;
                this.H = i11;
                int[] iArrL2 = l(this.I, i11);
                this.I = iArrL2;
                if (i9 == 2) {
                    int i12 = this.K;
                    int i13 = this.H;
                    Arrays.fill(iArrL2, 0, i13, ((i2 - i12) - 4) / i13);
                } else if (i9 == 1) {
                    int i14 = 0;
                    int i15 = 0;
                    while (true) {
                        i3 = this.H - 1;
                        if (i14 >= i3) {
                            break;
                        }
                        this.I[i14] = 0;
                        do {
                            i10++;
                            m(if2Var, i10);
                            i4 = this.f.f4128a[i10 - 1] & 255;
                            int[] iArr = this.I;
                            i5 = iArr[i14] + i4;
                            iArr[i14] = i5;
                        } while (i4 == 255);
                        i15 += i5;
                        i14++;
                    }
                    this.I[i3] = ((i2 - this.K) - i10) - i15;
                } else {
                    if (i9 != 3) {
                        throw new qd2("Unexpected lacing value: 2");
                    }
                    int i16 = 0;
                    int i17 = 1;
                    int i18 = 0;
                    while (true) {
                        int i19 = this.H - 1;
                        if (i8 >= i19) {
                            this.I[i19] = ((i2 - this.K) - i10) - i18;
                            break;
                        }
                        this.I[i8] = i16;
                        i10++;
                        m(if2Var, i10);
                        int i20 = i10 - 1;
                        if (this.f.f4128a[i20] == 0) {
                            throw new qd2("No valid varint length mask found");
                        }
                        while (true) {
                            if (i16 >= 8) {
                                j = 0;
                                break;
                            }
                            int i21 = i17 << (7 - i16);
                            if ((this.f.f4128a[i20] & i21) != 0) {
                                i10 += i16;
                                m(if2Var, i10);
                                j = (~i21) & this.f.f4128a[i20] & b2;
                                for (int i22 = i20 + 1; i22 < i10; i22++) {
                                    j = (j << 8) | ((long) (b2 & this.f.f4128a[i22]));
                                    b2 = 255;
                                }
                                if (i8 <= 0) {
                                    break;
                                }
                                j -= (1 << ((i16 * 7) + 6)) - 1;
                                break;
                            }
                            i16++;
                            i17 = 1;
                            b2 = 255;
                        }
                        if (j < -2147483648L || j > 2147483647L) {
                            throw new qd2("EBML lacing sample size out of range.");
                        }
                        int i23 = (int) j;
                        int[] iArr2 = this.I;
                        if (i8 != 0) {
                            i23 += iArr2[i8 - 1];
                        }
                        iArr2[i8] = i23;
                        i18 += i23;
                        i8++;
                        i16 = 0;
                        i17 = 1;
                        b2 = 255;
                    }
                }
            }
            byte[] bArr5 = this.f.f4128a;
            this.E = k((bArr5[1] & 255) | (bArr5[0] << 8)) + this.z;
            byte b3 = this.f.f4128a[2];
            int i24 = b3 & 8;
            if (vf2Var.f7923c == 2) {
                i6 = 1;
            } else {
                if (i == 163) {
                    if ((b3 & 128) == 128) {
                        i = 163;
                        i6 = 1;
                    } else {
                        i = 163;
                    }
                }
                i6 = 0;
            }
            this.L = i6 | (i24 == 8 ? Integer.MIN_VALUE : 0);
            this.D = 2;
            this.G = 0;
            i7 = 163;
        }
        if (i != i7) {
            n(if2Var, vf2Var, this.I[0]);
            return;
        }
        while (true) {
            int i25 = this.G;
            if (i25 >= this.H) {
                this.D = 0;
                return;
            } else {
                n(if2Var, vf2Var, this.I[i25]);
                i(vf2Var, this.E + ((long) ((this.G * vf2Var.f7924d) / 1000)));
                this.G++;
            }
        }
    }

    public final void i(vf2 vf2Var, long j) {
        byte[] bytes;
        if ("S_TEXT/UTF8".equals(vf2Var.f7921a)) {
            byte[] bArr = this.j.f4128a;
            long j2 = this.F;
            if (j2 == -9223372036854775807L) {
                bytes = a0;
            } else {
                int i = (int) (j2 / 3600000000L);
                long j3 = j2 - (((long) i) * 3600000000L);
                int i2 = (int) (j3 / 60000000);
                long j4 = j3 - ((long) (60000000 * i2));
                int i3 = (int) (j4 / 1000000);
                String str = String.format(Locale.US, "%02d:%02d:%02d,%03d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - ((long) (i3 * 1000000))) / 1000)));
                int i4 = hk2.f5025a;
                bytes = str.getBytes(Charset.defaultCharset());
            }
            System.arraycopy(bytes, 0, bArr, 19, 12);
            ni2 ni2Var = vf2Var.O;
            dk2 dk2Var = this.j;
            ni2Var.b(dk2Var, dk2Var.f4130c);
            this.U += this.j.f4130c;
        }
        vf2Var.O.c(j, this.L, this.U, vf2Var.g);
        this.V = true;
        j();
    }

    public final void j() {
        this.M = 0;
        this.U = 0;
        this.T = 0;
        this.N = false;
        this.O = false;
        this.Q = false;
        this.S = 0;
        this.R = (byte) 0;
        this.P = false;
        dk2 dk2Var = this.i;
        dk2Var.f4129b = 0;
        dk2Var.f4130c = 0;
    }

    public final long k(long j) throws qd2 {
        long j2 = this.p;
        if (j2 != -9223372036854775807L) {
            return hk2.e(j, j2, 1000L);
        }
        throw new qd2("Can't scale timecode prior to timecodeScale being set.");
    }

    public final void m(if2 if2Var, int i) throws InterruptedException, EOFException {
        dk2 dk2Var = this.f;
        if (dk2Var.f4130c >= i) {
            return;
        }
        if (dk2Var.e() < i) {
            dk2 dk2Var2 = this.f;
            byte[] bArr = dk2Var2.f4128a;
            int length = bArr.length;
            dk2Var2.b(Arrays.copyOf(bArr, Math.max(length + length, i)), this.f.f4130c);
        }
        dk2 dk2Var3 = this.f;
        byte[] bArr2 = dk2Var3.f4128a;
        int i2 = dk2Var3.f4130c;
        if2Var.a(bArr2, i2, i - i2, false);
        this.f.d(i);
    }

    public final void n(if2 if2Var, vf2 vf2Var, int i) throws InterruptedException, qd2, EOFException {
        int i2;
        if ("S_TEXT/UTF8".equals(vf2Var.f7921a)) {
            byte[] bArr = Z;
            int i3 = i + 32;
            if (this.j.e() < i3) {
                this.j.f4128a = Arrays.copyOf(bArr, i3 + i);
            }
            if2Var.a(this.j.f4128a, 32, i, false);
            this.j.f(0);
            this.j.d(i3);
            return;
        }
        ni2 ni2Var = vf2Var.O;
        if (!this.N) {
            if (vf2Var.f7925e) {
                this.L &= -1073741825;
                if (!this.O) {
                    if2Var.a(this.f.f4128a, 0, 1, false);
                    this.M++;
                    byte b2 = this.f.f4128a[0];
                    if ((b2 & 128) == 128) {
                        throw new qd2("Extension bit is set in signal byte");
                    }
                    this.R = b2;
                    this.O = true;
                }
                byte b3 = this.R;
                if ((b3 & 1) == 1) {
                    int i4 = b3 & 2;
                    this.L |= 1073741824;
                    if (!this.P) {
                        if2Var.a(this.k.f4128a, 0, 8, false);
                        this.M += 8;
                        this.P = true;
                        dk2 dk2Var = this.f;
                        dk2Var.f4128a[0] = (byte) ((i4 != 2 ? 0 : 128) | 8);
                        dk2Var.f(0);
                        ni2Var.b(this.f, 1);
                        this.U++;
                        this.k.f(0);
                        ni2Var.b(this.k, 8);
                        this.U += 8;
                    }
                    if (i4 == 2) {
                        if (!this.Q) {
                            if2Var.a(this.f.f4128a, 0, 1, false);
                            this.M++;
                            this.f.f(0);
                            this.S = this.f.i();
                            this.Q = true;
                        }
                        int i5 = this.S * 4;
                        this.f.a(i5);
                        if2Var.a(this.f.f4128a, 0, i5, false);
                        this.M += i5;
                        int i6 = (this.S >> 1) + 1;
                        int i7 = (i6 * 6) + 2;
                        ByteBuffer byteBuffer = this.m;
                        if (byteBuffer == null || byteBuffer.capacity() < i7) {
                            this.m = ByteBuffer.allocate(i7);
                        }
                        this.m.position(0);
                        this.m.putShort((short) i6);
                        int i8 = 0;
                        int i9 = 0;
                        while (true) {
                            i2 = this.S;
                            if (i8 >= i2) {
                                break;
                            }
                            int iN = this.f.n();
                            if (i8 % 2 == 0) {
                                this.m.putShort((short) (iN - i9));
                            } else {
                                this.m.putInt(iN - i9);
                            }
                            i8++;
                            i9 = iN;
                        }
                        int i10 = (i - this.M) - i9;
                        if ((i2 & 1) == 1) {
                            this.m.putInt(i10);
                        } else {
                            this.m.putShort((short) i10);
                            this.m.putInt(0);
                        }
                        this.l.b(this.m.array(), i7);
                        ni2Var.b(this.l, i7);
                        this.U += i7;
                    }
                }
            } else {
                byte[] bArr2 = vf2Var.f;
                if (bArr2 != null) {
                    dk2 dk2Var2 = this.i;
                    int length = bArr2.length;
                    dk2Var2.f4128a = bArr2;
                    dk2Var2.f4130c = length;
                    dk2Var2.f4129b = 0;
                }
            }
            this.N = true;
        }
        int i11 = i + this.i.f4130c;
        if (!"V_MPEG4/ISO/AVC".equals(vf2Var.f7921a) && !"V_MPEGH/ISO/HEVC".equals(vf2Var.f7921a)) {
            while (true) {
                int i12 = this.M;
                if (i12 >= i11) {
                    break;
                } else {
                    o(if2Var, ni2Var, i11 - i12);
                }
            }
        } else {
            byte[] bArr3 = this.f8152e.f4128a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i13 = vf2Var.P;
            int i14 = 4 - i13;
            while (this.M < i11) {
                int i15 = this.T;
                if (i15 == 0) {
                    int iMin = Math.min(i13, this.i.c());
                    if2Var.a(bArr3, i14 + iMin, i13 - iMin, false);
                    if (iMin > 0) {
                        dk2 dk2Var3 = this.i;
                        System.arraycopy(dk2Var3.f4128a, dk2Var3.f4129b, bArr3, i14, iMin);
                        dk2Var3.f4129b += iMin;
                    }
                    this.M += i13;
                    this.f8152e.f(0);
                    this.T = this.f8152e.n();
                    this.f8151d.f(0);
                    ni2Var.b(this.f8151d, 4);
                    this.U += 4;
                } else {
                    this.T = i15 - o(if2Var, ni2Var, i15);
                }
            }
        }
        if ("A_VORBIS".equals(vf2Var.f7921a)) {
            this.g.f(0);
            ni2Var.b(this.g, 4);
            this.U += 4;
        }
    }

    public final int o(if2 if2Var, ni2 ni2Var, int i) throws InterruptedException, EOFException {
        int iD;
        int iC = this.i.c();
        if (iC > 0) {
            iD = Math.min(i, iC);
            ni2Var.b(this.i, iD);
        } else {
            iD = ni2Var.d(if2Var, i, false);
        }
        this.M += iD;
        this.U += iD;
        return iD;
    }
}
