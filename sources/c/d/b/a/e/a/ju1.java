package c.d.b.a.e.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ju1 implements Comparable<ju1> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f5492b;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(ju1 ju1Var) {
        ju1 ju1Var2 = ju1Var;
        int length = this.f5492b.length;
        int length2 = ju1Var2.f5492b.length;
        if (length != length2) {
            return length - length2;
        }
        int i = 0;
        while (true) {
            byte[] bArr = this.f5492b;
            if (i >= bArr.length) {
                return 0;
            }
            byte b2 = bArr[i];
            byte b3 = ju1Var2.f5492b[i];
            if (b2 != b3) {
                return b2 - b3;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ju1) {
            return Arrays.equals(this.f5492b, ((ju1) obj).f5492b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f5492b);
    }

    public final String toString() {
        byte[] bArr = this.f5492b;
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length + length);
        for (byte b2 : bArr) {
            int i = b2 & 255;
            sb.append("0123456789abcdef".charAt(i >> 4));
            sb.append("0123456789abcdef".charAt(i & 15));
        }
        return sb.toString();
    }
}
