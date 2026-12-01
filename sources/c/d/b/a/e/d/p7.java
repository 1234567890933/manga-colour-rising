package c.d.b.a.e.d;

import c.d.b.a.e.a.wh1;

/* JADX INFO: loaded from: classes.dex */
public final class p7 extends o7 {
    public static int d(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            o7 o7Var = m7.f9066a;
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                return m7.c(i, l7.a(bArr, j), l7.a(bArr, j + 1));
            }
            throw new AssertionError();
        }
        byte bA = l7.a(bArr, j);
        o7 o7Var2 = m7.f9066a;
        if (i > -12 || bA > -65) {
            return -1;
        }
        return i ^ (bA << 8);
    }

    @Override // c.d.b.a.e.d.o7
    public final int a(int i, byte[] bArr, int i2, int i3) {
        int i4;
        if ((i2 | i3 | (bArr.length - i3)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        long j = i2;
        int i5 = (int) (((long) i3) - j);
        if (i5 >= 16) {
            i4 = 0;
            long j2 = j;
            while (true) {
                if (i4 >= i5) {
                    i4 = i5;
                    break;
                }
                long j3 = j2 + 1;
                if (l7.a(bArr, j2) < 0) {
                    break;
                }
                i4++;
                j2 = j3;
            }
        } else {
            i4 = 0;
        }
        int i6 = i5 - i4;
        long j4 = j + ((long) i4);
        while (true) {
            byte b2 = 0;
            while (i6 > 0) {
                long j5 = j4 + 1;
                byte bA = l7.a(bArr, j4);
                if (bA < 0) {
                    b2 = bA;
                    j4 = j5;
                    break;
                }
                i6--;
                b2 = bA;
                j4 = j5;
            }
            if (i6 == 0) {
                return 0;
            }
            int i7 = i6 - 1;
            if (b2 < -32) {
                if (i7 == 0) {
                    return b2;
                }
                i6 = i7 - 1;
                if (b2 >= -62) {
                    long j6 = j4 + 1;
                    if (l7.a(bArr, j4) <= -65) {
                        j4 = j6;
                    }
                }
                return -1;
            }
            if (b2 >= -16) {
                if (i7 < 3) {
                    return d(bArr, b2, j4, i7);
                }
                i6 = i7 - 3;
                long j7 = j4 + 1;
                byte bA2 = l7.a(bArr, j4);
                if (bA2 <= -65 && (((bA2 + 112) + (b2 << 28)) >> 30) == 0) {
                    long j8 = j7 + 1;
                    if (l7.a(bArr, j7) <= -65) {
                        j4 = j8 + 1;
                        if (l7.a(bArr, j8) > -65) {
                        }
                    }
                }
                return -1;
            }
            if (i7 < 2) {
                return d(bArr, b2, j4, i7);
            }
            i6 = i7 - 2;
            long j9 = j4 + 1;
            byte bA3 = l7.a(bArr, j4);
            if (bA3 <= -65 && ((b2 != -32 || bA3 >= -96) && (b2 != -19 || bA3 < -96))) {
                j4 = j9 + 1;
                if (l7.a(bArr, j9) > -65) {
                }
            }
            return -1;
        }
    }

    @Override // c.d.b.a.e.d.o7
    public final int b(CharSequence charSequence, byte[] bArr, int i, int i2) {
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
            l7.g(bArr, j4, (byte) cCharAt);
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
                l7.g(bArr, j4, (byte) cCharAt3);
                j3 = j;
                j2 = j6;
                c3 = c2;
            } else if (cCharAt3 < 2048 && j4 <= j5 - 2) {
                long j7 = j4 + j;
                l7.g(bArr, j4, (byte) ((cCharAt3 >>> 6) | 960));
                long j8 = j7 + j;
                l7.g(bArr, j7, (byte) ((cCharAt3 & '?') | 128));
                long j9 = j;
                c3 = 128;
                j2 = j8;
                j3 = j9;
            } else {
                if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || j4 > j5 - 3) {
                    if (j4 > j5 - 4) {
                        if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i3)))) {
                            throw new q7(i4, length);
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
                            l7.g(bArr, j4, (byte) ((codePoint >>> 18) | 240));
                            long j11 = j10 + 1;
                            c3 = 128;
                            l7.g(bArr, j10, (byte) (((codePoint >>> 12) & 63) | 128));
                            long j12 = j11 + 1;
                            l7.g(bArr, j11, (byte) (((codePoint >>> 6) & 63) | 128));
                            j3 = 1;
                            j2 = j12 + 1;
                            l7.g(bArr, j12, (byte) ((codePoint & 63) | 128));
                            i4 = i5;
                        } else {
                            i4 = i5;
                        }
                    }
                    throw new q7(i4 - 1, length);
                }
                long j13 = j4 + j;
                l7.g(bArr, j4, (byte) ((cCharAt3 >>> '\f') | 480));
                long j14 = j13 + j;
                l7.g(bArr, j13, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                l7.g(bArr, j14, (byte) ((cCharAt3 & '?') | 128));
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

    @Override // c.d.b.a.e.d.o7
    public final String c(byte[] bArr, int i, int i2) throws e5 {
        if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte bA = l7.a(bArr, i);
            if (!wh1.k0(bA)) {
                break;
            }
            i++;
            cArr[i4] = (char) bA;
            i4++;
        }
        int i5 = i4;
        while (i < i3) {
            int i6 = i + 1;
            byte bA2 = l7.a(bArr, i);
            if (wh1.k0(bA2)) {
                int i7 = i5 + 1;
                cArr[i5] = (char) bA2;
                i = i6;
                while (true) {
                    i5 = i7;
                    if (i >= i3) {
                        break;
                    }
                    byte bA3 = l7.a(bArr, i);
                    if (!wh1.k0(bA3)) {
                        break;
                    }
                    i++;
                    i7 = i5 + 1;
                    cArr[i5] = (char) bA3;
                }
            } else {
                if (!(bA2 < -32)) {
                    if (bA2 < -16) {
                        if (i6 >= i3 - 1) {
                            throw e5.e();
                        }
                        int i8 = i6 + 1;
                        wh1.L(bA2, l7.a(bArr, i6), l7.a(bArr, i8), cArr, i5);
                        i = i8 + 1;
                        i5++;
                    } else {
                        if (i6 >= i3 - 2) {
                            throw e5.e();
                        }
                        int i9 = i6 + 1;
                        byte bA4 = l7.a(bArr, i6);
                        int i10 = i9 + 1;
                        wh1.K(bA2, bA4, l7.a(bArr, i9), l7.a(bArr, i10), cArr, i5);
                        i5 = i5 + 1 + 1;
                        i = i10 + 1;
                    }
                } else {
                    if (i6 >= i3) {
                        throw e5.e();
                    }
                    wh1.M(bA2, l7.a(bArr, i6), cArr, i5);
                    i = i6 + 1;
                    i5++;
                }
            }
        }
        return new String(cArr, 0, i5);
    }
}
