package c.d.b.a.e.d;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class x4 extends o3<Integer> implements z4, n6, RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x4 f9232e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f9233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9234d;

    static {
        x4 x4Var = new x4(new int[0], 0);
        f9232e = x4Var;
        x4Var.f9088b = false;
    }

    public x4() {
        this.f9233c = new int[10];
        this.f9234d = 0;
    }

    public x4(int[] iArr, int i) {
        this.f9233c = iArr;
        this.f9234d = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        d();
        if (i < 0 || i > (i2 = this.f9234d)) {
            throw new IndexOutOfBoundsException(o(i));
        }
        int[] iArr = this.f9233c;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[c.a.a.a.a.l(i2, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.f9233c, i, iArr2, i + 1, this.f9234d - i);
            this.f9233c = iArr2;
        }
        this.f9233c[i] = iIntValue;
        this.f9234d++;
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        k(((Integer) obj).intValue());
        return true;
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        d();
        Charset charset = w4.f9221a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof x4)) {
            return super.addAll(collection);
        }
        x4 x4Var = (x4) collection;
        int i = x4Var.f9234d;
        if (i == 0) {
            return false;
        }
        int i2 = this.f9234d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.f9233c;
        if (i3 > iArr.length) {
            this.f9233c = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(x4Var.f9233c, 0, this.f9233c, this.f9234d, x4Var.f9234d);
        this.f9234d = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x4)) {
            return super.equals(obj);
        }
        x4 x4Var = (x4) obj;
        if (this.f9234d != x4Var.f9234d) {
            return false;
        }
        int[] iArr = x4Var.f9233c;
        for (int i = 0; i < this.f9234d; i++) {
            if (this.f9233c[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // c.d.b.a.e.d.b5
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final z4 b(int i) {
        if (i >= this.f9234d) {
            return new x4(Arrays.copyOf(this.f9233c, i), this.f9234d);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m(i);
        return Integer.valueOf(this.f9233c[i]);
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f9234d; i2++) {
            i = (i * 31) + this.f9233c[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.f9234d;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f9233c[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    public final int j(int i) {
        m(i);
        return this.f9233c[i];
    }

    public final void k(int i) {
        d();
        int i2 = this.f9234d;
        int[] iArr = this.f9233c;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[c.a.a.a.a.l(i2, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f9233c = iArr2;
        }
        int[] iArr3 = this.f9233c;
        int i3 = this.f9234d;
        this.f9234d = i3 + 1;
        iArr3[i3] = i;
    }

    public final void m(int i) {
        if (i < 0 || i >= this.f9234d) {
            throw new IndexOutOfBoundsException(o(i));
        }
    }

    public final String o(int i) {
        return c.a.a.a.a.p(35, "Index:", i, ", Size:", this.f9234d);
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        d();
        m(i);
        int[] iArr = this.f9233c;
        int i2 = iArr[i];
        int i3 = this.f9234d;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.f9234d--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f9233c;
        System.arraycopy(iArr, i2, iArr, i, this.f9234d - i2);
        this.f9234d -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        d();
        m(i);
        int[] iArr = this.f9233c;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9234d;
    }
}
