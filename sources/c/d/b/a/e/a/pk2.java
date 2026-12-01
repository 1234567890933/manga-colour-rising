package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(16)
public final class pk2 extends wg2 {
    public static final int[] q0 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public final Context Q;
    public final rk2 R;
    public final al2 S;
    public final boolean T;
    public final long[] U;
    public nd2[] V;
    public ok2 W;
    public Surface X;
    public Surface Y;
    public boolean Z;
    public long a0;
    public long b0;
    public int c0;
    public int d0;
    public int e0;
    public float f0;
    public int g0;
    public int h0;
    public int i0;
    public float j0;
    public int k0;
    public int l0;
    public int m0;
    public float n0;
    public long o0;
    public int p0;

    public pk2(Context context, yg2 yg2Var, Handler handler, bl2 bl2Var) {
        super(2, yg2Var);
        this.Q = context.getApplicationContext();
        this.R = new rk2(context);
        this.S = new al2(handler, bl2Var);
        this.T = hk2.f5025a <= 22 && "foster".equals(hk2.f5026b) && "NVIDIA".equals(hk2.f5027c);
        this.U = new long[10];
        this.o0 = -9223372036854775807L;
        this.a0 = -9223372036854775807L;
        this.g0 = -1;
        this.h0 = -1;
        this.j0 = -1.0f;
        this.f0 = -1.0f;
        V();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    public static int Z(String str, int i, int i2) {
        byte b2;
        int iB;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        int i3 = 4;
        switch (str) {
            case "video/3gpp":
                b2 = 0;
                break;
            case "video/hevc":
                b2 = 4;
                break;
            case "video/mp4v-es":
                b2 = 1;
                break;
            case "video/avc":
                b2 = 2;
                break;
            case "video/x-vnd.on2.vp8":
                b2 = 3;
                break;
            case "video/x-vnd.on2.vp9":
                b2 = 5;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0 || b2 == 1) {
            iB = i * i2;
            i3 = 2;
        } else if (b2 != 2) {
            if (b2 == 3) {
                iB = i * i2;
                i3 = 2;
            } else {
                if (b2 != 4 && b2 != 5) {
                    return -1;
                }
                iB = i * i2;
            }
        } else {
            if ("BRAVIA 4K 2015".equals(hk2.f5028d)) {
                return -1;
            }
            iB = hk2.b(i2, 16) * hk2.b(i, 16) * 256;
            i3 = 2;
        }
        return (iB * 3) / (i3 + i3);
    }

    public static boolean a0(boolean z, nd2 nd2Var, nd2 nd2Var2) {
        if (nd2Var.g.equals(nd2Var2.g)) {
            int i = nd2Var.n;
            if (i == -1) {
                i = 0;
            }
            int i2 = nd2Var2.n;
            if (i2 == -1) {
                i2 = 0;
            }
            if (i == i2) {
                if (z) {
                    return true;
                }
                if (nd2Var.k == nd2Var2.k && nd2Var.l == nd2Var2.l) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:135:0x0210 A[PHI: r13
      0x0210: PHI (r13v8 java.lang.String) = (r13v1 java.lang.String), (r13v1 java.lang.String), (r13v11 java.lang.String), (r13v11 java.lang.String) binds: [B:134:0x020e, B:128:0x01f2, B:122:0x01df, B:105:0x0160] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    /* JADX WARN: Code duplicated, block: B:152:0x026b A[PHI: r10 r11
      0x026b: PHI (r10v21 java.lang.String) = (r10v19 java.lang.String), (r10v25 java.lang.String) binds: [B:151:0x0269, B:146:0x024c] A[DONT_GENERATE, DONT_INLINE]
      0x026b: PHI (r11v8 java.lang.String) = (r11v7 java.lang.String), (r11v12 java.lang.String) binds: [B:151:0x0269, B:146:0x024c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:172:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:95:0x014a  */
    @Override // c.d.b.a.e.a.wg2
    public final int A(yg2 yg2Var, nd2 nd2Var) {
        boolean z;
        boolean zA;
        int i;
        int i2;
        String str;
        byte b2;
        String str2;
        String strValueOf;
        String str3;
        String str4;
        int i3;
        Pair pair;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        StringBuilder sb;
        String str5;
        Integer numValueOf;
        int i4;
        String str6 = nd2Var.g;
        int i5 = 0;
        if (!wh1.A0(str6)) {
            return 0;
        }
        ff2 ff2Var = nd2Var.j;
        if (ff2Var != null) {
            boolean z2 = false;
            for (int i6 = 0; i6 < ff2Var.f4544d; i6++) {
                z2 |= ff2Var.f4542b[i6].f;
            }
            if (true != z2) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        ug2 ug2VarA = eh2.a(str6, z);
        if (ug2VarA == null) {
            return 1;
        }
        String str7 = nd2Var.f6249d;
        if (str7 == null || ug2VarA.f7694e == null) {
            zA = true;
        } else {
            String strTrim = str7.trim();
            if (strTrim.startsWith("avc1") || strTrim.startsWith("avc3")) {
                str = "video/avc";
            } else if (strTrim.startsWith("hev1") || strTrim.startsWith("hvc1")) {
                str = "video/hevc";
            } else if (strTrim.startsWith("vp9")) {
                str = "video/x-vnd.on2.vp9";
            } else if (strTrim.startsWith("vp8")) {
                str = "video/x-vnd.on2.vp8";
            } else if (strTrim.startsWith("mp4a")) {
                str = "audio/mp4a-latm";
            } else if (strTrim.startsWith("ac-3") || strTrim.startsWith("dac3")) {
                str = "audio/ac3";
            } else if (strTrim.startsWith("ec-3") || strTrim.startsWith("dec3")) {
                str = "audio/eac3";
            } else if (strTrim.startsWith("dtsc") || strTrim.startsWith("dtse")) {
                str = "audio/vnd.dts";
            } else if (strTrim.startsWith("dtsh") || strTrim.startsWith("dtsl")) {
                str = "audio/vnd.dts.hd";
            } else if (strTrim.startsWith("opus")) {
                str = "audio/opus";
            } else {
                str = strTrim.startsWith("vorbis") ? "audio/vorbis" : null;
            }
            if (str != null) {
                if (ug2VarA.f7694e.equals(str)) {
                    Pattern pattern = eh2.f4328a;
                    String[] strArrSplit = str7.split("\\.");
                    switch (strArrSplit[0]) {
                        case "avc1":
                            b2 = 2;
                            break;
                        case "avc2":
                            b2 = 3;
                            break;
                        case "hev1":
                            b2 = 0;
                            break;
                        case "hvc1":
                            b2 = 1;
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    if (b2 == 0 || b2 == 1) {
                        str2 = "Ignoring malformed HEVC codec string: ";
                        if (strArrSplit.length < 4) {
                            if (str7.length() != 0) {
                                str4 = str2.concat(str7);
                            } else {
                                str4 = new String("Ignoring malformed HEVC codec string: ");
                            }
                            Log.w("MediaCodecUtil", str4);
                            pair = null;
                        } else {
                            Matcher matcher = eh2.f4328a.matcher(strArrSplit[1]);
                            if (matcher.matches()) {
                                String strGroup = matcher.group(1);
                                if ("1".equals(strGroup)) {
                                    i3 = 1;
                                } else if ("2".equals(strGroup)) {
                                    i3 = 2;
                                } else {
                                    strValueOf = String.valueOf(strGroup);
                                    str3 = "Unknown HEVC profile string: ";
                                    if (strValueOf.length() != 0) {
                                        str4 = str3.concat(strValueOf);
                                    } else {
                                        str4 = new String("Unknown HEVC profile string: ");
                                    }
                                }
                                Integer num = eh2.f4332e.get(strArrSplit[3]);
                                if (num == null) {
                                    strValueOf = String.valueOf(matcher.group(1));
                                    str3 = "Unknown HEVC level string: ";
                                    if (strValueOf.length() != 0) {
                                        str4 = str3.concat(strValueOf);
                                    } else {
                                        str4 = new String("Unknown HEVC level string: ");
                                    }
                                } else {
                                    pair = new Pair(Integer.valueOf(i3), num);
                                }
                            } else if (str7.length() != 0) {
                                str4 = str2.concat(str7);
                            } else {
                                str4 = new String("Ignoring malformed HEVC codec string: ");
                            }
                            Log.w("MediaCodecUtil", str4);
                            pair = null;
                        }
                    } else if (b2 == 2 || b2 == 3) {
                        int length = strArrSplit.length;
                        str2 = "Ignoring malformed AVC codec string: ";
                        if (length < 2) {
                            if (str7.length() != 0) {
                                str4 = str2.concat(str7);
                            } else {
                                str4 = new String("Ignoring malformed AVC codec string: ");
                            }
                            Log.w("MediaCodecUtil", str4);
                            pair = null;
                        } else {
                            try {
                                if (strArrSplit[1].length() == 6) {
                                    numValueOf = Integer.valueOf(Integer.parseInt(strArrSplit[1].substring(0, 2), 16));
                                    i4 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                                } else if (length >= 3) {
                                    numValueOf = Integer.valueOf(Integer.parseInt(strArrSplit[1]));
                                    i4 = Integer.parseInt(strArrSplit[2]);
                                } else {
                                    Log.w("MediaCodecUtil", str7.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(str7) : new String("Ignoring malformed AVC codec string: "));
                                    pair = null;
                                }
                                pair = new Pair(Integer.valueOf(eh2.f4330c.get(numValueOf.intValue())), Integer.valueOf(eh2.f4331d.get(Integer.valueOf(i4).intValue())));
                            } catch (NumberFormatException unused) {
                                if (str7.length() != 0) {
                                    str4 = str2.concat(str7);
                                } else {
                                    str4 = new String("Ignoring malformed AVC codec string: ");
                                }
                                Log.w("MediaCodecUtil", str4);
                            }
                        }
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        MediaCodecInfo.CodecCapabilities codecCapabilities = ug2VarA.f;
                        if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                        }
                        int length2 = codecProfileLevelArr.length;
                        while (true) {
                            if (i5 < length2) {
                                MediaCodecInfo.CodecProfileLevel codecProfileLevel = codecProfileLevelArr[i5];
                                if (codecProfileLevel.profile != ((Integer) pair.first).intValue() || codecProfileLevel.level < ((Integer) pair.second).intValue()) {
                                    i5++;
                                }
                            } else {
                                sb = new StringBuilder(str7.length() + 22 + str.length());
                                str5 = "codec.profileLevel, ";
                            }
                        }
                    }
                    zA = true;
                } else {
                    sb = new StringBuilder(str7.length() + 13 + str.length());
                    str5 = "codec.mime ";
                }
                ug2VarA.b(c.a.a.a.a.h(sb, str5, str7, ", ", str));
                zA = false;
            } else {
                zA = true;
            }
        }
        if (zA && (i = nd2Var.k) > 0 && (i2 = nd2Var.l) > 0) {
            if (hk2.f5025a >= 21) {
                zA = ug2VarA.a(i, i2, nd2Var.m);
            } else {
                zA = i * i2 <= eh2.b();
                if (!zA) {
                    int i7 = nd2Var.k;
                    int i8 = nd2Var.l;
                    String str8 = hk2.f5029e;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str8).length() + 56);
                    sb2.append("FalseCheck [legacyFrameSize, ");
                    sb2.append(i7);
                    sb2.append("x");
                    sb2.append(i8);
                    sb2.append("] [");
                    sb2.append(str8);
                    sb2.append("]");
                    Log.d("MediaCodecVideoRenderer", sb2.toString());
                }
            }
        }
        return (true == ug2VarA.f7691b ? 8 : 4) | (true != ug2VarA.f7692c ? 0 : 16) | (true == zA ? 3 : 2);
    }

    /* JADX WARN: Code duplicated, block: B:91:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x010b A[SYNTHETIC] */
    @Override // c.d.b.a.e.a.wg2
    public final void D(ug2 ug2Var, MediaCodec mediaCodec, nd2 nd2Var, MediaCrypto mediaCrypto) {
        ok2 ok2Var;
        Point point;
        Point point2;
        String str;
        Point point3;
        nd2[] nd2VarArr = this.V;
        int iMax = nd2Var.k;
        int iMax2 = nd2Var.l;
        int iMax3 = nd2Var.h;
        if (iMax3 == -1) {
            iMax3 = Z(nd2Var.g, iMax, iMax2);
        }
        if (nd2VarArr.length == 1) {
            ok2Var = new ok2(iMax, iMax2, iMax3);
        } else {
            boolean z = false;
            for (nd2 nd2Var2 : nd2VarArr) {
                if (a0(ug2Var.f7691b, nd2Var, nd2Var2)) {
                    int i = nd2Var2.k;
                    z |= i == -1 || nd2Var2.l == -1;
                    iMax = Math.max(iMax, i);
                    iMax2 = Math.max(iMax2, nd2Var2.l);
                    int iZ = nd2Var2.h;
                    if (iZ == -1) {
                        iZ = Z(nd2Var2.g, nd2Var2.k, nd2Var2.l);
                    }
                    iMax3 = Math.max(iMax3, iZ);
                }
            }
            if (z) {
                Log.w("MediaCodecVideoRenderer", c.a.a.a.a.p(66, "Resolutions unknown. Codec max resolution: ", iMax, "x", iMax2));
                int i2 = nd2Var.l;
                int i3 = nd2Var.k;
                int i4 = i2 > i3 ? i2 : i3;
                int i5 = i2 <= i3 ? i2 : i3;
                float f = i5 / i4;
                int[] iArr = q0;
                int i6 = 0;
                while (true) {
                    if (i6 < 9) {
                        int i7 = iArr[i6];
                        int[] iArr2 = iArr;
                        int i8 = (int) (i7 * f);
                        if (i7 > i4 && i8 > i5) {
                            int i9 = i4;
                            int i10 = i5;
                            if (hk2.f5025a >= 21) {
                                int i11 = i2 <= i3 ? i7 : i8;
                                if (i2 <= i3) {
                                    i7 = i8;
                                }
                                MediaCodecInfo.CodecCapabilities codecCapabilities = ug2Var.f;
                                if (codecCapabilities == null) {
                                    str = "align.caps";
                                } else {
                                    MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
                                    if (videoCapabilities == null) {
                                        str = "align.vCaps";
                                    } else {
                                        int widthAlignment = videoCapabilities.getWidthAlignment();
                                        int heightAlignment = videoCapabilities.getHeightAlignment();
                                        point2 = new Point(hk2.b(i11, widthAlignment) * widthAlignment, hk2.b(i7, heightAlignment) * heightAlignment);
                                    }
                                    point3 = point2;
                                    if (ug2Var.a(point2.x, point2.y, nd2Var.m)) {
                                        point = point3;
                                        break;
                                    }
                                    i6++;
                                    iArr = iArr2;
                                    i4 = i9;
                                    i5 = i10;
                                    f = f;
                                }
                                ug2Var.b(str);
                                point2 = null;
                                point3 = point2;
                                if (ug2Var.a(point2.x, point2.y, nd2Var.m)) {
                                    point = point3;
                                    break;
                                }
                                i6++;
                                iArr = iArr2;
                                i4 = i9;
                                i5 = i10;
                                f = f;
                            } else {
                                f = f;
                                int iB = hk2.b(i7, 16) * 16;
                                int iB2 = hk2.b(i8, 16) * 16;
                                if (iB * iB2 <= eh2.b()) {
                                    int i12 = i2 <= i3 ? iB : iB2;
                                    if (i2 <= i3) {
                                        iB = iB2;
                                    }
                                    point = new Point(i12, iB);
                                    break;
                                }
                                i6++;
                                iArr = iArr2;
                                i4 = i9;
                                i5 = i10;
                                f = f;
                            }
                        }
                    }
                    point = null;
                    break;
                }
                if (point != null) {
                    iMax = Math.max(iMax, point.x);
                    iMax2 = Math.max(iMax2, point.y);
                    iMax3 = Math.max(iMax3, Z(nd2Var.g, iMax, iMax2));
                    Log.w("MediaCodecVideoRenderer", c.a.a.a.a.p(57, "Codec max resolution adjusted to: ", iMax, "x", iMax2));
                }
            }
            ok2Var = new ok2(iMax, iMax2, iMax3);
        }
        this.W = ok2Var;
        boolean z2 = this.T;
        MediaFormat mediaFormatI = nd2Var.i();
        mediaFormatI.setInteger("max-width", ok2Var.f6496a);
        mediaFormatI.setInteger("max-height", ok2Var.f6497b);
        int i13 = ok2Var.f6498c;
        if (i13 != -1) {
            mediaFormatI.setInteger("max-input-size", i13);
        }
        if (z2) {
            mediaFormatI.setInteger("auto-frc", 0);
        }
        if (this.X == null) {
            wh1.h1(U(ug2Var.f7693d));
            if (this.Y == null) {
                this.Y = mk2.b(this.Q, ug2Var.f7693d);
            }
            this.X = this.Y;
        }
        mediaCodec.configure(mediaFormatI, this.X, (MediaCrypto) null, 0);
        int i14 = hk2.f5025a;
    }

    @Override // c.d.b.a.e.a.wg2
    public final void E(String str, long j, long j2) {
        al2 al2Var = this.S;
        al2Var.f3521a.post(new tk2(al2Var, str));
    }

    @Override // c.d.b.a.e.a.wg2
    public final void F(nd2 nd2Var) {
        super.F(nd2Var);
        al2 al2Var = this.S;
        al2Var.f3521a.post(new uk2(al2Var, nd2Var));
        float f = nd2Var.o;
        if (f == -1.0f) {
            f = 1.0f;
        }
        this.f0 = f;
        int i = nd2Var.n;
        if (i == -1) {
            i = 0;
        }
        this.e0 = i;
    }

    @Override // c.d.b.a.e.a.wg2
    public final void G(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        boolean z = false;
        if (mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top")) {
            z = true;
        }
        this.g0 = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        int integer = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        this.h0 = integer;
        float f = this.f0;
        this.j0 = f;
        if (hk2.f5025a >= 21) {
            int i = this.e0;
            if (i == 90 || i == 270) {
                int i2 = this.g0;
                this.g0 = integer;
                this.h0 = i2;
                this.j0 = 1.0f / f;
            }
        } else {
            this.i0 = this.e0;
        }
        mediaCodec.setVideoScalingMode(1);
    }

    @Override // c.d.b.a.e.a.wg2
    public final boolean I(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) {
        long j4;
        long j5;
        long j6;
        boolean z2;
        while (true) {
            int i3 = this.p0;
            if (i3 == 0) {
                break;
            }
            long[] jArr = this.U;
            long j7 = jArr[0];
            if (j3 < j7) {
                break;
            }
            this.o0 = j7;
            int i4 = i3 - 1;
            this.p0 = i4;
            System.arraycopy(jArr, 1, jArr, 0, i4);
        }
        if (!z) {
            long j8 = j3 - j;
            if (this.X != this.Y) {
                if (!this.Z) {
                    if (hk2.f5025a >= 21) {
                        S(mediaCodec, i, System.nanoTime());
                    } else {
                        R(mediaCodec, i);
                    }
                    return true;
                }
                if (this.f3460d != 2) {
                    return false;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long jNanoTime = System.nanoTime();
                rk2 rk2Var = this.R;
                long j9 = ((j8 - ((jElapsedRealtime * 1000) - j2)) * 1000) + jNanoTime;
                long j10 = j3 * 1000;
                if (rk2Var.h) {
                    if (j3 != rk2Var.f7119e) {
                        rk2Var.k++;
                        rk2Var.f = rk2Var.g;
                    }
                    long j11 = rk2Var.k;
                    if (j11 >= 6) {
                        j5 = rk2Var.f + ((j10 - rk2Var.j) / j11);
                        if (!rk2Var.a(j5, j9)) {
                            j4 = (rk2Var.i + j5) - rk2Var.j;
                        }
                    } else {
                        z2 = rk2Var.a(j10, j9) ? false : false;
                        j4 = j9;
                        j5 = j10;
                    }
                    rk2Var.h = z2;
                    j4 = j9;
                    j5 = j10;
                } else {
                    j4 = j9;
                    j5 = j10;
                }
                if (!rk2Var.h) {
                    rk2Var.j = j10;
                    rk2Var.i = j9;
                    rk2Var.k = 0L;
                    rk2Var.h = true;
                }
                rk2Var.f7119e = j3;
                rk2Var.g = j5;
                qk2 qk2Var = rk2Var.f7115a;
                if (qk2Var != null && qk2Var.f6902b != 0) {
                    long j12 = rk2Var.f7115a.f6902b;
                    long j13 = rk2Var.f7117c;
                    long j14 = (((j4 - j12) / j13) * j13) + j12;
                    if (j4 <= j14) {
                        j6 = j14 - j13;
                    } else {
                        j6 = j14;
                        j14 = j13 + j14;
                    }
                    if (j14 - j4 >= j4 - j6) {
                        j14 = j6;
                    }
                    j4 = j14 - rk2Var.f7118d;
                }
                long j15 = (j4 - jNanoTime) / 1000;
                if (j15 < -30000) {
                    wh1.U("dropVideoBuffer");
                    mediaCodec.releaseOutputBuffer(i, false);
                    wh1.w0();
                    af2 af2Var = this.O;
                    af2Var.f++;
                    this.c0++;
                    int i5 = this.d0 + 1;
                    this.d0 = i5;
                    af2Var.g = Math.max(i5, af2Var.g);
                    if (this.c0 == -1) {
                        Y();
                    }
                    return true;
                }
                if (hk2.f5025a >= 21) {
                    if (j15 >= 50000) {
                        return false;
                    }
                    S(mediaCodec, i, j4);
                    return true;
                }
                if (j15 >= 30000) {
                    return false;
                }
                if (j15 > 11000) {
                    try {
                        Thread.sleep((j15 - 10000) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                R(mediaCodec, i);
                return true;
            }
            if (!(j8 < -30000)) {
                return false;
            }
        }
        wh1.U("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        wh1.w0();
        this.O.f3477e++;
        return true;
    }

    @Override // c.d.b.a.e.a.wg2
    public final boolean M(ug2 ug2Var) {
        return this.X != null || U(ug2Var.f7693d);
    }

    @Override // c.d.b.a.e.a.wg2
    public final void N() {
        try {
            super.N();
        } finally {
            Surface surface = this.Y;
            if (surface != null) {
                if (this.X == surface) {
                    this.X = null;
                }
                surface.release();
                this.Y = null;
            }
        }
    }

    @Override // c.d.b.a.e.a.wg2, c.d.b.a.e.a.sd2
    public final boolean O() {
        Surface surface;
        if (super.O() && (this.Z || (((surface = this.Y) != null && this.X == surface) || this.p == null))) {
            this.a0 = -9223372036854775807L;
            return true;
        }
        if (this.a0 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.a0) {
            return true;
        }
        this.a0 = -9223372036854775807L;
        return false;
    }

    @Override // c.d.b.a.e.a.wg2
    public final void P(bf2 bf2Var) {
        int i = hk2.f5025a;
    }

    @Override // c.d.b.a.e.a.wg2
    public final boolean Q(MediaCodec mediaCodec, boolean z, nd2 nd2Var, nd2 nd2Var2) {
        if (!a0(z, nd2Var, nd2Var2)) {
            return false;
        }
        int i = nd2Var2.k;
        ok2 ok2Var = this.W;
        return i <= ok2Var.f6496a && nd2Var2.l <= ok2Var.f6497b && nd2Var2.h <= ok2Var.f6498c;
    }

    public final void R(MediaCodec mediaCodec, int i) {
        W();
        wh1.U("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        wh1.w0();
        this.O.f3476d++;
        this.d0 = 0;
        T();
    }

    @TargetApi(21)
    public final void S(MediaCodec mediaCodec, int i, long j) {
        W();
        wh1.U("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j);
        wh1.w0();
        this.O.f3476d++;
        this.d0 = 0;
        T();
    }

    public final void T() {
        if (this.Z) {
            return;
        }
        this.Z = true;
        al2 al2Var = this.S;
        al2Var.f3521a.post(new xk2(al2Var, this.X));
    }

    public final boolean U(boolean z) {
        return hk2.f5025a >= 23 && (!z || mk2.a(this.Q));
    }

    public final void V() {
        this.k0 = -1;
        this.l0 = -1;
        this.n0 = -1.0f;
        this.m0 = -1;
    }

    public final void W() {
        int i = this.k0;
        int i2 = this.g0;
        if (i == i2 && this.l0 == this.h0 && this.m0 == this.i0 && this.n0 == this.j0) {
            return;
        }
        this.S.a(i2, this.h0, this.i0, this.j0);
        this.k0 = this.g0;
        this.l0 = this.h0;
        this.m0 = this.i0;
        this.n0 = this.j0;
    }

    public final void X() {
        if (this.k0 == -1 && this.l0 == -1) {
            return;
        }
        this.S.a(this.g0, this.h0, this.i0, this.j0);
    }

    public final void Y() {
        if (this.c0 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.b0;
            al2 al2Var = this.S;
            al2Var.f3521a.post(new vk2(al2Var, this.c0, jElapsedRealtime - j));
            this.c0 = 0;
            this.b0 = jElapsedRealtime;
        }
    }

    @Override // c.d.b.a.e.a.sd2
    public final void o(int i, Object obj) {
        if (i == 1) {
            Surface surfaceB = (Surface) obj;
            if (surfaceB == null) {
                Surface surface = this.Y;
                if (surface != null) {
                    surfaceB = surface;
                } else {
                    ug2 ug2Var = this.q;
                    if (ug2Var != null && U(ug2Var.f7693d)) {
                        surfaceB = mk2.b(this.Q, ug2Var.f7693d);
                        this.Y = surfaceB;
                    }
                }
            }
            if (this.X == surfaceB) {
                if (surfaceB == null || surfaceB == this.Y) {
                    return;
                }
                X();
                if (this.Z) {
                    al2 al2Var = this.S;
                    al2Var.f3521a.post(new xk2(al2Var, this.X));
                    return;
                }
                return;
            }
            this.X = surfaceB;
            int i2 = this.f3460d;
            if (i2 == 1 || i2 == 2) {
                MediaCodec mediaCodec = this.p;
                if (hk2.f5025a < 23 || mediaCodec == null || surfaceB == null) {
                    N();
                    K();
                } else {
                    mediaCodec.setOutputSurface(surfaceB);
                }
            }
            if (surfaceB == null || surfaceB == this.Y) {
                V();
                this.Z = false;
                int i3 = hk2.f5025a;
            } else {
                X();
                this.Z = false;
                int i4 = hk2.f5025a;
                if (i2 == 2) {
                    this.a0 = -9223372036854775807L;
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.wg2, c.d.b.a.e.a.ad2
    public final void s(boolean z) {
        this.O = new af2();
        Objects.requireNonNull(this.f3458b);
        al2 al2Var = this.S;
        al2Var.f3521a.post(new sk2(al2Var, this.O));
        rk2 rk2Var = this.R;
        rk2Var.h = false;
        if (rk2Var.f7116b) {
            rk2Var.f7115a.f6903c.sendEmptyMessage(1);
        }
    }

    @Override // c.d.b.a.e.a.ad2
    public final void t(nd2[] nd2VarArr, long j) {
        this.V = nd2VarArr;
        if (this.o0 == -9223372036854775807L) {
            this.o0 = j;
            return;
        }
        int i = this.p0;
        if (i == 10) {
            long j2 = this.U[9];
            StringBuilder sb = new StringBuilder(65);
            sb.append("Too many stream changes, so dropping offset: ");
            sb.append(j2);
            Log.w("MediaCodecVideoRenderer", sb.toString());
        } else {
            this.p0 = i + 1;
        }
        this.U[this.p0 - 1] = j;
    }

    @Override // c.d.b.a.e.a.wg2, c.d.b.a.e.a.ad2
    public final void v(long j, boolean z) {
        super.v(j, z);
        this.Z = false;
        int i = hk2.f5025a;
        this.d0 = 0;
        int i2 = this.p0;
        if (i2 != 0) {
            this.o0 = this.U[i2 - 1];
            this.p0 = 0;
        }
        this.a0 = -9223372036854775807L;
    }

    @Override // c.d.b.a.e.a.ad2
    public final void w() {
        this.c0 = 0;
        this.b0 = SystemClock.elapsedRealtime();
        this.a0 = -9223372036854775807L;
    }

    @Override // c.d.b.a.e.a.ad2
    public final void y() {
        Y();
    }

    @Override // c.d.b.a.e.a.wg2, c.d.b.a.e.a.ad2
    public final void z() {
        this.g0 = -1;
        this.h0 = -1;
        this.j0 = -1.0f;
        this.f0 = -1.0f;
        this.o0 = -9223372036854775807L;
        this.p0 = 0;
        V();
        this.Z = false;
        int i = hk2.f5025a;
        rk2 rk2Var = this.R;
        if (rk2Var.f7116b) {
            rk2Var.f7115a.f6903c.sendEmptyMessage(2);
        }
        try {
            super.z();
            synchronized (this.O) {
            }
        } finally {
            synchronized (this.O) {
                al2 al2Var = this.S;
                al2Var.f3521a.post(new zk2(al2Var, this.O));
            }
        }
    }
}
