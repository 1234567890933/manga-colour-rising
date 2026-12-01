package c.d.b.a.e.d;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class t4 extends o3<Float> implements b5<Float>, n6, RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f9179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9180d;

    static {
        new t4(new float[0], 0).f9088b = false;
    }

    public t4() {
        this.f9179c = new float[10];
        this.f9180d = 0;
    }

    public t4(float[] fArr, int i) {
        this.f9179c = fArr;
        this.f9180d = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        float fFloatValue = ((Float) obj).floatValue();
        d();
        if (i < 0 || i > (i2 = this.f9180d)) {
            throw new IndexOutOfBoundsException(k(i));
        }
        float[] fArr = this.f9179c;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[c.a.a.a.a.l(i2, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.f9179c, i, fArr2, i + 1, this.f9180d - i);
            this.f9179c = fArr2;
        }
        this.f9179c[i] = fFloatValue;
        this.f9180d++;
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        g(((Float) obj).floatValue());
        return true;
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        d();
        Charset charset = w4.f9221a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof t4)) {
            return super.addAll(collection);
        }
        t4 t4Var = (t4) collection;
        int i = t4Var.f9180d;
        if (i == 0) {
            return false;
        }
        int i2 = this.f9180d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.f9179c;
        if (i3 > fArr.length) {
            this.f9179c = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(t4Var.f9179c, 0, this.f9179c, this.f9180d, t4Var.f9180d);
        this.f9180d = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // c.d.b.a.e.d.b5
    public final /* synthetic */ b5<Float> b(int i) {
        if (i >= this.f9180d) {
            return new t4(Arrays.copyOf(this.f9179c, i), this.f9180d);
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
        if (!(obj instanceof t4)) {
            return super.equals(obj);
        }
        t4 t4Var = (t4) obj;
        if (this.f9180d != t4Var.f9180d) {
            return false;
        }
        float[] fArr = t4Var.f9179c;
        for (int i = 0; i < this.f9180d; i++) {
            if (Float.floatToIntBits(this.f9179c[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    public final void g(float f) {
        d();
        int i = this.f9180d;
        float[] fArr = this.f9179c;
        if (i == fArr.length) {
            float[] fArr2 = new float[c.a.a.a.a.l(i, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.f9179c = fArr2;
        }
        float[] fArr3 = this.f9179c;
        int i2 = this.f9180d;
        this.f9180d = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        j(i);
        return Float.valueOf(this.f9179c[i]);
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.f9180d; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f9179c[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i = this.f9180d;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f9179c[i2] == fFloatValue) {
                return i2;
            }
        }
        return -1;
    }

    public final void j(int i) {
        if (i < 0 || i >= this.f9180d) {
            throw new IndexOutOfBoundsException(k(i));
        }
    }

    public final String k(int i) {
        return c.a.a.a.a.p(35, "Index:", i, ", Size:", this.f9180d);
    }

    @Override // c.d.b.a.e.d.o3, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        d();
        j(i);
        float[] fArr = this.f9179c;
        float f = fArr[i];
        int i2 = this.f9180d;
        if (i < i2 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.f9180d--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f9179c;
        System.arraycopy(fArr, i2, fArr, i, this.f9180d - i2);
        this.f9180d -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        d();
        j(i);
        float[] fArr = this.f9179c;
        float f = fArr[i];
        fArr[i] = fFloatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9180d;
    }
}
