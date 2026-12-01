package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(16)
public final class ue2 extends wg2 implements zj2 {
    public final he2 Q;
    public final qe2 R;
    public boolean S;
    public int T;
    public int U;
    public long V;
    public boolean W;

    public ue2(yg2 yg2Var, gf2 gf2Var, boolean z, Handler handler, ie2 ie2Var) {
        super(1, yg2Var);
        this.R = new qe2(new ae2[0], new te2(this));
        this.Q = new he2(handler, ie2Var);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    @Override // c.d.b.a.e.a.wg2
    public final int A(yg2 yg2Var, nd2 nd2Var) {
        int i;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        String strO;
        boolean z;
        String strO2;
        String str = nd2Var.g;
        boolean z2 = false;
        if (!wh1.e0(str)) {
            return 0;
        }
        int i2 = hk2.f5025a;
        int i3 = i2 >= 21 ? 16 : 0;
        ug2 ug2VarA = eh2.a(str, false);
        if (ug2VarA == null) {
            return 1;
        }
        int i4 = 2;
        if (i2 < 21) {
            i4 = 3;
        } else {
            int i5 = nd2Var.t;
            if (i5 == -1) {
                i = nd2Var.s;
                if (i == -1) {
                    i4 = 3;
                } else {
                    codecCapabilities = ug2VarA.f;
                    if (codecCapabilities == null) {
                        strO = "channelCount.caps";
                    } else {
                        audioCapabilities = codecCapabilities.getAudioCapabilities();
                        if (audioCapabilities == null) {
                            strO = "channelCount.aCaps";
                        } else {
                            if (audioCapabilities.getMaxInputChannelCount() < i) {
                                strO = c.a.a.a.a.o(33, "channelCount.support, ", i);
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                i4 = 3;
                            }
                        }
                    }
                    ug2VarA.b(strO);
                    if (z2) {
                        i4 = 3;
                    }
                }
            } else {
                MediaCodecInfo.CodecCapabilities codecCapabilities2 = ug2VarA.f;
                if (codecCapabilities2 == null) {
                    strO2 = "sampleRate.caps";
                } else {
                    MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities2.getAudioCapabilities();
                    if (audioCapabilities2 == null) {
                        strO2 = "sampleRate.aCaps";
                    } else {
                        if (audioCapabilities2.isSampleRateSupported(i5)) {
                            z = true;
                        } else {
                            strO2 = c.a.a.a.a.o(31, "sampleRate.support, ", i5);
                        }
                        if (z) {
                            i = nd2Var.s;
                            if (i == -1) {
                                i4 = 3;
                            } else {
                                codecCapabilities = ug2VarA.f;
                                if (codecCapabilities == null) {
                                    strO = "channelCount.caps";
                                } else {
                                    audioCapabilities = codecCapabilities.getAudioCapabilities();
                                    if (audioCapabilities == null) {
                                        strO = "channelCount.aCaps";
                                    } else {
                                        if (audioCapabilities.getMaxInputChannelCount() < i) {
                                            strO = c.a.a.a.a.o(33, "channelCount.support, ", i);
                                        } else {
                                            z2 = true;
                                        }
                                        if (z2) {
                                            i4 = 3;
                                        }
                                    }
                                }
                                ug2VarA.b(strO);
                                if (z2) {
                                    i4 = 3;
                                }
                            }
                        }
                    }
                }
                ug2VarA.b(strO2);
                z = false;
                if (z) {
                    i = nd2Var.s;
                    if (i == -1) {
                        i4 = 3;
                    } else {
                        codecCapabilities = ug2VarA.f;
                        if (codecCapabilities == null) {
                            strO = "channelCount.caps";
                        } else {
                            audioCapabilities = codecCapabilities.getAudioCapabilities();
                            if (audioCapabilities == null) {
                                strO = "channelCount.aCaps";
                            } else {
                                if (audioCapabilities.getMaxInputChannelCount() < i) {
                                    strO = c.a.a.a.a.o(33, "channelCount.support, ", i);
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    i4 = 3;
                                }
                            }
                        }
                        ug2VarA.b(strO);
                        if (z2) {
                            i4 = 3;
                        }
                    }
                }
            }
        }
        return i3 | 4 | i4;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x01e3  */
    @Override // c.d.b.a.e.a.zj2
    public final long B() {
        long jMax;
        long jB;
        long jM;
        long jE;
        StringBuilder sb;
        String str;
        qe2 qe2Var = this.R;
        boolean zX = x();
        if (!qe2Var.l() || qe2Var.E == 0) {
            jMax = Long.MIN_VALUE;
        } else {
            if (qe2Var.i.getPlayState() == 3) {
                ke2 ke2Var = qe2Var.g;
                long jB2 = (ke2Var.b() * 1000000) / ((long) ke2Var.f5620c);
                if (jB2 != 0) {
                    long jNanoTime = System.nanoTime() / 1000;
                    if (jNanoTime - qe2Var.w >= 30000) {
                        long[] jArr = qe2Var.f;
                        int i = qe2Var.t;
                        jArr[i] = jB2 - jNanoTime;
                        qe2Var.t = (i + 1) % 10;
                        int i2 = qe2Var.u;
                        if (i2 < 10) {
                            qe2Var.u = i2 + 1;
                        }
                        qe2Var.w = jNanoTime;
                        qe2Var.v = 0L;
                        int i3 = 0;
                        while (true) {
                            int i4 = qe2Var.u;
                            if (i3 >= i4) {
                                break;
                            }
                            qe2Var.v = (qe2Var.f[i3] / ((long) i4)) + qe2Var.v;
                            i3++;
                        }
                    }
                    if (!qe2Var.p() && jNanoTime - qe2Var.y >= 500000) {
                        boolean zC = qe2Var.g.c();
                        qe2Var.x = zC;
                        if (zC) {
                            long jD = qe2Var.g.d() / 1000;
                            long jE2 = qe2Var.g.e();
                            if (jD >= qe2Var.G) {
                                if (Math.abs(jD - jNanoTime) > 5000000) {
                                    sb = new StringBuilder(136);
                                    str = "Spurious audio timestamp (system clock mismatch): ";
                                } else if (Math.abs(qe2Var.m(jE2) - jB2) > 5000000) {
                                    sb = new StringBuilder(138);
                                    str = "Spurious audio timestamp (frame position mismatch): ";
                                }
                                sb.append(str);
                                sb.append(jE2);
                                sb.append(", ");
                                sb.append(jD);
                                sb.append(", ");
                                sb.append(jNanoTime);
                                sb.append(", ");
                                sb.append(jB2);
                                Log.w("AudioTrack", sb.toString());
                                qe2Var.x = false;
                            } else {
                                qe2Var.x = false;
                            }
                        }
                        Method method = qe2Var.z;
                        if (method != null) {
                            try {
                                long jIntValue = (((long) ((Integer) method.invoke(qe2Var.i, null)).intValue()) * 1000) - qe2Var.o;
                                qe2Var.H = jIntValue;
                                long jMax2 = Math.max(jIntValue, 0L);
                                qe2Var.H = jMax2;
                                if (jMax2 > 5000000) {
                                    StringBuilder sb2 = new StringBuilder(61);
                                    sb2.append("Ignoring impossibly large audio latency: ");
                                    sb2.append(jMax2);
                                    Log.w("AudioTrack", sb2.toString());
                                    qe2Var.H = 0L;
                                }
                            } catch (Exception unused) {
                                qe2Var.z = null;
                            }
                        }
                        qe2Var.y = jNanoTime;
                    }
                }
            }
            long jNanoTime2 = System.nanoTime() / 1000;
            if (qe2Var.x) {
                jM = qe2Var.m(qe2Var.g.e() + qe2Var.n(jNanoTime2 - (qe2Var.g.d() / 1000)));
            } else {
                if (qe2Var.u == 0) {
                    ke2 ke2Var2 = qe2Var.g;
                    jB = (ke2Var2.b() * 1000000) / ((long) ke2Var2.f5620c);
                } else {
                    jB = jNanoTime2 + qe2Var.v;
                }
                jM = !zX ? jB - qe2Var.H : jB;
            }
            long j = qe2Var.F;
            while (!qe2Var.h.isEmpty() && jM >= qe2Var.h.getFirst().f6462c) {
                oe2 oe2VarRemove = qe2Var.h.remove();
                qe2Var.q = oe2VarRemove.f6460a;
                qe2Var.s = oe2VarRemove.f6462c;
                qe2Var.r = oe2VarRemove.f6461b - qe2Var.F;
            }
            if (qe2Var.q.f7076a == 1.0f) {
                jE = (jM + qe2Var.r) - qe2Var.s;
            } else if (qe2Var.h.isEmpty()) {
                xe2 xe2Var = qe2Var.f6857b;
                long j2 = xe2Var.k;
                if (j2 >= 1024) {
                    jE = hk2.e(jM - qe2Var.s, xe2Var.j, j2) + qe2Var.r;
                } else {
                    jE = ((long) (((double) qe2Var.q.f7076a) * (jM - qe2Var.s))) + qe2Var.r;
                }
            } else {
                jE = ((long) (((double) qe2Var.q.f7076a) * (jM - qe2Var.s))) + qe2Var.r;
            }
            jMax = j + jE;
        }
        if (jMax != Long.MIN_VALUE) {
            if (!this.W) {
                jMax = Math.max(this.V, jMax);
            }
            this.V = jMax;
            this.W = false;
        }
        return this.V;
    }

    @Override // c.d.b.a.e.a.wg2
    public final ug2 C(yg2 yg2Var, nd2 nd2Var, boolean z) {
        return eh2.a(nd2Var.g, false);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    @Override // c.d.b.a.e.a.wg2
    public final void D(ug2 ug2Var, MediaCodec mediaCodec, nd2 nd2Var, MediaCrypto mediaCrypto) {
        String str = ug2Var.f7690a;
        boolean z = true;
        if (hk2.f5025a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(hk2.f5027c)) {
            String str2 = hk2.f5026b;
            if (!str2.startsWith("zeroflte") && !str2.startsWith("herolte") && !str2.startsWith("heroqlte")) {
                z = false;
            }
        } else {
            z = false;
        }
        this.S = z;
        mediaCodec.configure(nd2Var.i(), (Surface) null, (MediaCrypto) null, 0);
    }

    @Override // c.d.b.a.e.a.wg2
    public final void E(String str, long j, long j2) {
        he2 he2Var = this.Q;
        he2Var.f4973a.post(new ce2(he2Var, str));
    }

    @Override // c.d.b.a.e.a.wg2
    public final void F(nd2 nd2Var) {
        super.F(nd2Var);
        he2 he2Var = this.Q;
        he2Var.f4973a.post(new de2(he2Var, nd2Var));
        this.T = "audio/raw".equals(nd2Var.g) ? nd2Var.u : 2;
        this.U = nd2Var.s;
    }

    @Override // c.d.b.a.e.a.wg2
    public final void G(MediaCodec mediaCodec, MediaFormat mediaFormat) throws cd2 {
        int i;
        int[] iArr;
        int integer = mediaFormat.getInteger("channel-count");
        int integer2 = mediaFormat.getInteger("sample-rate");
        if (this.S && integer == 6) {
            int i2 = this.U;
            if (i2 < 6) {
                int[] iArr2 = new int[i2];
                for (int i3 = 0; i3 < this.U; i3++) {
                    iArr2[i3] = i3;
                }
                iArr = iArr2;
            } else {
                iArr = null;
            }
            i = 6;
        } else {
            i = integer;
            iArr = null;
        }
        try {
            this.R.a("audio/raw", i, integer2, this.T, 0, iArr);
        } catch (me2 e2) {
            throw new cd2(e2);
        }
    }

    @Override // c.d.b.a.e.a.wg2
    public final boolean I(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws cd2 {
        if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            this.O.f3477e++;
            qe2 qe2Var = this.R;
            if (qe2Var.E == 1) {
                qe2Var.E = 2;
            }
            return true;
        }
        try {
            if (!this.R.c(byteBuffer, j3)) {
                return false;
            }
            mediaCodec.releaseOutputBuffer(i, false);
            this.O.f3476d++;
            return true;
        } catch (ne2 | pe2 e2) {
            throw new cd2(e2);
        }
    }

    @Override // c.d.b.a.e.a.wg2
    public final void J() throws cd2 {
        try {
            qe2 qe2Var = this.R;
            if (!qe2Var.Q && qe2Var.l() && qe2Var.j()) {
                ke2 ke2Var = qe2Var.g;
                long jO = qe2Var.o();
                ke2Var.h = ke2Var.b();
                ke2Var.g = SystemClock.elapsedRealtime() * 1000;
                ke2Var.i = jO;
                ke2Var.f5618a.stop();
                qe2Var.Q = true;
            }
        } catch (pe2 e2) {
            throw new cd2(e2);
        }
    }

    @Override // c.d.b.a.e.a.wg2, c.d.b.a.e.a.sd2
    public final boolean O() {
        return this.R.d() || super.O();
    }

    @Override // c.d.b.a.e.a.ad2, c.d.b.a.e.a.sd2
    public final zj2 e() {
        return this;
    }

    @Override // c.d.b.a.e.a.sd2
    public final void o(int i, Object obj) {
        if (i != 2) {
            return;
        }
        qe2 qe2Var = this.R;
        float fFloatValue = ((Float) obj).floatValue();
        if (qe2Var.I != fFloatValue) {
            qe2Var.I = fFloatValue;
            qe2Var.k();
        }
    }

    @Override // c.d.b.a.e.a.zj2
    public final rd2 p(rd2 rd2Var) {
        return this.R.e(rd2Var);
    }

    @Override // c.d.b.a.e.a.zj2
    public final rd2 q() {
        return this.R.q;
    }

    @Override // c.d.b.a.e.a.wg2, c.d.b.a.e.a.ad2
    public final void s(boolean z) {
        af2 af2Var = new af2();
        this.O = af2Var;
        he2 he2Var = this.Q;
        he2Var.f4973a.post(new be2(he2Var, af2Var));
        Objects.requireNonNull(this.f3458b);
    }

    @Override // c.d.b.a.e.a.wg2, c.d.b.a.e.a.ad2
    public final void v(long j, boolean z) {
        super.v(j, z);
        this.R.f();
        this.V = j;
        this.W = true;
    }

    @Override // c.d.b.a.e.a.ad2
    public final void w() {
        this.R.b();
    }

    @Override // c.d.b.a.e.a.wg2, c.d.b.a.e.a.sd2
    public final boolean x() {
        if (this.M) {
            qe2 qe2Var = this.R;
            if (!qe2Var.l() || (qe2Var.Q && !qe2Var.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // c.d.b.a.e.a.ad2
    public final void y() {
        qe2 qe2Var = this.R;
        qe2Var.R = false;
        if (qe2Var.l()) {
            qe2Var.v = 0L;
            qe2Var.u = 0;
            qe2Var.t = 0;
            qe2Var.w = 0L;
            qe2Var.x = false;
            qe2Var.y = 0L;
            ke2 ke2Var = qe2Var.g;
            if (ke2Var.g != -9223372036854775807L) {
                return;
            }
            ke2Var.f5618a.pause();
        }
    }

    @Override // c.d.b.a.e.a.wg2, c.d.b.a.e.a.ad2
    public final void z() {
        af2 af2Var;
        try {
            qe2 qe2Var = this.R;
            qe2Var.f();
            ae2[] ae2VarArr = qe2Var.f6858c;
            for (int i = 0; i < 3; i++) {
                ae2VarArr[i].h();
            }
            qe2Var.S = 0;
            qe2Var.R = false;
            try {
                super.z();
                synchronized (this.O) {
                }
            } finally {
                synchronized (this.O) {
                    this.Q.a(this.O);
                }
            }
        } catch (Throwable th) {
            try {
                super.z();
                synchronized (af2Var) {
                    throw th;
                }
            } finally {
                synchronized (this.O) {
                    this.Q.a(this.O);
                }
            }
        }
    }
}
