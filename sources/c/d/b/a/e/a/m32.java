package c.d.b.a.e.a;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class m32 extends i32<Boolean> implements RandomAccess, f52, i62 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m32 f5973e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean[] f5974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5975d;

    static {
        m32 m32Var = new m32(new boolean[0], 0);
        f5973e = m32Var;
        m32Var.f5119b = false;
    }

    public m32() {
        this.f5974c = new boolean[10];
        this.f5975d = 0;
    }

    public m32(boolean[] zArr, int i) {
        this.f5974c = zArr;
        this.f5975d = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d();
        if (i < 0 || i > (i2 = this.f5975d)) {
            throw new IndexOutOfBoundsException(k(i));
        }
        boolean[] zArr = this.f5974c;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[c.a.a.a.a.l(i2, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.f5974c, i, zArr2, i + 1, this.f5975d - i);
            this.f5974c = zArr2;
        }
        this.f5974c[i] = zBooleanValue;
        this.f5975d++;
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        d();
        Charset charset = h52.f4926a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof m32)) {
            return super.addAll(collection);
        }
        m32 m32Var = (m32) collection;
        int i = m32Var.f5975d;
        if (i == 0) {
            return false;
        }
        int i2 = this.f5975d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.f5974c;
        if (i3 > zArr.length) {
            this.f5974c = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(m32Var.f5974c, 0, this.f5974c, this.f5975d, m32Var.f5975d);
        this.f5975d = i3;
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
        if (!(obj instanceof m32)) {
            return super.equals(obj);
        }
        m32 m32Var = (m32) obj;
        if (this.f5975d != m32Var.f5975d) {
            return false;
        }
        boolean[] zArr = m32Var.f5974c;
        for (int i = 0; i < this.f5975d; i++) {
            if (this.f5974c[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final void g(boolean z) {
        d();
        int i = this.f5975d;
        boolean[] zArr = this.f5974c;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[c.a.a.a.a.l(i, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.f5974c = zArr2;
        }
        boolean[] zArr3 = this.f5974c;
        int i2 = this.f5975d;
        this.f5975d = i2 + 1;
        zArr3[i2] = z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        j(i);
        return Boolean.valueOf(this.f5974c[i]);
    }

    @Override // c.d.b.a.e.a.f52
    public final /* bridge */ /* synthetic */ f52 h(int i) {
        if (i >= this.f5975d) {
            return new m32(Arrays.copyOf(this.f5974c, i), this.f5975d);
        }
        throw new IllegalArgumentException();
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i = 0; i < this.f5975d; i++) {
            iB = (iB * 31) + h52.b(this.f5974c[i]);
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = this.f5975d;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f5974c[i2] == zBooleanValue) {
                return i2;
            }
        }
        return -1;
    }

    public final void j(int i) {
        if (i < 0 || i >= this.f5975d) {
            throw new IndexOutOfBoundsException(k(i));
        }
    }

    public final String k(int i) {
        return c.a.a.a.a.p(35, "Index:", i, ", Size:", this.f5975d);
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        d();
        j(i);
        boolean[] zArr = this.f5974c;
        boolean z = zArr[i];
        int i2 = this.f5975d;
        if (i < i2 - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
        }
        this.f5975d--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f5974c;
        System.arraycopy(zArr, i2, zArr, i, this.f5975d - i2);
        this.f5975d -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d();
        j(i);
        boolean[] zArr = this.f5974c;
        boolean z = zArr[i];
        zArr[i] = zBooleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5975d;
    }
}
