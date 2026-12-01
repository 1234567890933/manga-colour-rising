package c.d.b.a.e.d;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class r3 extends o3<Boolean> implements b5<Boolean>, n6, RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean[] f9138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9139d;

    static {
        new r3(new boolean[0], 0).f9088b = false;
    }

    public r3() {
        this.f9138c = new boolean[10];
        this.f9139d = 0;
    }

    public r3(boolean[] zArr, int i) {
        this.f9138c = zArr;
        this.f9139d = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d();
        if (i < 0 || i > (i2 = this.f9139d)) {
            throw new IndexOutOfBoundsException(k(i));
        }
        boolean[] zArr = this.f9138c;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[c.a.a.a.a.l(i2, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.f9138c, i, zArr2, i + 1, this.f9139d - i);
            this.f9138c = zArr2;
        }
        this.f9138c[i] = zBooleanValue;
        this.f9139d++;
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        g(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        d();
        Charset charset = w4.f9221a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof r3)) {
            return super.addAll(collection);
        }
        r3 r3Var = (r3) collection;
        int i = r3Var.f9139d;
        if (i == 0) {
            return false;
        }
        int i2 = this.f9139d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.f9138c;
        if (i3 > zArr.length) {
            this.f9138c = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(r3Var.f9138c, 0, this.f9138c, this.f9139d, r3Var.f9139d);
        this.f9139d = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // c.d.b.a.e.d.b5
    public final /* synthetic */ b5<Boolean> b(int i) {
        if (i >= this.f9139d) {
            return new r3(Arrays.copyOf(this.f9138c, i), this.f9139d);
        }
        throw new IllegalArgumentException();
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
        if (!(obj instanceof r3)) {
            return super.equals(obj);
        }
        r3 r3Var = (r3) obj;
        if (this.f9139d != r3Var.f9139d) {
            return false;
        }
        boolean[] zArr = r3Var.f9138c;
        for (int i = 0; i < this.f9139d; i++) {
            if (this.f9138c[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final void g(boolean z) {
        d();
        int i = this.f9139d;
        boolean[] zArr = this.f9138c;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[c.a.a.a.a.l(i, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.f9138c = zArr2;
        }
        boolean[] zArr3 = this.f9138c;
        int i2 = this.f9139d;
        this.f9139d = i2 + 1;
        zArr3[i2] = z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        j(i);
        return Boolean.valueOf(this.f9138c[i]);
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i = 0; i < this.f9139d; i++) {
            iB = (iB * 31) + w4.b(this.f9138c[i]);
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = this.f9139d;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f9138c[i2] == zBooleanValue) {
                return i2;
            }
        }
        return -1;
    }

    public final void j(int i) {
        if (i < 0 || i >= this.f9139d) {
            throw new IndexOutOfBoundsException(k(i));
        }
    }

    public final String k(int i) {
        return c.a.a.a.a.p(35, "Index:", i, ", Size:", this.f9139d);
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        d();
        j(i);
        boolean[] zArr = this.f9138c;
        boolean z = zArr[i];
        int i2 = this.f9139d;
        if (i < i2 - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
        }
        this.f9139d--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f9138c;
        System.arraycopy(zArr, i2, zArr, i, this.f9139d - i2);
        this.f9139d -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d();
        j(i);
        boolean[] zArr = this.f9138c;
        boolean z = zArr[i];
        zArr[i] = zBooleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9139d;
    }
}
