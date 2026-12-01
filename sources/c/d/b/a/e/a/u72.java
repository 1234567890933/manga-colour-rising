package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class u72 extends r72 {
    public static int d(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            r72 r72Var = v72.f7866a;
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i2 == 1) {
            return v72.d(i, q72.r(bArr, j));
        }
        if (i2 == 2) {
            return v72.f(i, q72.r(bArr, j), q72.r(bArr, j + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        if (c.d.b.a.e.a.q72.r(r27, r4) <= (-65)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        if (c.d.b.a.e.a.q72.r(r27, r4) > (-65)) goto L31;
     */
    @Override // c.d.b.a.e.a.r72
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(int i, byte[] bArr, int i2, int i3) {
        int i4;
        long j;
        int iR;
        long j2;
        int length = bArr.length;
        if ((i2 | i3 | (length - i3)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(length), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        long j3 = i2;
        long j4 = i3;
        if (i != 0) {
            if (j3 >= j4) {
                return i;
            }
            byte b2 = (byte) i;
            if (b2 < -32) {
                if (b2 >= -62) {
                    j2 = j3 + 1;
                }
                return -1;
            }
            if (b2 < -16) {
                byte bR = (byte) (~(i >> 8));
                if (bR == 0) {
                    long j5 = j3 + 1;
                    bR = q72.r(bArr, j3);
                    if (j5 >= j4) {
                        return v72.d(b2, bR);
                    }
                    j3 = j5;
                }
                if (bR <= -65 && ((b2 != -32 || bR >= -96) && (b2 != -19 || bR < -96))) {
                    j2 = j3 + 1;
                }
                return -1;
            }
            byte bR2 = (byte) (~(i >> 8));
            if (bR2 == 0) {
                long j6 = j3 + 1;
                bR2 = q72.r(bArr, j3);
                if (j6 >= j4) {
                    return v72.d(b2, bR2);
                }
                j3 = j6;
                iR = 0;
            } else {
                iR = i >> 16;
            }
            if (iR == 0) {
                long j7 = j3 + 1;
                iR = q72.r(bArr, j3);
                if (j7 >= j4) {
                    return v72.f(b2, bR2, iR);
                }
                j3 = j7;
            }
            if (bR2 <= -65 && (((bR2 + 112) + (b2 << 28)) >> 30) == 0 && iR <= -65) {
                long j8 = j3 + 1;
                if (q72.r(bArr, j3) <= -65) {
                    j3 = j8;
                }
            }
            return -1;
            j3 = j2;
        }
        int i5 = (int) (j4 - j3);
        if (i5 >= 16) {
            long j9 = j3;
            i4 = 0;
            while (true) {
                if (i4 >= i5) {
                    i4 = i5;
                    break;
                }
                long j10 = j9 + 1;
                if (q72.r(bArr, j9) < 0) {
                    break;
                }
                i4++;
                j9 = j10;
            }
        } else {
            i4 = 0;
        }
        int i6 = i5 - i4;
        long j11 = j3 + ((long) i4);
        while (true) {
            byte b3 = 0;
            while (i6 > 0) {
                long j12 = j11 + 1;
                byte bR3 = q72.r(bArr, j11);
                if (bR3 < 0) {
                    b3 = bR3;
                    j11 = j12;
                    break;
                }
                i6--;
                b3 = bR3;
                j11 = j12;
            }
            if (i6 == 0) {
                return 0;
            }
            int i7 = i6 - 1;
            if (b3 < -32) {
                if (i7 == 0) {
                    return b3;
                }
                i6 = i7 - 1;
                if (b3 >= -62) {
                    j = j11 + 1;
                    if (q72.r(bArr, j11) > -65) {
                    }
                    j11 = j;
                }
                return -1;
            }
            if (b3 >= -16) {
                if (i7 < 3) {
                    return d(bArr, b3, j11, i7);
                }
                i6 = i7 - 3;
                long j13 = j11 + 1;
                byte bR4 = q72.r(bArr, j11);
                if (bR4 <= -65 && (((bR4 + 112) + (b3 << 28)) >> 30) == 0) {
                    long j14 = j13 + 1;
                    if (q72.r(bArr, j13) <= -65) {
                        j11 = j14 + 1;
                        if (q72.r(bArr, j14) > -65) {
                        }
                    }
                }
                return -1;
            }
            if (i7 < 2) {
                return d(bArr, b3, j11, i7);
            }
            i6 = i7 - 2;
            long j15 = j11 + 1;
            byte bR5 = q72.r(bArr, j11);
            if (bR5 <= -65 && ((b3 != -32 || bR5 >= -96) && (b3 != -19 || bR5 < -96))) {
                j = j15 + 1;
                if (q72.r(bArr, j15) > -65) {
                }
                j11 = j;
            }
            return -1;
        }
    }

    @Override // c.d.b.a.e.a.r72
    public final String b(byte[] bArr, int i, int i2) throws j52 {
        int length = bArr.length;
        if ((i | i2 | ((length - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte bR = q72.r(bArr, i);
            if (!wh1.b0(bR)) {
                break;
            }
            i++;
            cArr[i4] = (char) bR;
            i4++;
        }
        while (i < i3) {
            int i5 = i + 1;
            byte bR2 = q72.r(bArr, i);
            if (wh1.b0(bR2)) {
                int i6 = i4 + 1;
                cArr[i4] = (char) bR2;
                i = i5;
                while (true) {
                    i4 = i6;
                    if (i >= i3) {
                        break;
                    }
                    byte bR3 = q72.r(bArr, i);
                    if (!wh1.b0(bR3)) {
                        break;
                    }
                    i++;
                    i6 = i4 + 1;
                    cArr[i4] = (char) bR3;
                }
            } else {
                if (!(bR2 < -32)) {
                    if (bR2 < -16) {
                        if (i5 >= i3 - 1) {
                            throw j52.g();
                        }
                        int i7 = i5 + 1;
                        wh1.o1(bR2, q72.r(bArr, i5), q72.r(bArr, i7), cArr, i4);
                        i = i7 + 1;
                        i4++;
                    } else {
                        if (i5 >= i3 - 2) {
                            throw j52.g();
                        }
                        int i8 = i5 + 1;
                        int i9 = i8 + 1;
                        wh1.v1(bR2, q72.r(bArr, i5), q72.r(bArr, i8), q72.r(bArr, i9), cArr, i4);
                        i4 += 2;
                        i = i9 + 1;
                    }
                } else {
                    if (i5 >= i3) {
                        throw j52.g();
                    }
                    wh1.Q0(bR2, q72.r(bArr, i5), cArr, i4);
                    i = i5 + 1;
                    i4++;
                }
            }
        }
        return new String(cArr, 0, i4);
    }

    @Override // c.d.b.a.e.a.r72
    public final int c(CharSequence charSequence, byte[] bArr, int i, int i2) {
        char c2;
        long j;
        long j2;
        long j3;
        char c3;
        int i3;
        char cCharAt;
        long j4 = i;
        long j5 = ((long) i2) + j4;
        int length = charSequence.length();
        if (length > i2 || bArr.length - i2 < i) {
            char cCharAt2 = charSequence.charAt(length - 1);
            StringBuilder sb = new StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(cCharAt2);
            sb.append(" at index ");
            sb.append(i + i2);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i4 = 0;
        while (true) {
            c2 = 128;
            j = 1;
            if (i4 >= length || (cCharAt = charSequence.charAt(i4)) >= 128) {
                break;
            }
            q72.s(bArr, j4, (byte) cCharAt);
            i4++;
            j4 = 1 + j4;
        }
        if (i4 == length) {
            return (int) j4;
        }
        while (i4 < length) {
            char cCharAt3 = charSequence.charAt(i4);
            if (cCharAt3 < c2 && j4 < j5) {
                long j6 = j4 + j;
                q72.s(bArr, j4, (byte) cCharAt3);
                j3 = j;
                j2 = j6;
                c3 = c2;
            } else if (cCharAt3 < 2048 && j4 <= (-2) + j5) {
                long j7 = j4 + j;
                q72.s(bArr, j4, (byte) ((cCharAt3 >>> 6) | 960));
                long j8 = j7 + j;
                q72.s(bArr, j7, (byte) ((cCharAt3 & '?') | 128));
                long j9 = j;
                c3 = 128;
                j2 = j8;
                j3 = j9;
            } else {
                if ((cCharAt3 >= 55296 && cCharAt3 <= 57343) || j4 > (-3) + j5) {
                    if (j4 > (-4) + j5) {
                        if (cCharAt3 >= 55296 && cCharAt3 <= 57343 && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i3)))) {
                            throw new t72(i4, length);
                        }
                        StringBuilder sb2 = new StringBuilder(46);
                        sb2.append("Failed writing ");
                        sb2.append(cCharAt3);
                        sb2.append(" at index ");
                        sb2.append(j4);
                        throw new ArrayIndexOutOfBoundsException(sb2.toString());
                    }
                    int i5 = i4 + 1;
                    if (i5 != length) {
                        char cCharAt4 = charSequence.charAt(i5);
                        if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                            int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                            long j10 = j4 + 1;
                            q72.s(bArr, j4, (byte) ((codePoint >>> 18) | 240));
                            long j11 = j10 + 1;
                            c3 = 128;
                            q72.s(bArr, j10, (byte) (((codePoint >>> 12) & 63) | 128));
                            long j12 = j11 + 1;
                            q72.s(bArr, j11, (byte) (((codePoint >>> 6) & 63) | 128));
                            j3 = 1;
                            j2 = j12 + 1;
                            q72.s(bArr, j12, (byte) ((codePoint & 63) | 128));
                            i4 = i5;
                        } else {
                            i4 = i5;
                        }
                    }
                    throw new t72(i4 - 1, length);
                }
                long j13 = j4 + j;
                q72.s(bArr, j4, (byte) ((cCharAt3 >>> '\f') | 480));
                long j14 = j13 + j;
                q72.s(bArr, j13, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                q72.s(bArr, j14, (byte) ((cCharAt3 & '?') | 128));
                j2 = j14 + 1;
                j3 = 1;
                c3 = 128;
            }
            i4++;
            c2 = c3;
            long j15 = j3;
            j4 = j2;
            j = j15;
        }
        return (int) j4;
    }
}
