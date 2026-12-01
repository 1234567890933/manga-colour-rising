package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(19)
public abstract class wg2 extends ad2 {
    public static final byte[] P;
    public ByteBuffer[] A;
    public ByteBuffer[] B;
    public long C;
    public int D;
    public int E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public af2 O;
    public final yg2 i;
    public final bf2 j;
    public final bf2 k;
    public final od2 l;
    public final List<Long> m;
    public final MediaCodec.BufferInfo n;
    public nd2 o;
    public MediaCodec p;
    public ug2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    static {
        int i = hk2.f5025a;
        byte[] bArr = new byte[38];
        for (int i2 = 0; i2 < 38; i2++) {
            int i3 = i2 + i2;
            bArr[i2] = (byte) (Character.digit("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78".charAt(i3 + 1), 16) + (Character.digit("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78".charAt(i3), 16) << 4));
        }
        P = bArr;
    }

    public wg2(int i, yg2 yg2Var) {
        super(i);
        wh1.h1(hk2.f5025a >= 16);
        this.i = yg2Var;
        this.j = new bf2(0);
        this.k = new bf2(0);
        this.l = new od2();
        this.m = new ArrayList();
        this.n = new MediaCodec.BufferInfo();
        this.H = 0;
        this.I = 0;
    }

    public abstract int A(yg2 yg2Var, nd2 nd2Var);

    public ug2 C(yg2 yg2Var, nd2 nd2Var, boolean z) {
        return eh2.a(nd2Var.g, false);
    }

    public abstract void D(ug2 ug2Var, MediaCodec mediaCodec, nd2 nd2Var, MediaCrypto mediaCrypto);

    public abstract void E(String str, long j, long j2);

    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    public void F(nd2 nd2Var) {
        boolean z;
        nd2 nd2Var2 = this.o;
        this.o = nd2Var;
        if (!hk2.a(nd2Var.j, nd2Var2 == null ? null : nd2Var2.j) && this.o.j != null) {
            throw new cd2(new IllegalStateException("Media requires a DrmSessionManager"));
        }
        MediaCodec mediaCodec = this.p;
        if (mediaCodec == null || !Q(mediaCodec, this.q.f7691b, nd2Var2, this.o)) {
            if (this.J) {
                this.I = 1;
                return;
            } else {
                N();
                K();
                return;
            }
        }
        this.G = true;
        this.H = 1;
        if (this.t) {
            nd2 nd2Var3 = this.o;
            z = nd2Var3.k == nd2Var2.k && nd2Var3.l == nd2Var2.l;
        }
        this.y = z;
    }

    public abstract void G(MediaCodec mediaCodec, MediaFormat mediaFormat);

    public final void H() {
        if (this.I == 2) {
            N();
            K();
        } else {
            this.M = true;
            J();
        }
    }

    public abstract boolean I(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z);

    public void J() {
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00d7  */
    public final void K() {
        nd2 nd2Var;
        boolean z;
        if (this.p != null || (nd2Var = this.o) == null) {
            return;
        }
        ug2 ug2VarC = this.q;
        if (ug2VarC == null) {
            try {
                ug2VarC = C(this.i, nd2Var, false);
                this.q = ug2VarC;
                if (ug2VarC == null) {
                    throw new cd2(new vg2(this.o, (Throwable) null, false, -49999));
                }
            } catch (ah2 e2) {
                throw new cd2(new vg2(this.o, (Throwable) e2, false, -49998));
            }
        }
        if (M(ug2VarC)) {
            String str = this.q.f7690a;
            nd2 nd2Var2 = this.o;
            int i = hk2.f5025a;
            this.r = i < 21 && nd2Var2.i.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
            this.s = i < 18 || (i == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i == 19 && hk2.f5028d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
            if (i >= 24 || !("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
                z = false;
            } else {
                String str2 = hk2.f5026b;
                if ("flounder".equals(str2) || "flounder_lte".equals(str2) || "grouper".equals(str2) || "tilapia".equals(str2)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            this.t = z;
            this.u = i <= 17 && ("OMX.rk.video_decoder.avc".equals(str) || "OMX.allwinner.video.decoder.avc".equals(str));
            this.v = (i <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (i <= 19 && "hb2000".equals(hk2.f5026b) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str)));
            this.w = i == 21 && "OMX.google.aac.decoder".equals(str);
            this.x = i <= 18 && this.o.s == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                String strValueOf = String.valueOf(str);
                wh1.U(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
                this.p = MediaCodec.createByCodecName(str);
                wh1.w0();
                wh1.U("configureCodec");
                D(this.q, this.p, this.o, null);
                wh1.w0();
                wh1.U("startCodec");
                this.p.start();
                wh1.w0();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                E(str, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
                this.A = this.p.getInputBuffers();
                this.B = this.p.getOutputBuffers();
                this.C = this.f3460d == 2 ? SystemClock.elapsedRealtime() + 1000 : -9223372036854775807L;
                this.D = -1;
                this.E = -1;
                this.N = true;
                this.O.f3473a++;
            } catch (Exception e3) {
                throw new cd2(new vg2(this.o, (Throwable) e3, false, str));
            }
        }
    }

    public boolean M(ug2 ug2Var) {
        return true;
    }

    public void N() {
        this.C = -9223372036854775807L;
        this.D = -1;
        this.E = -1;
        this.F = false;
        this.m.clear();
        this.A = null;
        this.B = null;
        this.q = null;
        this.G = false;
        this.J = false;
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = false;
        this.x = false;
        this.y = false;
        this.z = false;
        this.K = false;
        this.H = 0;
        this.I = 0;
        this.j.f3702c = null;
        MediaCodec mediaCodec = this.p;
        if (mediaCodec != null) {
            this.O.f3474b++;
            try {
                mediaCodec.stop();
                try {
                    this.p.release();
                } finally {
                    this.p = null;
                }
            } catch (Throwable th) {
                try {
                    this.p.release();
                    throw th;
                } finally {
                    this.p = null;
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.sd2
    public boolean O() {
        boolean z;
        if (this.o != null) {
            if (this.g) {
                z = this.h;
            } else {
                xh2 xh2Var = this.f3461e;
                yh2 yh2Var = xh2Var.f8384b;
                z = yh2Var.F || (!yh2Var.n() && yh2Var.o.valueAt(xh2Var.f8383a).f6276a.a());
            }
            if (z || this.E >= 0) {
                return true;
            }
            if (this.C != -9223372036854775807L && SystemClock.elapsedRealtime() < this.C) {
                return true;
            }
        }
        return false;
    }

    public void P(bf2 bf2Var) {
    }

    public boolean Q(MediaCodec mediaCodec, boolean z, nd2 nd2Var, nd2 nd2Var2) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:172:0x031f A[Catch: CryptoException -> 0x038a, TryCatch #5 {CryptoException -> 0x038a, blocks: (B:170:0x0313, B:172:0x031f, B:173:0x0328, B:175:0x0336, B:182:0x034e, B:184:0x037b, B:178:0x033f, B:180:0x0343, B:181:0x0347, B:183:0x0362), top: B:235:0x0313 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0336 A[Catch: CryptoException -> 0x038a, TryCatch #5 {CryptoException -> 0x038a, blocks: (B:170:0x0313, B:172:0x031f, B:173:0x0328, B:175:0x0336, B:182:0x034e, B:184:0x037b, B:178:0x033f, B:180:0x0343, B:181:0x0347, B:183:0x0362), top: B:235:0x0313 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x033e  */
    /* JADX WARN: Code duplicated, block: B:178:0x033f A[Catch: CryptoException -> 0x038a, TryCatch #5 {CryptoException -> 0x038a, blocks: (B:170:0x0313, B:172:0x031f, B:173:0x0328, B:175:0x0336, B:182:0x034e, B:184:0x037b, B:178:0x033f, B:180:0x0343, B:181:0x0347, B:183:0x0362), top: B:235:0x0313 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0343 A[Catch: CryptoException -> 0x038a, TryCatch #5 {CryptoException -> 0x038a, blocks: (B:170:0x0313, B:172:0x031f, B:173:0x0328, B:175:0x0336, B:182:0x034e, B:184:0x037b, B:178:0x033f, B:180:0x0343, B:181:0x0347, B:183:0x0362), top: B:235:0x0313 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0362 A[Catch: CryptoException -> 0x038a, TryCatch #5 {CryptoException -> 0x038a, blocks: (B:170:0x0313, B:172:0x031f, B:173:0x0328, B:175:0x0336, B:182:0x034e, B:184:0x037b, B:178:0x033f, B:180:0x0343, B:181:0x0347, B:183:0x0362), top: B:235:0x0313 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x039d A[LOOP:1: B:85:0x0195->B:193:0x039d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:257:0x0398 A[EDGE_INSN: B:257:0x0398->B:192:0x0398 BREAK  A[LOOP:1: B:85:0x0195->B:193:0x039d], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // c.d.b.a.e.a.sd2
    public final void f(long j, long j2) throws cd2 {
        long j3;
        int i;
        int i2;
        boolean zI;
        boolean z;
        boolean z2;
        bf2 bf2Var;
        long j4;
        MediaCodec.CryptoInfo cryptoInfo;
        int iDequeueOutputBuffer;
        boolean z3;
        if (this.M) {
            J();
            return;
        }
        if (this.o == null) {
            this.k.a();
            int iR = r(this.l, this.k, true);
            if (iR != -5) {
                if (iR == -4) {
                    wh1.h1(this.k.b());
                    this.L = true;
                    H();
                    return;
                }
                return;
            }
            F(this.l.f6454a);
        }
        K();
        boolean z4 = false;
        if (this.p != null) {
            wh1.U("drainAndFeed");
            while (true) {
                if (this.E < 0) {
                    if (this.w && this.K) {
                        try {
                            iDequeueOutputBuffer = this.p.dequeueOutputBuffer(this.n, 0L);
                            this.E = iDequeueOutputBuffer;
                        } catch (IllegalStateException unused) {
                            H();
                            if (this.M) {
                                N();
                            }
                        }
                    } else {
                        iDequeueOutputBuffer = this.p.dequeueOutputBuffer(this.n, 0L);
                        this.E = iDequeueOutputBuffer;
                    }
                    if (iDequeueOutputBuffer < 0) {
                        if (iDequeueOutputBuffer != -2) {
                            if (iDequeueOutputBuffer != -3) {
                                if (this.u && (this.L || this.I == 2)) {
                                    H();
                                }
                                i = -1;
                                i2 = 2;
                                break;
                            }
                            this.B = this.p.getOutputBuffers();
                        } else {
                            MediaFormat outputFormat = this.p.getOutputFormat();
                            if (this.t && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                                this.z = true;
                            } else {
                                if (this.x) {
                                    outputFormat.setInteger("channel-count", 1);
                                }
                                G(this.p, outputFormat);
                            }
                        }
                    } else if (this.z) {
                        this.z = z4;
                        this.p.releaseOutputBuffer(iDequeueOutputBuffer, z4);
                        this.E = -1;
                    } else {
                        MediaCodec.BufferInfo bufferInfo = this.n;
                        if ((bufferInfo.flags & 4) != 0) {
                            H();
                            this.E = -1;
                            i = -1;
                            i2 = 2;
                            break;
                        }
                        ByteBuffer byteBuffer = this.B[this.E];
                        if (byteBuffer != null) {
                            byteBuffer.position(bufferInfo.offset);
                            MediaCodec.BufferInfo bufferInfo2 = this.n;
                            byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                        }
                        long j5 = this.n.presentationTimeUs;
                        int size = this.m.size();
                        ?? r3 = z4;
                        while (true) {
                            if (r3 >= size) {
                                z3 = z4;
                                break;
                            } else {
                                if (this.m.get(r3).longValue() == j5) {
                                    this.m.remove((int) r3);
                                    z3 = true;
                                    break;
                                }
                                r3++;
                            }
                        }
                        this.F = z3;
                    }
                }
                if (this.w && this.K) {
                    try {
                        MediaCodec mediaCodec = this.p;
                        ByteBuffer[] byteBufferArr = this.B;
                        int i3 = this.E;
                        ByteBuffer byteBuffer2 = byteBufferArr[i3];
                        MediaCodec.BufferInfo bufferInfo3 = this.n;
                        i = -1;
                        i2 = 2;
                        try {
                            zI = I(j, j2, mediaCodec, byteBuffer2, i3, bufferInfo3.flags, bufferInfo3.presentationTimeUs, this.F);
                        } catch (IllegalStateException unused2) {
                            H();
                            if (this.M) {
                                N();
                            }
                        }
                    } catch (IllegalStateException unused3) {
                        i = -1;
                        i2 = 2;
                    }
                } else {
                    i = -1;
                    i2 = 2;
                    MediaCodec mediaCodec2 = this.p;
                    ByteBuffer[] byteBufferArr2 = this.B;
                    int i4 = this.E;
                    ByteBuffer byteBuffer3 = byteBufferArr2[i4];
                    MediaCodec.BufferInfo bufferInfo4 = this.n;
                    zI = I(j, j2, mediaCodec2, byteBuffer3, i4, bufferInfo4.flags, bufferInfo4.presentationTimeUs, this.F);
                }
                if (!zI) {
                    break;
                }
                long j6 = this.n.presentationTimeUs;
                this.E = i;
                z4 = false;
            }
            while (true) {
                MediaCodec mediaCodec3 = this.p;
                if (mediaCodec3 == null || this.I == i2 || this.L) {
                    z = false;
                } else {
                    if (this.D < 0) {
                        int iDequeueInputBuffer = mediaCodec3.dequeueInputBuffer(0L);
                        this.D = iDequeueInputBuffer;
                        if (iDequeueInputBuffer < 0) {
                            z2 = false;
                        } else {
                            bf2 bf2Var2 = this.j;
                            bf2Var2.f3702c = this.A[iDequeueInputBuffer];
                            bf2Var2.a();
                        }
                        if (!z2) {
                            break;
                        } else {
                            i2 = 2;
                        }
                    }
                    if (this.I == 1) {
                        if (!this.u) {
                            this.K = true;
                            this.p.queueInputBuffer(this.D, 0, 0, 0L, 4);
                            this.D = i;
                        }
                        this.I = i2;
                        z2 = false;
                    } else {
                        z = false;
                        if (this.y) {
                            this.y = false;
                            ByteBuffer byteBuffer4 = this.j.f3702c;
                            byte[] bArr = P;
                            byteBuffer4.put(bArr);
                            MediaCodec mediaCodec4 = this.p;
                            int i5 = this.D;
                            int length = bArr.length;
                            mediaCodec4.queueInputBuffer(i5, 0, 38, 0L, 0);
                            this.D = i;
                            this.J = true;
                            z2 = true;
                        } else {
                            if (this.H == 1) {
                                for (int i6 = 0; i6 < this.o.i.size(); i6++) {
                                    this.j.f3702c.put(this.o.i.get(i6));
                                }
                                this.H = i2;
                            }
                            int iPosition = this.j.f3702c.position();
                            int iR2 = r(this.l, this.j, false);
                            if (iR2 != -3) {
                                if (iR2 == -5) {
                                    if (this.H == i2) {
                                        this.j.a();
                                        this.H = 1;
                                    }
                                    F(this.l.f6454a);
                                } else if (this.j.b()) {
                                    if (this.H == i2) {
                                        this.j.a();
                                        this.H = 1;
                                    }
                                    this.L = true;
                                    if (this.J) {
                                        try {
                                            if (!this.u) {
                                                this.K = true;
                                                this.p.queueInputBuffer(this.D, 0, 0, 0L, 4);
                                                this.D = i;
                                            }
                                        } catch (MediaCodec.CryptoException e2) {
                                            throw new cd2(e2);
                                        }
                                    } else {
                                        H();
                                    }
                                } else if (!this.N || this.j.c(1)) {
                                    this.N = false;
                                    boolean zC = this.j.c(1073741824);
                                    if (!this.r || zC) {
                                        try {
                                            bf2Var = this.j;
                                            j4 = bf2Var.f3703d;
                                            if (bf2Var.c(Integer.MIN_VALUE)) {
                                                this.m.add(Long.valueOf(j4));
                                            }
                                            this.j.f3702c.flip();
                                            P(this.j);
                                            if (zC) {
                                                cryptoInfo = this.j.f3701b.g;
                                                if (iPosition != 0) {
                                                    if (cryptoInfo.numBytesOfClearData == null) {
                                                        cryptoInfo.numBytesOfClearData = new int[1];
                                                    }
                                                    int[] iArr = cryptoInfo.numBytesOfClearData;
                                                    iArr[0] = iArr[0] + iPosition;
                                                }
                                                this.p.queueSecureInputBuffer(this.D, 0, cryptoInfo, j4, 0);
                                            } else {
                                                this.p.queueInputBuffer(this.D, 0, this.j.f3702c.limit(), j4, 0);
                                            }
                                            this.D = i;
                                            this.J = true;
                                            this.H = 0;
                                            this.O.f3475c++;
                                        } catch (MediaCodec.CryptoException e3) {
                                            throw new cd2(e3);
                                        }
                                    } else {
                                        ByteBuffer byteBuffer5 = this.j.f3702c;
                                        int iPosition2 = byteBuffer5.position();
                                        int i7 = 0;
                                        int i8 = 0;
                                        while (true) {
                                            int i9 = i8 + 1;
                                            if (i9 >= iPosition2) {
                                                byteBuffer5.clear();
                                                break;
                                            }
                                            int i10 = byteBuffer5.get(i8) & 255;
                                            if (i7 == 3) {
                                                if (i10 == 1) {
                                                    if ((byteBuffer5.get(i9) & 31) == 7) {
                                                        ByteBuffer byteBufferDuplicate = byteBuffer5.duplicate();
                                                        byteBufferDuplicate.position(i8 - 3);
                                                        byteBufferDuplicate.limit(iPosition2);
                                                        byteBuffer5.position(0);
                                                        byteBuffer5.put(byteBufferDuplicate);
                                                        break;
                                                    }
                                                    i10 = 1;
                                                }
                                            } else if (i10 == 0) {
                                                i7++;
                                            }
                                            if (i10 != 0) {
                                                i7 = 0;
                                            }
                                            i8 = i9;
                                        }
                                        if (this.j.f3702c.position() != 0) {
                                            this.r = false;
                                            bf2Var = this.j;
                                            j4 = bf2Var.f3703d;
                                            if (bf2Var.c(Integer.MIN_VALUE)) {
                                                this.m.add(Long.valueOf(j4));
                                            }
                                            this.j.f3702c.flip();
                                            P(this.j);
                                            if (zC) {
                                                cryptoInfo = this.j.f3701b.g;
                                                if (iPosition != 0) {
                                                    if (cryptoInfo.numBytesOfClearData == null) {
                                                        cryptoInfo.numBytesOfClearData = new int[1];
                                                    }
                                                    int[] iArr2 = cryptoInfo.numBytesOfClearData;
                                                    iArr2[0] = iArr2[0] + iPosition;
                                                }
                                                this.p.queueSecureInputBuffer(this.D, 0, cryptoInfo, j4, 0);
                                            } else {
                                                this.p.queueInputBuffer(this.D, 0, this.j.f3702c.limit(), j4, 0);
                                            }
                                            this.D = i;
                                            this.J = true;
                                            this.H = 0;
                                            this.O.f3475c++;
                                        }
                                    }
                                } else {
                                    this.j.a();
                                    if (this.H == i2) {
                                        this.H = 1;
                                    }
                                }
                                z2 = true;
                            }
                        }
                    }
                    if (!z2) {
                        break;
                        break;
                    }
                    i2 = 2;
                }
                z2 = z;
                if (!z2) {
                    break;
                    break;
                }
                i2 = 2;
            }
            wh1.w0();
        } else {
            xh2 xh2Var = this.f3461e;
            long j7 = j - this.f;
            yh2 yh2Var = xh2Var.f8384b;
            ni2 ni2VarValueAt = yh2Var.o.valueAt(xh2Var.f8383a);
            if (!yh2Var.F || j7 <= ni2VarValueAt.h()) {
                ni2VarValueAt.i(j7, true);
            } else {
                li2 li2Var = ni2VarValueAt.f6276a;
                synchronized (li2Var) {
                    if (li2Var.a()) {
                        int i11 = li2Var.k;
                        int i12 = li2Var.i;
                        int i13 = i11 + i12;
                        int i14 = li2Var.f5861a;
                        int i15 = (i13 - 1) % i14;
                        li2Var.k = i13 % i14;
                        li2Var.j += i12;
                        li2Var.i = 0;
                        j3 = li2Var.f5863c[i15] + ((long) li2Var.f5864d[i15]);
                    } else {
                        j3 = -1;
                    }
                }
                if (j3 != -1) {
                    ni2VarValueAt.k(j3);
                }
            }
            this.k.a();
            int iR3 = r(this.l, this.k, false);
            if (iR3 == -5) {
                F(this.l.f6454a);
            } else if (iR3 == -4) {
                wh1.h1(this.k.b());
                this.L = true;
                H();
            }
        }
        synchronized (this.O) {
        }
    }

    @Override // c.d.b.a.e.a.ad2
    public void s(boolean z) {
        this.O = new af2();
    }

    @Override // c.d.b.a.e.a.ad2
    public void v(long j, boolean z) {
        this.L = false;
        this.M = false;
        if (this.p != null) {
            this.C = -9223372036854775807L;
            this.D = -1;
            this.E = -1;
            this.N = true;
            this.F = false;
            this.m.clear();
            this.y = false;
            this.z = false;
            if (this.s || ((this.v && this.K) || this.I != 0)) {
                N();
                K();
            } else {
                this.p.flush();
                this.J = false;
            }
            if (!this.G || this.o == null) {
                return;
            }
            this.H = 1;
        }
    }

    @Override // c.d.b.a.e.a.sd2
    public boolean x() {
        return this.M;
    }

    @Override // c.d.b.a.e.a.ad2
    public void z() {
        this.o = null;
        N();
    }
}
