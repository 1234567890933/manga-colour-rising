package c.d.b.a.e.a;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class r52 extends i32<Long> implements RandomAccess, e52, i62 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r52 f7016e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f7017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7018d;

    static {
        r52 r52Var = new r52(new long[0], 0);
        f7016e = r52Var;
        r52Var.f5119b = false;
    }

    public r52() {
        this.f7017c = new long[10];
        this.f7018d = 0;
    }

    public r52(long[] jArr, int i) {
        this.f7017c = jArr;
        this.f7018d = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        d();
        if (i < 0 || i > (i2 = this.f7018d)) {
            throw new IndexOutOfBoundsException(o(i));
        }
        long[] jArr = this.f7017c;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[c.a.a.a.a.l(i2, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.f7017c, i, jArr2, i + 1, this.f7018d - i);
            this.f7017c = jArr2;
        }
        this.f7017c[i] = jLongValue;
        this.f7018d++;
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        k(((Long) obj).longValue());
        return true;
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        d();
        Charset charset = h52.f4926a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof r52)) {
            return super.addAll(collection);
        }
        r52 r52Var = (r52) collection;
        int i = r52Var.f7018d;
        if (i == 0) {
            return false;
        }
        int i2 = this.f7018d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.f7017c;
        if (i3 > jArr.length) {
            this.f7017c = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(r52Var.f7017c, 0, this.f7017c, this.f7018d, r52Var.f7018d);
        this.f7018d = i3;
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
        if (!(obj instanceof r52)) {
            return super.equals(obj);
        }
        r52 r52Var = (r52) obj;
        if (this.f7018d != r52Var.f7018d) {
            return false;
        }
        long[] jArr = r52Var.f7017c;
        for (int i = 0; i < this.f7018d; i++) {
            if (this.f7017c[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // c.d.b.a.e.a.f52
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final e52 h(int i) {
        if (i >= this.f7018d) {
            return new r52(Arrays.copyOf(this.f7017c, i), this.f7018d);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        m(i);
        return Long.valueOf(this.f7017c[i]);
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.f7018d; i++) {
            iA = (iA * 31) + h52.a(this.f7017c[i]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i = this.f7018d;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f7017c[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    public final long j(int i) {
        m(i);
        return this.f7017c[i];
    }

    public final void k(long j) {
        d();
        int i = this.f7018d;
        long[] jArr = this.f7017c;
        if (i == jArr.length) {
            long[] jArr2 = new long[c.a.a.a.a.l(i, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.f7017c = jArr2;
        }
        long[] jArr3 = this.f7017c;
        int i2 = this.f7018d;
        this.f7018d = i2 + 1;
        jArr3[i2] = j;
    }

    public final void m(int i) {
        if (i < 0 || i >= this.f7018d) {
            throw new IndexOutOfBoundsException(o(i));
        }
    }

    public final String o(int i) {
        return c.a.a.a.a.p(35, "Index:", i, ", Size:", this.f7018d);
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        d();
        m(i);
        long[] jArr = this.f7017c;
        long j = jArr[i];
        int i2 = this.f7018d;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.f7018d--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f7017c;
        System.arraycopy(jArr, i2, jArr, i, this.f7018d - i2);
        this.f7018d -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        d();
        m(i);
        long[] jArr = this.f7017c;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7018d;
    }
}
