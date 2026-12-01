package c.d.b.a.e.a;

import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class yq1<K, V> extends mq1<K, V> {
    public static final mq1<Object, Object> h = new yq1(null, new Object[0], 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object f8615e;
    public final transient Object[] f;
    public final transient int g;

    public yq1(Object obj, Object[] objArr, int i) {
        this.f8615e = obj;
        this.f = objArr;
        this.g = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int[]] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    public static <K, V> yq1<K, V> d(int i, Object[] objArr) {
        byte[] bArr;
        int i2;
        int i3;
        int i4;
        if (i == 0) {
            return (yq1) h;
        }
        ?? r0 = 0;
        int i5 = 0;
        if (i == 1) {
            wh1.S(objArr[0], objArr[1]);
            return new yq1<>(null, objArr, 1);
        }
        wh1.k1(i, objArr.length >> 1, "index");
        int iS = oq1.s(i);
        if (i == 1) {
            wh1.S(objArr[0], objArr[1]);
        } else {
            int i6 = iS - 1;
            if (iS <= 128) {
                bArr = new byte[iS];
                Arrays.fill(bArr, (byte) -1);
                while (i5 < i) {
                    int i7 = i5 + i5;
                    Object obj = objArr[i7];
                    Object obj2 = objArr[i7 ^ 1];
                    wh1.S(obj, obj2);
                    int iB = wh1.b(obj.hashCode());
                    while (true) {
                        i4 = iB & i6;
                        int i8 = bArr[i4] & 255;
                        if (i8 == 255) {
                            break;
                        }
                        if (objArr[i8].equals(obj)) {
                            throw e(obj, obj2, objArr, i8);
                        }
                        iB = i4 + 1;
                    }
                    bArr[i4] = (byte) i7;
                    i5++;
                }
            } else if (iS <= 32768) {
                bArr = new short[iS];
                Arrays.fill(bArr, (short) -1);
                while (i5 < i) {
                    int i9 = i5 + i5;
                    Object obj3 = objArr[i9];
                    Object obj4 = objArr[i9 ^ 1];
                    wh1.S(obj3, obj4);
                    int iB2 = wh1.b(obj3.hashCode());
                    while (true) {
                        i3 = iB2 & i6;
                        char c2 = (char) bArr[i3];
                        if (c2 == 65535) {
                            break;
                        }
                        if (objArr[c2].equals(obj3)) {
                            throw e(obj3, obj4, objArr, c2);
                        }
                        iB2 = i3 + 1;
                    }
                    bArr[i3] = (short) i9;
                    i5++;
                }
            } else {
                bArr = new int[iS];
                Arrays.fill((int[]) bArr, -1);
                while (i5 < i) {
                    int i10 = i5 + i5;
                    Object obj5 = objArr[i10];
                    Object obj6 = objArr[i10 ^ 1];
                    wh1.S(obj5, obj6);
                    int iB3 = wh1.b(obj5.hashCode());
                    while (true) {
                        i2 = iB3 & i6;
                        ?? r8 = bArr[i2];
                        if (r8 == -1) {
                            break;
                        }
                        if (objArr[r8].equals(obj5)) {
                            throw e(obj5, obj6, objArr, r8);
                        }
                        iB3 = i2 + 1;
                    }
                    bArr[i2] = i10;
                    i5++;
                }
            }
            r0 = bArr;
        }
        return new yq1<>(r0, objArr, i);
    }

    public static IllegalArgumentException e(Object obj, Object obj2, Object[] objArr, int i) {
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        String strValueOf3 = String.valueOf(objArr[i]);
        String strValueOf4 = String.valueOf(objArr[i ^ 1]);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        StringBuilder sb = new StringBuilder(length + 39 + length2 + strValueOf3.length() + strValueOf4.length());
        c.a.a.a.a.k(sb, "Multiple entries with same key: ", strValueOf, "=", strValueOf2);
        return new IllegalArgumentException(c.a.a.a.a.h(sb, " and ", strValueOf3, "=", strValueOf4));
    }

    @Override // c.d.b.a.e.a.mq1, java.util.Map
    @NullableDecl
    public final V get(@NullableDecl Object obj) {
        Object obj2 = this.f8615e;
        Object[] objArr = this.f;
        int i = this.g;
        if (obj == null) {
            return null;
        }
        if (i == 1) {
            if (objArr[0].equals(obj)) {
                return (V) objArr[1];
            }
            return null;
        }
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof byte[]) {
            byte[] bArr = (byte[]) obj2;
            int length = bArr.length - 1;
            int iB = wh1.b(obj.hashCode());
            while (true) {
                int i2 = iB & length;
                int i3 = bArr[i2] & 255;
                if (i3 == 255) {
                    return null;
                }
                if (objArr[i3].equals(obj)) {
                    return (V) objArr[i3 ^ 1];
                }
                iB = i2 + 1;
            }
        } else if (obj2 instanceof short[]) {
            short[] sArr = (short[]) obj2;
            int length2 = sArr.length - 1;
            int iB2 = wh1.b(obj.hashCode());
            while (true) {
                int i4 = iB2 & length2;
                char c2 = (char) sArr[i4];
                if (c2 == 65535) {
                    return null;
                }
                if (objArr[c2].equals(obj)) {
                    return (V) objArr[c2 ^ 1];
                }
                iB2 = i4 + 1;
            }
        } else {
            int[] iArr = (int[]) obj2;
            int length3 = iArr.length - 1;
            int iB3 = wh1.b(obj.hashCode());
            while (true) {
                int i5 = iB3 & length3;
                int i6 = iArr[i5];
                if (i6 == -1) {
                    return null;
                }
                if (objArr[i6].equals(obj)) {
                    return (V) objArr[i6 ^ 1];
                }
                iB3 = i5 + 1;
            }
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.g;
    }
}
