package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class v72 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r72 f7866a;

    static {
        f7866a = (q72.g && q72.f && !j32.a()) ? new u72() : new s72();
    }

    public static boolean a(byte[] bArr, int i, int i2) {
        return f7866a.a(0, bArr, i, i2) == 0;
    }

    public static int b(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && charSequence.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (i2 < length) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt >= 2048) {
                int length2 = charSequence.length();
                while (i2 < length2) {
                    char cCharAt2 = charSequence.charAt(i2);
                    if (cCharAt2 < 2048) {
                        i += (127 - cCharAt2) >>> 31;
                    } else {
                        i += 2;
                        if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i2) < 65536) {
                                throw new t72(i2, length2);
                            }
                            i2++;
                        }
                    }
                    i2++;
                }
                i3 += i;
                break;
            }
            i3 += (127 - cCharAt) >>> 31;
            i2++;
        }
        if (i3 >= length) {
            return i3;
        }
        StringBuilder sb = new StringBuilder(54);
        sb.append("UTF-8 length does not fit in int: ");
        sb.append(((long) i3) + 4294967296L);
        throw new IllegalArgumentException(sb.toString());
    }

    public static String c(byte[] bArr, int i, int i2) {
        return f7866a.b(bArr, i, i2);
    }

    public static int d(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    public static int e(byte[] bArr, int i, int i2) {
        byte b2 = bArr[i - 1];
        int i3 = i2 - i;
        int i4 = -1;
        if (i3 == 0) {
            if (b2 > -12) {
                b2 = -1;
            }
            return b2;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                return f(b2, bArr[i], bArr[i + 1]);
            }
            throw new AssertionError();
        }
        byte b3 = bArr[i];
        if (b2 <= -12 && b3 <= -65) {
            i4 = b2 ^ (b3 << 8);
        }
        return i4;
    }

    public static int f(int i, int i2, int i3) {
        if (i > -12 || i2 > -65 || i3 > -65) {
            return -1;
        }
        return (i ^ (i2 << 8)) ^ (i3 << 16);
    }
}
