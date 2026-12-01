package c.d.b.a.e.a;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public abstract class oq1<E> extends hq1<E> implements Set<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f6533d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NullableDecl
    public transient kq1<E> f6534c;

    @SafeVarargs
    public static <E> oq1<E> r(E e2, E e3, E e4, E e5, E e6, E e7, E... eArr) {
        int length = eArr.length;
        int i = length + 6;
        Object[] objArr = new Object[i];
        objArr[0] = e2;
        objArr[1] = e3;
        objArr[2] = e4;
        objArr[3] = e5;
        objArr[4] = e6;
        objArr[5] = e7;
        System.arraycopy(eArr, 0, objArr, 6, length);
        return v(i, objArr);
    }

    public static int s(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            wh1.Z(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    public static <E> oq1<E> v(int i, Object... objArr) {
        if (i == 0) {
            return zq1.j;
        }
        if (i == 1) {
            return new ar1(objArr[0]);
        }
        int iS = s(i);
        Object[] objArr2 = new Object[iS];
        int i2 = iS - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj = objArr[i5];
            wh1.r0(obj, i5);
            int iHashCode = obj.hashCode();
            int iB = wh1.b(iHashCode);
            while (true) {
                int i6 = iB & i2;
                Object obj2 = objArr2[i6];
                if (obj2 == null) {
                    objArr[i4] = obj;
                    objArr2[i6] = obj;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj2.equals(obj)) {
                    break;
                }
                iB++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            return new ar1(objArr[0], i3);
        }
        if (s(i4) < iS / 2) {
            return v(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new zq1(objArr, i3, objArr2, i2, i4);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof oq1) && t() && ((oq1) obj).t() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size() && containsAll(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return wh1.k(this);
    }

    @Override // c.d.b.a.e.a.hq1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // c.d.b.a.e.a.hq1
    public kq1<E> m() {
        kq1<E> kq1Var = this.f6534c;
        if (kq1Var != null) {
            return kq1Var;
        }
        kq1<E> kq1VarU = u();
        this.f6534c = kq1VarU;
        return kq1VarU;
    }

    public boolean t() {
        return false;
    }

    public kq1<E> u() {
        Object[] array = toArray();
        fq1<Object> fq1Var = kq1.f5701c;
        return kq1.t(array, array.length);
    }
}
