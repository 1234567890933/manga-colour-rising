package c.d.b.a.e.a;

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gg2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f4772a = hk2.g("vide");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4773b = hk2.g("soun");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f4774c = hk2.g("text");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f4775d = hk2.g("sbtl");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f4776e = hk2.g("subt");
    public static final int f = hk2.g("clcp");
    public static final int g = hk2.g("cenc");
    public static final int h = hk2.g("meta");

    /* JADX WARN: Code duplicated, block: B:297:0x0521 A[PHI: r4
      0x0521: PHI (r4v34 int) = (r4v31 int), (r4v30 int) binds: [B:295:0x0519, B:293:0x050d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d4 A[PHI: r7
      0x00d4: PHI (r7v3 int) = (r7v1 int), (r7v5 int) binds: [B:57:0x00c8, B:62:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x00d7 A[DONT_INVERT, PHI: r4 r7 r13
      0x00d7: PHI (r4v8 int) = (r4v7 int), (r4v11 int) binds: [B:56:0x00c6, B:64:0x00d5] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r7v2 int) = (r7v1 int), (r7v4 int) binds: [B:56:0x00c6, B:64:0x00d5] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r13v5 int) = (r13v4 int), (r13v6 int) binds: [B:56:0x00c6, B:64:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e2  */
    public static qg2 a(zf2 zf2Var, ag2 ag2Var, long j, ff2 ff2Var, boolean z) throws qd2 {
        int i;
        long jK;
        int i2;
        qg2 qg2Var;
        Pair pairCreate;
        ag2 ag2VarB;
        int[] iArr;
        Pair pair;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int[] iArr2;
        int i8;
        int[] iArr3;
        String str;
        String str2;
        List<byte[]> list;
        int iJ;
        int iIntValue;
        int iIntValue2;
        String str3;
        int i9;
        int i10;
        int i11;
        byte[] bArr;
        int i12;
        nd2 nd2VarB;
        String str4;
        long j2;
        List listSingletonList;
        int[] iArr4 = yd2.f8542c;
        int[] iArr5 = yd2.f8541b;
        zf2 zf2VarC = zf2Var.c(bg2.F);
        dk2 dk2Var = zf2VarC.b(bg2.T).P0;
        dk2Var.f(16);
        int iL = dk2Var.l();
        if (iL == f4773b) {
            i = 1;
        } else if (iL == f4772a) {
            i = 2;
        } else if (iL == f4774c || iL == f4775d || iL == f4776e || iL == f) {
            i = 3;
        } else {
            i = iL == h ? 4 : -1;
        }
        if (i == -1) {
            return null;
        }
        dk2 dk2Var2 = zf2Var.b(bg2.P).P0;
        dk2Var2.f(8);
        int iL2 = (dk2Var2.l() >> 24) & 255;
        dk2Var2.g(iL2 == 0 ? 8 : 16);
        int iL3 = dk2Var2.l();
        dk2Var2.g(4);
        int i13 = dk2Var2.f4129b;
        int i14 = iL2 == 0 ? 4 : 8;
        int i15 = 0;
        while (true) {
            if (i15 >= i14) {
                dk2Var2.g(i14);
            } else {
                if (dk2Var2.f4128a[i13 + i15] != -1) {
                    jK = iL2 == 0 ? dk2Var2.k() : dk2Var2.o();
                    if (jK != 0) {
                        break;
                    }
                    break;
                }
                i15++;
            }
            jK = -9223372036854775807L;
            break;
        }
        dk2Var2.g(16);
        int iL4 = dk2Var2.l();
        int iL5 = dk2Var2.l();
        dk2Var2.g(4);
        int iL6 = dk2Var2.l();
        int iL7 = dk2Var2.l();
        int i16 = 65536;
        if (iL4 == 0) {
            if (iL5 == 65536) {
                if (iL6 == -65536) {
                    if (iL7 == 0) {
                        i2 = 90;
                    } else {
                        iL6 = -65536;
                    }
                }
                iL5 = 65536;
            }
            iL4 = 0;
            if (iL4 != 0) {
                if (iL4 != -65536) {
                    i2 = 0;
                } else {
                    i2 = 0;
                }
            } else if (iL5 != -65536) {
                i16 = iL6;
                iL6 = i16;
                iL4 = 0;
                if (iL4 != -65536) {
                    i2 = 0;
                } else {
                    i2 = 0;
                }
            } else if (iL6 == 65536) {
                iL5 = -65536;
                i16 = iL6;
                iL6 = i16;
                iL4 = 0;
                if (iL4 != -65536) {
                    i2 = 0;
                } else {
                    i2 = 0;
                }
            } else if (iL7 == 0) {
                i2 = 270;
            } else {
                iL5 = -65536;
                iL6 = i16;
                iL4 = 0;
                if (iL4 != -65536) {
                    i2 = 0;
                } else {
                    i2 = 0;
                }
            }
        } else if (iL4 != 0) {
            if (iL4 != -65536 && iL5 == 0 && iL6 == 0 && iL7 == -65536) {
                i2 = 180;
            } else {
                i2 = 0;
            }
        } else if (iL5 != -65536) {
            i16 = iL6;
            iL6 = i16;
            iL4 = 0;
            if (iL4 != -65536) {
                i2 = 0;
            } else {
                i2 = 0;
            }
        } else if (iL6 == 65536) {
            iL5 = -65536;
            i16 = iL6;
            iL6 = i16;
            iL4 = 0;
            if (iL4 != -65536) {
                i2 = 0;
            } else {
                i2 = 0;
            }
        } else if (iL7 == 0) {
            i2 = 270;
        } else {
            iL5 = -65536;
            iL6 = i16;
            iL4 = 0;
            if (iL4 != -65536) {
                i2 = 0;
            } else {
                i2 = 0;
            }
        }
        long j3 = j == -9223372036854775807L ? jK : j;
        dk2 dk2Var3 = ag2Var.P0;
        dk2Var3.f(8);
        dk2Var3.g(((dk2Var3.l() >> 24) & 255) == 0 ? 8 : 16);
        long jK2 = dk2Var3.k();
        long jE = j3 != -9223372036854775807L ? hk2.e(j3, 1000000L, jK2) : -9223372036854775807L;
        zf2 zf2VarC2 = zf2VarC.c(bg2.G).c(bg2.H);
        dk2 dk2Var4 = zf2VarC.b(bg2.S).P0;
        dk2Var4.f(8);
        int iL8 = (dk2Var4.l() >> 24) & 255;
        dk2Var4.g(iL8 == 0 ? 8 : 16);
        long jK3 = dk2Var4.k();
        dk2Var4.g(iL8 == 0 ? 4 : 8);
        int iJ2 = dk2Var4.j();
        StringBuilder sb = new StringBuilder(3);
        sb.append((char) (((iJ2 >> 10) & 31) + 96));
        sb.append((char) (((iJ2 >> 5) & 31) + 96));
        sb.append((char) ((iJ2 & 31) + 96));
        Pair pairCreate2 = Pair.create(Long.valueOf(jK3), sb.toString());
        dk2 dk2Var5 = zf2VarC2.b(bg2.U).P0;
        String str5 = (String) pairCreate2.second;
        dk2Var5.f(12);
        int iL9 = dk2Var5.l();
        dg2 dg2Var = new dg2(iL9);
        int i17 = 0;
        while (i17 < iL9) {
            int i18 = dk2Var5.f4129b;
            int iL10 = dk2Var5.l();
            long j4 = jK2;
            int i19 = iL9;
            String str6 = "childAtomSize should be positive";
            wh1.y0(iL10 > 0, "childAtomSize should be positive");
            int iL11 = dk2Var5.l();
            if (iL11 == bg2.f3711c || iL11 == bg2.f3712d || iL11 == bg2.a0 || iL11 == bg2.l0 || iL11 == bg2.f3713e || iL11 == bg2.f || iL11 == bg2.g || iL11 == bg2.K0 || iL11 == bg2.L0) {
                iArr = iArr4;
                pair = pairCreate2;
                i3 = i2;
                int i20 = i17;
                i4 = i;
                dk2Var5.f(i18 + 16);
                dk2Var5.g(16);
                int iJ3 = dk2Var5.j();
                int iJ4 = dk2Var5.j();
                dk2Var5.g(50);
                int i21 = dk2Var5.f4129b;
                if (iL11 == bg2.a0) {
                    i5 = i20;
                    i6 = iL10;
                    i7 = i18;
                    iL11 = c(dk2Var5, i7, i6, dg2Var, i5);
                    dk2Var5.f(i21);
                } else {
                    i5 = i20;
                    i6 = iL10;
                    i7 = i18;
                }
                int i22 = -1;
                float fN = 1.0f;
                boolean z2 = false;
                String str7 = null;
                List<byte[]> listSingletonList2 = null;
                byte[] bArrCopyOfRange = null;
                while (i21 - i7 < i6) {
                    dk2Var5.f(i21);
                    int i23 = dk2Var5.f4129b;
                    int iL12 = dk2Var5.l();
                    if (iL12 != 0) {
                        i8 = iL12;
                    } else {
                        if (dk2Var5.f4129b - i7 == i6) {
                            break;
                        }
                        i8 = 0;
                    }
                    wh1.y0(i8 > 0, str6);
                    int iL13 = dk2Var5.l();
                    if (iL13 == bg2.I) {
                        wh1.h1(str7 == null);
                        dk2Var5.f(i23 + 8);
                        ik2 ik2VarA = ik2.a(dk2Var5);
                        list = ik2VarA.f5215a;
                        dg2Var.f4105c = ik2VarA.f5216b;
                        if (!z2) {
                            fN = ik2VarA.f5217c;
                        }
                        str2 = "video/avc";
                    } else {
                        if (iL13 != bg2.J) {
                            if (iL13 == bg2.M0) {
                                wh1.h1(str7 == null);
                                str2 = iL11 == bg2.K0 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                            } else if (iL13 == bg2.h) {
                                wh1.h1(str7 == null);
                                str2 = "video/3gpp";
                            } else {
                                if (iL13 == bg2.K) {
                                    wh1.h1(str7 == null);
                                    Pair<String, byte[]> pairB = b(dk2Var5, i23);
                                    String str8 = (String) pairB.first;
                                    listSingletonList2 = Collections.singletonList((byte[]) pairB.second);
                                    str7 = str8;
                                    iArr3 = iArr5;
                                    str = str6;
                                    break;
                                }
                                if (iL13 == bg2.j0) {
                                    dk2Var5.f(i23 + 8);
                                    fN = dk2Var5.n() / dk2Var5.n();
                                    iArr3 = iArr5;
                                    str = str6;
                                    z2 = true;
                                } else if (iL13 != bg2.I0) {
                                    iArr3 = iArr5;
                                    str = str6;
                                    if (iL13 != bg2.H0) {
                                        break;
                                        break;
                                    }
                                    int i24 = dk2Var5.i();
                                    dk2Var5.g(3);
                                    if (i24 == 0) {
                                        int i25 = dk2Var5.i();
                                        if (i25 == 0) {
                                            i22 = 0;
                                        } else if (i25 == 1) {
                                            i22 = 1;
                                        } else if (i25 == 2) {
                                            i22 = 2;
                                        } else if (i25 == 3) {
                                            i22 = 3;
                                        }
                                    }
                                } else {
                                    int i26 = i23 + 8;
                                    while (true) {
                                        if (i26 - i23 >= i8) {
                                            iArr3 = iArr5;
                                            str = str6;
                                            bArrCopyOfRange = null;
                                            break;
                                        }
                                        dk2Var5.f(i26);
                                        int iL14 = dk2Var5.l();
                                        iArr3 = iArr5;
                                        str = str6;
                                        if (dk2Var5.l() == bg2.J0) {
                                            bArrCopyOfRange = Arrays.copyOfRange(dk2Var5.f4128a, i26, iL14 + i26);
                                            break;
                                            break;
                                        }
                                        i26 += iL14;
                                        str6 = str;
                                        iArr5 = iArr3;
                                    }
                                }
                            }
                            str7 = str2;
                            iArr3 = iArr5;
                            str = str6;
                            break;
                            break;
                        }
                        wh1.h1(str7 == null);
                        dk2Var5.f(i23 + 8);
                        nk2 nk2VarA = nk2.a(dk2Var5);
                        list = nk2VarA.f6296a;
                        dg2Var.f4105c = nk2VarA.f6297b;
                        str2 = "video/hevc";
                        i21 += i8;
                        str6 = str;
                        iArr5 = iArr3;
                    }
                    listSingletonList2 = list;
                    str7 = str2;
                    iArr3 = iArr5;
                    str = str6;
                    break;
                    i21 += i8;
                    str6 = str;
                    iArr5 = iArr3;
                }
                iArr2 = iArr5;
                if (str7 != null) {
                    dg2Var.f4104b = nd2.a(Integer.toString(iL3), str7, null, -1, iJ3, iJ4, listSingletonList2, i3, fN, bArrCopyOfRange, i22, null, ff2Var);
                }
            } else {
                if (iL11 == bg2.j || iL11 == bg2.b0 || iL11 == bg2.o || iL11 == bg2.q || iL11 == bg2.s || iL11 == bg2.v || iL11 == bg2.t || iL11 == bg2.u || iL11 == bg2.y0 || iL11 == bg2.z0 || iL11 == bg2.m || iL11 == bg2.n || iL11 == bg2.k || iL11 == bg2.O0) {
                    pair = pairCreate2;
                    i4 = i;
                    dk2Var5.f(i18 + 16);
                    if (z) {
                        iJ = dk2Var5.j();
                        dk2Var5.g(6);
                    } else {
                        dk2Var5.g(8);
                        iJ = 0;
                    }
                    if (iJ == 0 || iJ == 1) {
                        int i27 = i2;
                        int iJ5 = dk2Var5.j();
                        dk2Var5.g(6);
                        byte[] bArr2 = dk2Var5.f4128a;
                        int i28 = dk2Var5.f4129b;
                        int i29 = i28 + 1;
                        dk2Var5.f4129b = i29;
                        byte b2 = bArr2[i28];
                        i3 = i27;
                        int i30 = i29 + 1;
                        dk2Var5.f4129b = i30;
                        byte b3 = bArr2[i29];
                        dk2Var5.f4129b = i30 + 2;
                        iIntValue = ((b2 & 255) << 8) | (b3 & 255);
                        if (iJ == 1) {
                            dk2Var5.g(16);
                        }
                        iIntValue2 = iJ5;
                    } else {
                        if (iJ == 2) {
                            dk2Var5.g(16);
                            int i31 = i2;
                            iIntValue = (int) Math.round(Double.longBitsToDouble(dk2Var5.m()));
                            iIntValue2 = dk2Var5.n();
                            dk2Var5.g(20);
                            i3 = i31;
                        }
                        i5 = i9;
                        i6 = i11;
                        i7 = i10;
                        iArr2 = iArr5;
                    }
                    int i32 = dk2Var5.f4129b;
                    if (iL11 == bg2.b0) {
                        iL11 = c(dk2Var5, i18, iL10, dg2Var, i17);
                        dk2Var5.f(i32);
                    }
                    if (iL11 == bg2.o) {
                        str3 = "audio/ac3";
                    } else if (iL11 == bg2.q) {
                        str3 = "audio/eac3";
                    } else if (iL11 == bg2.s) {
                        str3 = "audio/vnd.dts";
                    } else if (iL11 == bg2.t || iL11 == bg2.u) {
                        str3 = "audio/vnd.dts.hd";
                    } else if (iL11 == bg2.v) {
                        str3 = "audio/vnd.dts.hd;profile=lbr";
                    } else if (iL11 == bg2.y0) {
                        str3 = "audio/3gpp";
                    } else if (iL11 == bg2.z0) {
                        str3 = "audio/amr-wb";
                    } else if (iL11 == bg2.m || iL11 == bg2.n) {
                        str3 = "audio/raw";
                    } else if (iL11 == bg2.k) {
                        str3 = "audio/mpeg";
                    } else {
                        str3 = iL11 == bg2.O0 ? "audio/alac" : null;
                    }
                    i9 = i17;
                    byte[] bArr3 = null;
                    while (i32 - i18 < iL10) {
                        dk2Var5.f(i32);
                        int iL15 = dk2Var5.l();
                        int i33 = iL10;
                        wh1.y0(iL15 > 0, "childAtomSize should be positive");
                        int iL16 = dk2Var5.l();
                        int i34 = i18;
                        int i35 = bg2.K;
                        if (iL16 != i35) {
                            bArr = bArr3;
                            if (!z || iL16 != bg2.l) {
                                if (iL16 == bg2.p) {
                                    dk2Var5.f(i32 + 8);
                                    String string = Integer.toString(iL3);
                                    int i36 = iArr5[(dk2Var5.i() & 192) >> 6];
                                    int i37 = dk2Var5.i();
                                    int i38 = iArr4[(i37 & 56) >> 3];
                                    if ((i37 & 4) != 0) {
                                        i38++;
                                    }
                                    nd2VarB = nd2.b(string, "audio/ac3", i38, i36, ff2Var, str5);
                                } else if (iL16 == bg2.r) {
                                    dk2Var5.f(i32 + 8);
                                    String string2 = Integer.toString(iL3);
                                    dk2Var5.g(2);
                                    int i39 = iArr5[(dk2Var5.i() & 192) >> 6];
                                    int i40 = dk2Var5.i();
                                    int i41 = iArr4[(i40 & 14) >> 1];
                                    if ((i40 & 1) != 0) {
                                        i41++;
                                    }
                                    nd2VarB = nd2.b(string2, "audio/eac3", i41, i39, ff2Var, str5);
                                } else if (iL16 == bg2.w) {
                                    nd2VarB = nd2.b(Integer.toString(iL3), str3, iIntValue2, iIntValue, ff2Var, str5);
                                } else if (iL16 == bg2.O0) {
                                    byte[] bArr4 = new byte[iL15];
                                    dk2Var5.f(i32);
                                    iArr4 = iArr4;
                                    System.arraycopy(dk2Var5.f4128a, dk2Var5.f4129b, bArr4, 0, iL15);
                                    dk2Var5.f4129b += iL15;
                                    bArr3 = bArr4;
                                } else {
                                    iArr4 = iArr4;
                                    bArr3 = bArr;
                                }
                                dg2Var.f4104b = nd2VarB;
                                iArr4 = iArr4;
                                bArr3 = bArr;
                            }
                            i32 += iL15;
                            iL10 = i33;
                            i18 = i34;
                            iArr4 = iArr4;
                        } else {
                            bArr = bArr3;
                        }
                        boolean z3 = false;
                        if (iL16 != i35) {
                            i12 = dk2Var5.f4129b;
                            while (true) {
                                if (i12 - i32 >= iL15) {
                                    i12 = -1;
                                    break;
                                }
                                dk2Var5.f(i12);
                                int iL17 = dk2Var5.l();
                                wh1.y0(iL17 > 0 ? true : z3, "childAtomSize should be positive");
                                if (dk2Var5.l() == bg2.K) {
                                    break;
                                }
                                i12 += iL17;
                                z3 = false;
                            }
                        } else {
                            i12 = i32;
                        }
                        if (i12 != -1) {
                            Pair<String, byte[]> pairB2 = b(dk2Var5, i12);
                            str3 = (String) pairB2.first;
                            bArr3 = (byte[]) pairB2.second;
                            if ("audio/mp4a-latm".equals(str3)) {
                                ck2 ck2Var = new ck2(bArr3, bArr3.length);
                                int iA = wj2.a(ck2Var);
                                int iB = wj2.b(ck2Var);
                                int iA2 = ck2Var.a(4);
                                if (iA == 5 || iA == 29) {
                                    iB = wj2.b(ck2Var);
                                    if (wj2.a(ck2Var) == 22) {
                                        iA2 = ck2Var.a(4);
                                    }
                                }
                                int i42 = wj2.f8172c[iA2];
                                wh1.Y(i42 != -1);
                                Pair pairCreate3 = Pair.create(Integer.valueOf(iB), Integer.valueOf(i42));
                                iIntValue = ((Integer) pairCreate3.first).intValue();
                                iIntValue2 = ((Integer) pairCreate3.second).intValue();
                            }
                        } else {
                            bArr3 = bArr;
                        }
                        i32 += iL15;
                        iL10 = i33;
                        i18 = i34;
                        iArr4 = iArr4;
                    }
                    iArr = iArr4;
                    i10 = i18;
                    byte[] bArr5 = bArr3;
                    i11 = iL10;
                    if (dg2Var.f4104b == null && str3 != null) {
                        dg2Var.f4104b = nd2.c(Integer.toString(iL3), str3, null, -1, iIntValue2, iIntValue, true != "audio/raw".equals(str3) ? -1 : 2, bArr5 == null ? null : Collections.singletonList(bArr5), ff2Var, 0, str5);
                    }
                    i5 = i9;
                    i6 = i11;
                    i7 = i10;
                    iArr2 = iArr5;
                } else {
                    int i43 = bg2.k0;
                    if (iL11 == i43 || iL11 == bg2.u0 || iL11 == bg2.v0 || iL11 == bg2.w0 || iL11 == bg2.x0) {
                        dk2Var5.f(i18 + 16);
                        String str9 = "application/ttml+xml";
                        if (iL11 == i43) {
                            pair = pairCreate2;
                            i4 = i;
                        } else {
                            if (iL11 == bg2.u0) {
                                int i44 = iL10 - 16;
                                byte[] bArr6 = new byte[i44];
                                i4 = i;
                                pair = pairCreate2;
                                System.arraycopy(dk2Var5.f4128a, dk2Var5.f4129b, bArr6, 0, i44);
                                dk2Var5.f4129b += i44;
                                listSingletonList = Collections.singletonList(bArr6);
                                j2 = Long.MAX_VALUE;
                                str4 = "application/x-quicktime-tx3g";
                            } else {
                                pair = pairCreate2;
                                i4 = i;
                                if (iL11 == bg2.v0) {
                                    str9 = "application/x-mp4-vtt";
                                } else if (iL11 == bg2.w0) {
                                    str4 = "application/ttml+xml";
                                    j2 = 0;
                                    listSingletonList = null;
                                } else {
                                    if (iL11 != bg2.x0) {
                                        throw new IllegalStateException();
                                    }
                                    dg2Var.f4106d = 1;
                                    str9 = "application/x-mp4-cea-608";
                                }
                            }
                            dg2Var.f4104b = nd2.e(Integer.toString(iL3), str4, null, 0, str5, ff2Var, j2, listSingletonList);
                        }
                        j2 = Long.MAX_VALUE;
                        listSingletonList = null;
                        str4 = str9;
                        dg2Var.f4104b = nd2.e(Integer.toString(iL3), str4, null, 0, str5, ff2Var, j2, listSingletonList);
                    } else {
                        if (iL11 == bg2.N0) {
                            dg2Var.f4104b = new nd2(Integer.toString(iL3), null, "application/x-camera-motion", null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, null, ff2Var, null);
                        }
                        iArr = iArr4;
                        iArr2 = iArr5;
                        pair = pairCreate2;
                        i3 = i2;
                        i7 = i18;
                        i6 = iL10;
                        i5 = i17;
                        i4 = i;
                    }
                }
                iArr = iArr4;
                i10 = i18;
                i11 = iL10;
                i9 = i17;
                i3 = i2;
                i5 = i9;
                i6 = i11;
                i7 = i10;
                iArr2 = iArr5;
            }
            dk2Var5.f(i7 + i6);
            i17 = i5 + 1;
            iL9 = i19;
            jK2 = j4;
            i = i4;
            pairCreate2 = pair;
            i2 = i3;
            iArr5 = iArr2;
            iArr4 = iArr;
        }
        Pair pair2 = pairCreate2;
        long j5 = jK2;
        int i45 = i;
        zf2 zf2VarC3 = zf2Var.c(bg2.Q);
        if (zf2VarC3 == null || (ag2VarB = zf2VarC3.b(bg2.R)) == null) {
            qg2Var = null;
            pairCreate = Pair.create(null, null);
        } else {
            dk2 dk2Var6 = ag2VarB.P0;
            dk2Var6.f(8);
            int iL18 = (dk2Var6.l() >> 24) & 255;
            int iN = dk2Var6.n();
            long[] jArr = new long[iN];
            long[] jArr2 = new long[iN];
            for (int i46 = 0; i46 < iN; i46++) {
                jArr[i46] = iL18 == 1 ? dk2Var6.o() : dk2Var6.k();
                jArr2[i46] = iL18 == 1 ? dk2Var6.m() : dk2Var6.l();
                byte[] bArr7 = dk2Var6.f4128a;
                int i47 = dk2Var6.f4129b;
                int i48 = i47 + 1;
                dk2Var6.f4129b = i48;
                byte b4 = bArr7[i47];
                dk2Var6.f4129b = i48 + 1;
                if (((short) ((bArr7[i48] & 255) | ((b4 & 255) << 8))) != 1) {
                    throw new IllegalArgumentException("Unsupported media rate.");
                }
                dk2Var6.g(2);
            }
            pairCreate = Pair.create(jArr, jArr2);
            qg2Var = null;
        }
        return dg2Var.f4104b == null ? qg2Var : new qg2(iL3, i45, ((Long) pair2.first).longValue(), j5, jE, dg2Var.f4104b, dg2Var.f4106d, dg2Var.f4103a, dg2Var.f4105c, (long[]) pairCreate.first, (long[]) pairCreate.second);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    public static Pair<String, byte[]> b(dk2 dk2Var, int i) {
        String str;
        dk2Var.f(i + 12);
        dk2Var.g(1);
        d(dk2Var);
        dk2Var.g(2);
        int i2 = dk2Var.i();
        if ((i2 & 128) != 0) {
            dk2Var.g(2);
        }
        if ((i2 & 64) != 0) {
            dk2Var.g(dk2Var.j());
        }
        if ((i2 & 32) != 0) {
            dk2Var.g(2);
        }
        dk2Var.g(1);
        d(dk2Var);
        int i3 = dk2Var.i();
        String str2 = null;
        if (i3 == 32) {
            str2 = "video/mp4v-es";
        } else if (i3 == 33) {
            str2 = "video/avc";
        } else if (i3 == 35) {
            str2 = "video/hevc";
        } else {
            if (i3 != 64) {
                if (i3 == 107) {
                    str = "audio/mpeg";
                } else if (i3 == 165) {
                    str2 = "audio/ac3";
                } else if (i3 != 166) {
                    switch (i3) {
                        case 102:
                        case 103:
                        case 104:
                            str2 = "audio/mp4a-latm";
                            break;
                        default:
                            switch (i3) {
                                case 169:
                                case 172:
                                    str = "audio/vnd.dts";
                                    break;
                                case 170:
                                case 171:
                                    str = "audio/vnd.dts.hd";
                                    break;
                            }
                            break;
                    }
                } else {
                    str2 = "audio/eac3";
                }
                return Pair.create(str, null);
            }
            str2 = "audio/mp4a-latm";
        }
        dk2Var.g(12);
        dk2Var.g(1);
        int iD = d(dk2Var);
        byte[] bArr = new byte[iD];
        System.arraycopy(dk2Var.f4128a, dk2Var.f4129b, bArr, 0, iD);
        dk2Var.f4129b += iD;
        return Pair.create(str2, bArr);
    }

    public static int c(dk2 dk2Var, int i, int i2, dg2 dg2Var, int i3) {
        int i4 = dk2Var.f4129b;
        while (true) {
            if (i4 - i >= i2) {
                return 0;
            }
            dk2Var.f(i4);
            int iL = dk2Var.l();
            wh1.y0(iL > 0, "childAtomSize should be positive");
            if (dk2Var.l() == bg2.W) {
                int i5 = i4 + 8;
                Pair pairCreate = null;
                boolean z = false;
                Integer numValueOf = null;
                rg2 rg2Var = null;
                while (i5 - i4 < iL) {
                    dk2Var.f(i5);
                    int iL2 = dk2Var.l();
                    int iL3 = dk2Var.l();
                    if (iL3 == bg2.c0) {
                        numValueOf = Integer.valueOf(dk2Var.l());
                    } else if (iL3 == bg2.X) {
                        dk2Var.g(4);
                        z = dk2Var.l() == g;
                    } else if (iL3 == bg2.Y) {
                        int i6 = i5 + 8;
                        while (true) {
                            if (i6 - i5 >= iL2) {
                                rg2Var = null;
                                break;
                            }
                            dk2Var.f(i6);
                            int iL4 = dk2Var.l();
                            if (dk2Var.l() == bg2.Z) {
                                dk2Var.g(6);
                                dk2Var.i();
                                int i7 = dk2Var.i();
                                byte[] bArr = new byte[16];
                                System.arraycopy(dk2Var.f4128a, dk2Var.f4129b, bArr, 0, 16);
                                dk2Var.f4129b += 16;
                                rg2Var = new rg2(i7, bArr);
                                break;
                            }
                            i6 += iL4;
                        }
                    }
                    i5 += iL2;
                }
                if (z) {
                    wh1.y0(numValueOf != null, "frma atom is mandatory");
                    wh1.y0(rg2Var != null, "schi->tenc atom is mandatory");
                    pairCreate = Pair.create(numValueOf, rg2Var);
                }
                if (pairCreate != null) {
                    dg2Var.f4103a[i3] = (rg2) pairCreate.second;
                    return ((Integer) pairCreate.first).intValue();
                }
            }
            i4 += iL;
        }
    }

    public static int d(dk2 dk2Var) {
        int i = dk2Var.i();
        int i2 = i & 127;
        while ((i & 128) == 128) {
            i = dk2Var.i();
            i2 = (i2 << 7) | (i & 127);
        }
        return i2;
    }
}
