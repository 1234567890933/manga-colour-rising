package c.d.b.a.e.d;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class f4 extends o3<Double> implements b5<Double>, n6, RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double[] f8953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8954d;

    static {
        new f4(new double[0], 0).f9088b = false;
    }

    public f4() {
        this.f8953c = new double[10];
        this.f8954d = 0;
    }

    public f4(double[] dArr, int i) {
        this.f8953c = dArr;
        this.f8954d = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double dDoubleValue = ((Double) obj).doubleValue();
        d();
        if (i < 0 || i > (i2 = this.f8954d)) {
            throw new IndexOutOfBoundsException(k(i));
        }
        double[] dArr = this.f8953c;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[c.a.a.a.a.l(i2, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.f8953c, i, dArr2, i + 1, this.f8954d - i);
            this.f8953c = dArr2;
        }
        this.f8953c[i] = dDoubleValue;
        this.f8954d++;
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        g(((Double) obj).doubleValue());
        return true;
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        d();
        Charset charset = w4.f9221a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof f4)) {
            return super.addAll(collection);
        }
        f4 f4Var = (f4) collection;
        int i = f4Var.f8954d;
        if (i == 0) {
            return false;
        }
        int i2 = this.f8954d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.f8953c;
        if (i3 > dArr.length) {
            this.f8953c = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(f4Var.f8953c, 0, this.f8953c, this.f8954d, f4Var.f8954d);
        this.f8954d = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // c.d.b.a.e.d.b5
    public final /* synthetic */ b5<Double> b(int i) {
        if (i >= this.f8954d) {
            return new f4(Arrays.copyOf(this.f8953c, i), this.f8954d);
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
        if (!(obj instanceof f4)) {
            return super.equals(obj);
        }
        f4 f4Var = (f4) obj;
        if (this.f8954d != f4Var.f8954d) {
            return false;
        }
        double[] dArr = f4Var.f8953c;
        for (int i = 0; i < this.f8954d; i++) {
            if (Double.doubleToLongBits(this.f8953c[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    public final void g(double d2) {
        d();
        int i = this.f8954d;
        double[] dArr = this.f8953c;
        if (i == dArr.length) {
            double[] dArr2 = new double[c.a.a.a.a.l(i, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.f8953c = dArr2;
        }
        double[] dArr3 = this.f8953c;
        int i2 = this.f8954d;
        this.f8954d = i2 + 1;
        dArr3[i2] = d2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        j(i);
        return Double.valueOf(this.f8953c[i]);
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.f8954d; i++) {
            iA = (iA * 31) + w4.a(Double.doubleToLongBits(this.f8953c[i]));
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i = this.f8954d;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f8953c[i2] == dDoubleValue) {
                return i2;
            }
        }
        return -1;
    }

    public final void j(int i) {
        if (i < 0 || i >= this.f8954d) {
            throw new IndexOutOfBoundsException(k(i));
        }
    }

    public final String k(int i) {
        return c.a.a.a.a.p(35, "Index:", i, ", Size:", this.f8954d);
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        d();
        j(i);
        double[] dArr = this.f8953c;
        double d2 = dArr[i];
        int i2 = this.f8954d;
        if (i < i2 - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.f8954d--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f8953c;
        System.arraycopy(dArr, i2, dArr, i, this.f8954d - i2);
        this.f8954d -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        d();
        j(i);
        double[] dArr = this.f8953c;
        double d2 = dArr[i];
        dArr[i] = dDoubleValue;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8954d;
    }
}
