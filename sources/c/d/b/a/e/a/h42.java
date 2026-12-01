package c.d.b.a.e.a;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class h42 extends i32<Double> implements RandomAccess, f52, i62 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h42 f4921e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double[] f4922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4923d;

    static {
        h42 h42Var = new h42(new double[0], 0);
        f4921e = h42Var;
        h42Var.f5119b = false;
    }

    public h42() {
        this.f4922c = new double[10];
        this.f4923d = 0;
    }

    public h42(double[] dArr, int i) {
        this.f4922c = dArr;
        this.f4923d = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        int i2;
        double dDoubleValue = ((Double) obj).doubleValue();
        d();
        if (i < 0 || i > (i2 = this.f4923d)) {
            throw new IndexOutOfBoundsException(k(i));
        }
        double[] dArr = this.f4922c;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[c.a.a.a.a.l(i2, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.f4922c, i, dArr2, i + 1, this.f4923d - i);
            this.f4922c = dArr2;
        }
        this.f4922c[i] = dDoubleValue;
        this.f4923d++;
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Double) obj).doubleValue());
        return true;
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        d();
        Charset charset = h52.f4926a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof h42)) {
            return super.addAll(collection);
        }
        h42 h42Var = (h42) collection;
        int i = h42Var.f4923d;
        if (i == 0) {
            return false;
        }
        int i2 = this.f4923d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.f4922c;
        if (i3 > dArr.length) {
            this.f4922c = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(h42Var.f4922c, 0, this.f4922c, this.f4923d, h42Var.f4923d);
        this.f4923d = i3;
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
        if (!(obj instanceof h42)) {
            return super.equals(obj);
        }
        h42 h42Var = (h42) obj;
        if (this.f4923d != h42Var.f4923d) {
            return false;
        }
        double[] dArr = h42Var.f4922c;
        for (int i = 0; i < this.f4923d; i++) {
            if (Double.doubleToLongBits(this.f4922c[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    public final void g(double d2) {
        d();
        int i = this.f4923d;
        double[] dArr = this.f4922c;
        if (i == dArr.length) {
            double[] dArr2 = new double[c.a.a.a.a.l(i, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.f4922c = dArr2;
        }
        double[] dArr3 = this.f4922c;
        int i2 = this.f4923d;
        this.f4923d = i2 + 1;
        dArr3[i2] = d2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        j(i);
        return Double.valueOf(this.f4922c[i]);
    }

    @Override // c.d.b.a.e.a.f52
    public final /* bridge */ /* synthetic */ f52 h(int i) {
        if (i >= this.f4923d) {
            return new h42(Arrays.copyOf(this.f4922c, i), this.f4923d);
        }
        throw new IllegalArgumentException();
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.f4923d; i++) {
            iA = (iA * 31) + h52.a(Double.doubleToLongBits(this.f4922c[i]));
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i = this.f4923d;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f4922c[i2] == dDoubleValue) {
                return i2;
            }
        }
        return -1;
    }

    public final void j(int i) {
        if (i < 0 || i >= this.f4923d) {
            throw new IndexOutOfBoundsException(k(i));
        }
    }

    public final String k(int i) {
        return c.a.a.a.a.p(35, "Index:", i, ", Size:", this.f4923d);
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        d();
        j(i);
        double[] dArr = this.f4922c;
        double d2 = dArr[i];
        int i2 = this.f4923d;
        if (i < i2 - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.f4923d--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f4922c;
        System.arraycopy(dArr, i2, dArr, i, this.f4923d - i2);
        this.f4923d -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        d();
        j(i);
        double[] dArr = this.f4922c;
        double d2 = dArr[i];
        dArr[i] = dDoubleValue;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4923d;
    }
}
