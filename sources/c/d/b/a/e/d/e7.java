package c.d.b.a.e.d;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e7 {
    public static final e7 f = new e7(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f8938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f8939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8941e;

    public e7() {
        this(0, new int[8], new Object[8], true);
    }

    public e7(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f8940d = -1;
        this.f8937a = i;
        this.f8938b = iArr;
        this.f8939c = objArr;
        this.f8941e = z;
    }

    public static void b(int i, Object obj, x7 x7Var) {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            ((g4) x7Var).f8973a.g(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 1) {
            ((g4) x7Var).f8973a.z(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 2) {
            ((g4) x7Var).f8973a.h(i2, (t3) obj);
            return;
        }
        if (i3 == 3) {
            g4 g4Var = (g4) x7Var;
            g4Var.f8973a.f(i2, 3);
            ((e7) obj).d(x7Var);
            g4Var.f8973a.f(i2, 4);
            return;
        }
        if (i3 != 5) {
            int i4 = e5.f8936b;
            throw new RuntimeException(new d5("Protocol message tag had invalid wire type."));
        }
        ((g4) x7Var).f8973a.G(i2, ((Integer) obj).intValue());
    }

    public static e7 c() {
        return new e7(0, new int[8], new Object[8], true);
    }

    public final void a(int i, Object obj) {
        if (!this.f8941e) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.f8937a;
        int[] iArr = this.f8938b;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.f8938b = Arrays.copyOf(iArr, i3);
            this.f8939c = Arrays.copyOf(this.f8939c, i3);
        }
        int[] iArr2 = this.f8938b;
        int i4 = this.f8937a;
        iArr2[i4] = i;
        this.f8939c[i4] = obj;
        this.f8937a = i4 + 1;
    }

    public final void d(x7 x7Var) {
        if (this.f8937a == 0) {
            return;
        }
        Objects.requireNonNull(x7Var);
        for (int i = 0; i < this.f8937a; i++) {
            b(this.f8938b[i], this.f8939c[i], x7Var);
        }
    }

    public final int e() {
        int iE;
        int i = this.f8940d;
        if (i != -1) {
            return i;
        }
        int iE2 = 0;
        for (int i2 = 0; i2 < this.f8937a; i2++) {
            int i3 = this.f8938b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 == 0) {
                iE = e4.E(i4, ((Long) this.f8939c[i2]).longValue());
            } else if (i5 == 1) {
                ((Long) this.f8939c[i2]).longValue();
                iE = e4.N(i4);
            } else if (i5 != 2) {
                if (i5 == 3) {
                    iE2 = ((e7) this.f8939c[i2]).e() + (e4.D(i4) << 1) + iE2;
                } else {
                    if (i5 != 5) {
                        int i6 = e5.f8936b;
                        throw new IllegalStateException(new d5("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f8939c[i2]).intValue();
                    iE = e4.S(i4);
                }
            } else {
                iE = e4.w(i4, (t3) this.f8939c[i2]);
            }
            iE2 = iE + iE2;
        }
        this.f8940d = iE2;
        return iE2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0046 A[RETURN] */
    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof e7)) {
            return false;
        }
        e7 e7Var = (e7) obj;
        int i = this.f8937a;
        if (i == e7Var.f8937a) {
            int[] iArr = this.f8938b;
            int[] iArr2 = e7Var.f8938b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    z = true;
                    break;
                }
                if (iArr[i2] != iArr2[i2]) {
                    z = false;
                    break;
                }
                i2++;
            }
            if (z) {
                Object[] objArr = this.f8939c;
                Object[] objArr2 = e7Var.f8939c;
                int i3 = this.f8937a;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (!objArr[i4].equals(objArr2[i4])) {
                        z2 = false;
                        if (!z2) {
                            return true;
                        }
                    }
                }
                z2 = true;
                if (!z2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f8937a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f8938b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.f8939c;
        int i6 = this.f8937a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
