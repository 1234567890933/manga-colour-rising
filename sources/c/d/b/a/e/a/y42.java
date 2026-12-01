package c.d.b.a.e.a;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class y42 extends i32<Integer> implements RandomAccess, b52, i62 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y42 f8499e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f8500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8501d;

    static {
        y42 y42Var = new y42(new int[0], 0);
        f8499e = y42Var;
        y42Var.f5119b = false;
    }

    public y42() {
        this.f8500c = new int[10];
        this.f8501d = 0;
    }

    public y42(int[] iArr, int i) {
        this.f8500c = iArr;
        this.f8501d = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        d();
        if (i < 0 || i > (i2 = this.f8501d)) {
            throw new IndexOutOfBoundsException(o(i));
        }
        int[] iArr = this.f8500c;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[c.a.a.a.a.l(i2, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.f8500c, i, iArr2, i + 1, this.f8501d - i);
            this.f8500c = iArr2;
        }
        this.f8500c[i] = iIntValue;
        this.f8501d++;
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        k(((Integer) obj).intValue());
        return true;
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        d();
        Charset charset = h52.f4926a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof y42)) {
            return super.addAll(collection);
        }
        y42 y42Var = (y42) collection;
        int i = y42Var.f8501d;
        if (i == 0) {
            return false;
        }
        int i2 = this.f8501d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.f8500c;
        if (i3 > iArr.length) {
            this.f8500c = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(y42Var.f8500c, 0, this.f8500c, this.f8501d, y42Var.f8501d);
        this.f8501d = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y42)) {
            return super.equals(obj);
        }
        y42 y42Var = (y42) obj;
        if (this.f8501d != y42Var.f8501d) {
            return false;
        }
        int[] iArr = y42Var.f8500c;
        for (int i = 0; i < this.f8501d; i++) {
            if (this.f8500c[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // c.d.b.a.e.a.f52
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final b52 h(int i) {
        if (i >= this.f8501d) {
            return new y42(Arrays.copyOf(this.f8500c, i), this.f8501d);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        m(i);
        return Integer.valueOf(this.f8500c[i]);
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f8501d; i2++) {
            i = (i * 31) + this.f8500c[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.f8501d;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f8500c[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    public final int j(int i) {
        m(i);
        return this.f8500c[i];
    }

    public final void k(int i) {
        d();
        int i2 = this.f8501d;
        int[] iArr = this.f8500c;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[c.a.a.a.a.l(i2, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f8500c = iArr2;
        }
        int[] iArr3 = this.f8500c;
        int i3 = this.f8501d;
        this.f8501d = i3 + 1;
        iArr3[i3] = i;
    }

    public final void m(int i) {
        if (i < 0 || i >= this.f8501d) {
            throw new IndexOutOfBoundsException(o(i));
        }
    }

    public final String o(int i) {
        return c.a.a.a.a.p(35, "Index:", i, ", Size:", this.f8501d);
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        d();
        m(i);
        int[] iArr = this.f8500c;
        int i2 = iArr[i];
        int i3 = this.f8501d;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.f8501d--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f8500c;
        System.arraycopy(iArr, i2, iArr, i, this.f8501d - i2);
        this.f8501d -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        d();
        m(i);
        int[] iArr = this.f8500c;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8501d;
    }
}
