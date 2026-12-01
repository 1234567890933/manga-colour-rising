package c.d.b.a.e.d;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class s5 extends o3<Long> implements c5, n6, RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s5 f9168e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f9169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9170d;

    static {
        s5 s5Var = new s5(new long[0], 0);
        f9168e = s5Var;
        s5Var.f9088b = false;
    }

    public s5() {
        this.f9169c = new long[10];
        this.f9170d = 0;
    }

    public s5(long[] jArr, int i) {
        this.f9169c = jArr;
        this.f9170d = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        d();
        if (i < 0 || i > (i2 = this.f9170d)) {
            throw new IndexOutOfBoundsException(o(i));
        }
        long[] jArr = this.f9169c;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[c.a.a.a.a.l(i2, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.f9169c, i, jArr2, i + 1, this.f9170d - i);
            this.f9169c = jArr2;
        }
        this.f9169c[i] = jLongValue;
        this.f9170d++;
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        g(((Long) obj).longValue());
        return true;
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        d();
        Charset charset = w4.f9221a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof s5)) {
            return super.addAll(collection);
        }
        s5 s5Var = (s5) collection;
        int i = s5Var.f9170d;
        if (i == 0) {
            return false;
        }
        int i2 = this.f9170d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.f9169c;
        if (i3 > jArr.length) {
            this.f9169c = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(s5Var.f9169c, 0, this.f9169c, this.f9170d, s5Var.f9170d);
        this.f9170d = i3;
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
        if (!(obj instanceof s5)) {
            return super.equals(obj);
        }
        s5 s5Var = (s5) obj;
        if (this.f9170d != s5Var.f9170d) {
            return false;
        }
        long[] jArr = s5Var.f9169c;
        for (int i = 0; i < this.f9170d; i++) {
            if (this.f9169c[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final void g(long j) {
        d();
        int i = this.f9170d;
        long[] jArr = this.f9169c;
        if (i == jArr.length) {
            long[] jArr2 = new long[c.a.a.a.a.l(i, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.f9169c = jArr2;
        }
        long[] jArr3 = this.f9169c;
        int i2 = this.f9170d;
        this.f9170d = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m(i);
        return Long.valueOf(this.f9169c[i]);
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.f9170d; i++) {
            iA = (iA * 31) + w4.a(this.f9169c[i]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i = this.f9170d;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f9169c[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    public final long j(int i) {
        m(i);
        return this.f9169c[i];
    }

    @Override // c.d.b.a.e.d.b5
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final c5 b(int i) {
        if (i >= this.f9170d) {
            return new s5(Arrays.copyOf(this.f9169c, i), this.f9170d);
        }
        throw new IllegalArgumentException();
    }

    public final void m(int i) {
        if (i < 0 || i >= this.f9170d) {
            throw new IndexOutOfBoundsException(o(i));
        }
    }

    public final String o(int i) {
        return c.a.a.a.a.p(35, "Index:", i, ", Size:", this.f9170d);
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        d();
        m(i);
        long[] jArr = this.f9169c;
        long j = jArr[i];
        int i2 = this.f9170d;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.f9170d--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f9169c;
        System.arraycopy(jArr, i2, jArr, i, this.f9170d - i2);
        this.f9170d -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        d();
        m(i);
        long[] jArr = this.f9169c;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9170d;
    }
}
