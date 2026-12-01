package c.d.b.a.e.a;

import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.util.Log;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class qe2 {
    public int A;
    public long B;
    public int C;
    public long D;
    public int E;
    public long F;
    public long G;
    public long H;
    public float I;
    public ae2[] J;
    public ByteBuffer[] K;
    public ByteBuffer L;
    public ByteBuffer M;
    public byte[] N;
    public int O;
    public int P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public long U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final re2 f6856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xe2 f6857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ae2[] f6858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final te2 f6859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConditionVariable f6860e = new ConditionVariable(true);
    public final long[] f;
    public final ke2 g;
    public final LinkedList<oe2> h;
    public AudioTrack i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public long o;
    public rd2 p;
    public rd2 q;
    public long r;
    public long s;
    public int t;
    public int u;
    public long v;
    public long w;
    public boolean x;
    public long y;
    public Method z;

    public qe2(ae2[] ae2VarArr, te2 te2Var) {
        this.f6859d = te2Var;
        if (hk2.f5025a >= 18) {
            try {
                this.z = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.g = hk2.f5025a >= 19 ? new le2() : new ke2();
        re2 re2Var = new re2();
        this.f6856a = re2Var;
        xe2 xe2Var = new xe2();
        this.f6857b = xe2Var;
        ae2[] ae2VarArr2 = {new ve2(), re2Var, xe2Var};
        this.f6858c = ae2VarArr2;
        System.arraycopy(ae2VarArr, 0, ae2VarArr2, 2, 0);
        this.f = new long[10];
        this.I = 1.0f;
        this.E = 0;
        this.S = 0;
        this.q = rd2.f7075c;
        this.P = -1;
        this.J = new ae2[0];
        this.K = new ByteBuffer[0];
        this.h = new LinkedList<>();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0085  */
    public final void a(String str, int i, int i2, int i3, int i4, int[] iArr) {
        int i5;
        this.A = hk2.i(i3, i);
        this.f6856a.f7083d = iArr;
        ae2[] ae2VarArr = this.f6858c;
        boolean zC = false;
        for (int i6 = 0; i6 < 3; i6++) {
            ae2 ae2Var = ae2VarArr[i6];
            try {
                zC |= ae2Var.c(i2, i, i3);
                if (ae2Var.a()) {
                    i = ae2Var.b();
                    ae2Var.e();
                    i3 = 2;
                }
            } catch (zd2 e2) {
                throw new me2(e2);
            }
        }
        if (zC) {
            g();
        }
        int i7 = 252;
        switch (i) {
            case 1:
                i5 = 4;
                break;
            case 2:
                i5 = 12;
                break;
            case 3:
                i5 = 28;
                break;
            case 4:
                i5 = 204;
                break;
            case 5:
                i5 = 220;
                break;
            case 6:
                i5 = 252;
                break;
            case 7:
                i5 = 1276;
                break;
            case 8:
                i5 = bd2.f3686a;
                break;
            default:
                throw new me2(c.a.a.a.a.o(38, "Unsupported channel count: ", i));
        }
        int i8 = hk2.f5025a;
        if (i8 > 23 || !"foster".equals(hk2.f5026b) || !"NVIDIA".equals(hk2.f5027c)) {
            i7 = i5;
        } else if (i != 3 && i != 5) {
            if (i != 7) {
                i7 = i5;
            } else {
                i7 = bd2.f3686a;
            }
        }
        if (i8 <= 25) {
            "fugu".equals(hk2.f5026b);
        }
        if (!zC && l() && this.l == i3 && this.j == i2 && this.k == i7) {
            return;
        }
        f();
        this.l = i3;
        this.j = i2;
        this.k = i7;
        this.m = 2;
        this.C = hk2.i(2, i);
        int minBufferSize = AudioTrack.getMinBufferSize(i2, i7, this.m);
        wh1.h1(minBufferSize != -2);
        int i9 = minBufferSize * 4;
        int iN = ((int) n(250000L)) * this.C;
        int iMax = (int) Math.max(minBufferSize, n(750000L) * ((long) this.C));
        if (i9 < iN) {
            i9 = iN;
        } else if (i9 > iMax) {
            i9 = iMax;
        }
        this.n = i9;
        this.o = m(i9 / this.C);
        e(this.q);
    }

    public final void b() {
        this.R = true;
        if (l()) {
            this.G = System.nanoTime() / 1000;
            this.i.play();
        }
    }

    public final boolean c(ByteBuffer byteBuffer, long j) throws ne2, pe2 {
        int i;
        ByteBuffer byteBuffer2 = this.L;
        wh1.Y(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (!l()) {
            this.f6860e.block();
            int i2 = this.S;
            int i3 = this.j;
            int i4 = this.k;
            int i5 = this.m;
            int i6 = this.n;
            AudioTrack audioTrack = i2 == 0 ? new AudioTrack(3, i3, i4, i5, i6, 1) : new AudioTrack(3, i3, i4, i5, i6, 1, i2);
            this.i = audioTrack;
            int state = audioTrack.getState();
            if (state != 1) {
                try {
                    this.i.release();
                } catch (Exception unused) {
                } catch (Throwable th) {
                    this.i = null;
                    throw th;
                }
                this.i = null;
                throw new ne2(state, this.j, this.k, this.n);
            }
            int audioSessionId = this.i.getAudioSessionId();
            if (this.S != audioSessionId) {
                this.S = audioSessionId;
                he2 he2Var = this.f6859d.f7474a.Q;
                he2Var.f4973a.post(new ge2(he2Var));
            }
            this.g.a(this.i, p());
            k();
            this.T = false;
            if (this.R) {
                b();
            }
        }
        if (p()) {
            if (this.i.getPlayState() == 2) {
                this.T = false;
                return false;
            }
            if (this.i.getPlayState() == 1 && this.g.b() != 0) {
                return false;
            }
        }
        boolean z = this.T;
        boolean zD = d();
        this.T = zD;
        if (z && !zD && this.i.getPlayState() != 1) {
            SystemClock.elapsedRealtime();
            te2 te2Var = this.f6859d;
            bd2.a(this.o);
            he2 he2Var2 = te2Var.f7474a.Q;
            he2Var2.f4973a.post(new ee2(he2Var2));
        }
        if (this.L == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (this.p != null) {
                if (!j()) {
                    return false;
                }
                this.h.add(new oe2(this.p, Math.max(0L, j), m(o())));
                this.p = null;
                g();
            }
            if (this.E == 0) {
                this.F = Math.max(0L, j);
                this.E = 1;
            } else {
                long jM = m(this.B / ((long) this.A)) + this.F;
                if (this.E != 1 || Math.abs(jM - j) <= 200000) {
                    i = 2;
                } else {
                    StringBuilder sb = new StringBuilder(80);
                    sb.append("Discontinuity detected [expected ");
                    sb.append(jM);
                    sb.append(", got ");
                    sb.append(j);
                    sb.append("]");
                    Log.e("AudioTrack", sb.toString());
                    i = 2;
                    this.E = 2;
                }
                if (this.E == i) {
                    this.F = (j - jM) + this.F;
                    this.E = 1;
                    this.f6859d.f7474a.W = true;
                }
            }
            this.B += (long) byteBuffer.remaining();
            this.L = byteBuffer;
        }
        h(j);
        if (this.L.hasRemaining()) {
            return false;
        }
        this.L = null;
        return true;
    }

    public final boolean d() {
        if (l()) {
            if (o() > this.g.b()) {
                return true;
            }
            if (p() && this.i.getPlayState() == 2 && this.i.getPlaybackHeadPosition() == 0) {
                return true;
            }
        }
        return false;
    }

    public final rd2 e(rd2 rd2Var) {
        xe2 xe2Var = this.f6857b;
        float f = rd2Var.f7076a;
        Objects.requireNonNull(xe2Var);
        int i = hk2.f5025a;
        float fMax = Math.max(0.1f, Math.min(f, 8.0f));
        xe2Var.f8354e = fMax;
        xe2 xe2Var2 = this.f6857b;
        Objects.requireNonNull(xe2Var2);
        xe2Var2.f = Math.max(0.1f, Math.min(1.0f, 8.0f));
        rd2 rd2Var2 = new rd2(fMax);
        rd2 rd2Var3 = this.p;
        if (rd2Var3 == null) {
            rd2Var3 = !this.h.isEmpty() ? this.h.getLast().f6460a : this.q;
        }
        if (!rd2Var2.equals(rd2Var3)) {
            if (l()) {
                this.p = rd2Var2;
            } else {
                this.q = rd2Var2;
            }
        }
        return this.q;
    }

    public final void f() {
        if (l()) {
            this.B = 0L;
            this.D = 0L;
            rd2 rd2Var = this.p;
            if (rd2Var != null) {
                this.q = rd2Var;
                this.p = null;
            } else if (!this.h.isEmpty()) {
                this.q = this.h.getLast().f6460a;
            }
            this.h.clear();
            this.r = 0L;
            this.s = 0L;
            this.L = null;
            this.M = null;
            int i = 0;
            while (true) {
                ae2[] ae2VarArr = this.J;
                if (i >= ae2VarArr.length) {
                    break;
                }
                ae2 ae2Var = ae2VarArr[i];
                ae2Var.i();
                this.K[i] = ae2Var.g();
                i++;
            }
            this.Q = false;
            this.P = -1;
            this.E = 0;
            this.H = 0L;
            this.v = 0L;
            this.u = 0;
            this.t = 0;
            this.w = 0L;
            this.x = false;
            this.y = 0L;
            if (this.i.getPlayState() == 3) {
                this.i.pause();
            }
            AudioTrack audioTrack = this.i;
            this.i = null;
            this.g.a(null, false);
            this.f6860e.close();
            new je2(this, audioTrack).start();
        }
    }

    public final void g() {
        ArrayList arrayList = new ArrayList();
        ae2[] ae2VarArr = this.f6858c;
        for (int i = 0; i < 3; i++) {
            ae2 ae2Var = ae2VarArr[i];
            if (ae2Var.a()) {
                arrayList.add(ae2Var);
            } else {
                ae2Var.i();
            }
        }
        int size = arrayList.size();
        this.J = (ae2[]) arrayList.toArray(new ae2[size]);
        this.K = new ByteBuffer[size];
        for (int i2 = 0; i2 < size; i2++) {
            ae2 ae2Var2 = this.J[i2];
            ae2Var2.i();
            this.K[i2] = ae2Var2.g();
        }
    }

    public final void h(long j) throws pe2 {
        ByteBuffer byteBuffer;
        int length = this.J.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.K[i - 1];
            } else {
                byteBuffer = this.L;
                if (byteBuffer == null) {
                    byteBuffer = ae2.f3467a;
                }
            }
            if (i == length) {
                i(byteBuffer, j);
            } else {
                ae2 ae2Var = this.J[i];
                ae2Var.j(byteBuffer);
                ByteBuffer byteBufferG = ae2Var.g();
                this.K[i] = byteBufferG;
                if (byteBufferG.hasRemaining()) {
                    i++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i--;
            }
        }
    }

    public final boolean i(ByteBuffer byteBuffer, long j) throws pe2 {
        int iWrite;
        if (!byteBuffer.hasRemaining()) {
            return true;
        }
        ByteBuffer byteBuffer2 = this.M;
        if (byteBuffer2 != null) {
            wh1.Y(byteBuffer2 == byteBuffer);
        } else {
            this.M = byteBuffer;
            if (hk2.f5025a < 21) {
                int iRemaining = byteBuffer.remaining();
                byte[] bArr = this.N;
                if (bArr == null || bArr.length < iRemaining) {
                    this.N = new byte[iRemaining];
                }
                int iPosition = byteBuffer.position();
                byteBuffer.get(this.N, 0, iRemaining);
                byteBuffer.position(iPosition);
                this.O = 0;
            }
        }
        int iRemaining2 = byteBuffer.remaining();
        if (hk2.f5025a < 21) {
            int iB = this.n - ((int) (this.D - (this.g.b() * ((long) this.C))));
            if (iB > 0) {
                iWrite = this.i.write(this.N, this.O, Math.min(iRemaining2, iB));
                if (iWrite > 0) {
                    this.O += iWrite;
                    byteBuffer.position(byteBuffer.position() + iWrite);
                }
            } else {
                iWrite = 0;
            }
        } else {
            iWrite = this.i.write(byteBuffer, iRemaining2, 1);
        }
        this.U = SystemClock.elapsedRealtime();
        if (iWrite < 0) {
            throw new pe2(iWrite);
        }
        this.D += (long) iWrite;
        if (iWrite != iRemaining2) {
            return false;
        }
        this.M = null;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final boolean j() {
        /*
            r9 = this;
            int r0 = r9.P
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != r1) goto Lb
            r9.P = r3
        L9:
            r0 = r2
            goto Lc
        Lb:
            r0 = r3
        Lc:
            int r4 = r9.P
            c.d.b.a.e.a.ae2[] r5 = r9.J
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.d()
        L1f:
            r9.h(r7)
            boolean r0 = r4.f()
            if (r0 != 0) goto L29
            return r3
        L29:
            int r0 = r9.P
            int r0 = r0 + r2
            r9.P = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.M
            if (r0 == 0) goto L3b
            r9.i(r0, r7)
            java.nio.ByteBuffer r0 = r9.M
            if (r0 == 0) goto L3b
            return r3
        L3b:
            r9.P = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.qe2.j():boolean");
    }

    public final void k() {
        if (l()) {
            if (hk2.f5025a >= 21) {
                this.i.setVolume(this.I);
                return;
            }
            AudioTrack audioTrack = this.i;
            float f = this.I;
            audioTrack.setStereoVolume(f, f);
        }
    }

    public final boolean l() {
        return this.i != null;
    }

    public final long m(long j) {
        return (j * 1000000) / ((long) this.j);
    }

    public final long n(long j) {
        return (j * ((long) this.j)) / 1000000;
    }

    public final long o() {
        return this.D / ((long) this.C);
    }

    public final boolean p() {
        int i;
        return hk2.f5025a < 23 && ((i = this.m) == 5 || i == 6);
    }
}
