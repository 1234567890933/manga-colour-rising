package c.d.b.a.e.a;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class k62<E> extends i32<E> implements RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k62<Object> f5567e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public E[] f5568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5569d;

    static {
        k62<Object> k62Var = new k62<>(new Object[0], 0);
        f5567e = k62Var;
        k62Var.f5119b = false;
    }

    public k62(E[] eArr, int i) {
        this.f5568c = eArr;
        this.f5569d = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, E e2) {
        int i2;
        d();
        if (i < 0 || i > (i2 = this.f5569d)) {
            throw new IndexOutOfBoundsException(j(i));
        }
        E[] eArr = this.f5568c;
        if (i2 < eArr.length) {
            System.arraycopy(eArr, i, eArr, i + 1, i2 - i);
        } else {
            E[] eArr2 = (E[]) new Object[c.a.a.a.a.l(i2, 3, 2, 1)];
            System.arraycopy(eArr, 0, eArr2, 0, i);
            System.arraycopy(this.f5568c, i, eArr2, i + 1, this.f5569d - i);
            this.f5568c = eArr2;
        }
        this.f5568c[i] = e2;
        this.f5569d++;
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e2) {
        d();
        int i = this.f5569d;
        E[] eArr = this.f5568c;
        if (i == eArr.length) {
            this.f5568c = (E[]) Arrays.copyOf(eArr, ((i * 3) / 2) + 1);
        }
        E[] eArr2 = this.f5568c;
        int i2 = this.f5569d;
        this.f5569d = i2 + 1;
        eArr2[i2] = e2;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void g(int i) {
        if (i < 0 || i >= this.f5569d) {
            throw new IndexOutOfBoundsException(j(i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        g(i);
        return this.f5568c[i];
    }

    @Override // c.d.b.a.e.a.f52
    public final /* bridge */ /* synthetic */ f52 h(int i) {
        if (i >= this.f5569d) {
            return new k62(Arrays.copyOf(this.f5568c, i), this.f5569d);
        }
        throw new IllegalArgumentException();
    }

    public final String j(int i) {
        return c.a.a.a.a.p(35, "Index:", i, ", Size:", this.f5569d);
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.List
    public final E remove(int i) {
        d();
        g(i);
        E[] eArr = this.f5568c;
        E e2 = eArr[i];
        int i2 = this.f5569d;
        if (i < i2 - 1) {
            System.arraycopy(eArr, i + 1, eArr, i, (i2 - i) - 1);
        }
        this.f5569d--;
        ((AbstractList) this).modCount++;
        return e2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i, E e2) {
        d();
        g(i);
        E[] eArr = this.f5568c;
        E e3 = eArr[i];
        eArr[i] = e2;
        ((AbstractList) this).modCount++;
        return e3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5569d;
    }
}
