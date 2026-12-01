package c.d.b.a.e.a;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class r42 extends i32<Float> implements RandomAccess, f52, i62 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r42 f7011e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f7012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7013d;

    static {
        r42 r42Var = new r42(new float[0], 0);
        f7011e = r42Var;
        r42Var.f5119b = false;
    }

    public r42() {
        this.f7012c = new float[10];
        this.f7013d = 0;
    }

    public r42(float[] fArr, int i) {
        this.f7012c = fArr;
        this.f7013d = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        int i2;
        float fFloatValue = ((Float) obj).floatValue();
        d();
        if (i < 0 || i > (i2 = this.f7013d)) {
            throw new IndexOutOfBoundsException(k(i));
        }
        float[] fArr = this.f7012c;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[c.a.a.a.a.l(i2, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.f7012c, i, fArr2, i + 1, this.f7013d - i);
            this.f7012c = fArr2;
        }
        this.f7012c[i] = fFloatValue;
        this.f7013d++;
        ((AbstractList) this).modCount++;
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Float) obj).floatValue());
        return true;
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        d();
        Charset charset = h52.f4926a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof r42)) {
            return super.addAll(collection);
        }
        r42 r42Var = (r42) collection;
        int i = r42Var.f7013d;
        if (i == 0) {
            return false;
        }
        int i2 = this.f7013d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.f7012c;
        if (i3 > fArr.length) {
            this.f7012c = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(r42Var.f7012c, 0, this.f7012c, this.f7013d, r42Var.f7013d);
        this.f7013d = i3;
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
        if (!(obj instanceof r42)) {
            return super.equals(obj);
        }
        r42 r42Var = (r42) obj;
        if (this.f7013d != r42Var.f7013d) {
            return false;
        }
        float[] fArr = r42Var.f7012c;
        for (int i = 0; i < this.f7013d; i++) {
            if (Float.floatToIntBits(this.f7012c[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    public final void g(float f) {
        d();
        int i = this.f7013d;
        float[] fArr = this.f7012c;
        if (i == fArr.length) {
            float[] fArr2 = new float[c.a.a.a.a.l(i, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.f7012c = fArr2;
        }
        float[] fArr3 = this.f7012c;
        int i2 = this.f7013d;
        this.f7013d = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        j(i);
        return Float.valueOf(this.f7012c[i]);
    }

    @Override // c.d.b.a.e.a.f52
    public final /* bridge */ /* synthetic */ f52 h(int i) {
        if (i >= this.f7013d) {
            return new r42(Arrays.copyOf(this.f7012c, i), this.f7013d);
        }
        throw new IllegalArgumentException();
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.f7013d; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f7012c[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i = this.f7013d;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f7012c[i2] == fFloatValue) {
                return i2;
            }
        }
        return -1;
    }

    public final void j(int i) {
        if (i < 0 || i >= this.f7013d) {
            throw new IndexOutOfBoundsException(k(i));
        }
    }

    public final String k(int i) {
        return c.a.a.a.a.p(35, "Index:", i, ", Size:", this.f7013d);
    }

    @Override // c.d.b.a.e.a.i32, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        d();
        j(i);
        float[] fArr = this.f7012c;
        float f = fArr[i];
        int i2 = this.f7013d;
        if (i < i2 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.f7013d--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f7012c;
        System.arraycopy(fArr, i2, fArr, i, this.f7013d - i2);
        this.f7013d -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        d();
        j(i);
        float[] fArr = this.f7012c;
        float f = fArr[i];
        fArr[i] = fFloatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7013d;
    }
}
