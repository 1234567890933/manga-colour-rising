package c.d.b.a.e.d;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class o6<E> extends o3<E> implements RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o6<Object> f9095e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public E[] f9096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9097d;

    static {
        o6<Object> o6Var = new o6<>(new Object[0], 0);
        f9095e = o6Var;
        o6Var.f9088b = false;
    }

    public o6(E[] eArr, int i) {
        this.f9096c = eArr;
        this.f9097d = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, E e2) {
        int i2;
        d();
        if (i < 0 || i > (i2 = this.f9097d)) {
            throw new IndexOutOfBoundsException(j(i));
        }
        E[] eArr = this.f9096c;
        if (i2 < eArr.length) {
            System.arraycopy(eArr, i, eArr, i + 1, i2 - i);
        } else {
            E[] eArr2 = (E[]) new Object[c.a.a.a.a.l(i2, 3, 2, 1)];
            System.arraycopy(eArr, 0, eArr2, 0, i);
            System.arraycopy(this.f9096c, i, eArr2, i + 1, this.f9097d - i);
            this.f9096c = eArr2;
        }
        this.f9096c[i] = e2;
        this.f9097d++;
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e2) {
        d();
        int i = this.f9097d;
        E[] eArr = this.f9096c;
        if (i == eArr.length) {
            this.f9096c = (E[]) Arrays.copyOf(eArr, ((i * 3) / 2) + 1);
        }
        E[] eArr2 = this.f9096c;
        int i2 = this.f9097d;
        this.f9097d = i2 + 1;
        eArr2[i2] = e2;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // c.d.b.a.e.d.b5
    public final /* synthetic */ b5 b(int i) {
        if (i >= this.f9097d) {
            return new o6(Arrays.copyOf(this.f9096c, i), this.f9097d);
        }
        throw new IllegalArgumentException();
    }

    public final void g(int i) {
        if (i < 0 || i >= this.f9097d) {
            throw new IndexOutOfBoundsException(j(i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        g(i);
        return this.f9096c[i];
    }

    public final String j(int i) {
        return c.a.a.a.a.p(35, "Index:", i, ", Size:", this.f9097d);
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.List
    public final E remove(int i) {
        d();
        g(i);
        E[] eArr = this.f9096c;
        E e2 = eArr[i];
        int i2 = this.f9097d;
        if (i < i2 - 1) {
            System.arraycopy(eArr, i + 1, eArr, i, (i2 - i) - 1);
        }
        this.f9097d--;
        ((AbstractList) this).modCount++;
        return e2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i, E e2) {
        d();
        g(i);
        E[] eArr = this.f9096c;
        E e3 = eArr[i];
        eArr[i] = e2;
        ((AbstractList) this).modCount++;
        return e3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9097d;
    }
}
