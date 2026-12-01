package b.f;

/* JADX INFO: loaded from: classes.dex */
public class e<E> implements Cloneable {
    public static final Object f = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1154b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f1155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f1156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1157e;

    public e() {
        int iF = d.f(10);
        this.f1155c = new long[iF];
        this.f1156d = new Object[iF];
    }

    public void a(long j, E e2) {
        int i = this.f1157e;
        if (i != 0 && j <= this.f1155c[i - 1]) {
            g(j, e2);
            return;
        }
        if (this.f1154b && i >= this.f1155c.length) {
            d();
        }
        int i2 = this.f1157e;
        if (i2 >= this.f1155c.length) {
            int iF = d.f(i2 + 1);
            long[] jArr = new long[iF];
            Object[] objArr = new Object[iF];
            long[] jArr2 = this.f1155c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f1156d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f1155c = jArr;
            this.f1156d = objArr;
        }
        this.f1155c[i2] = j;
        this.f1156d[i2] = e2;
        this.f1157e = i2 + 1;
    }

    public void b() {
        int i = this.f1157e;
        Object[] objArr = this.f1156d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f1157e = 0;
        this.f1154b = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e<E> clone() {
        try {
            e<E> eVar = (e) super.clone();
            eVar.f1155c = (long[]) this.f1155c.clone();
            eVar.f1156d = (Object[]) this.f1156d.clone();
            return eVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public final void d() {
        int i = this.f1157e;
        long[] jArr = this.f1155c;
        Object[] objArr = this.f1156d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f1154b = false;
        this.f1157e = i2;
    }

    public E e(long j) {
        return f(j, null);
    }

    public E f(long j, E e2) {
        int iB = d.b(this.f1155c, this.f1157e, j);
        if (iB >= 0) {
            Object[] objArr = this.f1156d;
            if (objArr[iB] != f) {
                return (E) objArr[iB];
            }
        }
        return e2;
    }

    public void g(long j, E e2) {
        int iB = d.b(this.f1155c, this.f1157e, j);
        if (iB >= 0) {
            this.f1156d[iB] = e2;
            return;
        }
        int i = ~iB;
        int i2 = this.f1157e;
        if (i < i2) {
            Object[] objArr = this.f1156d;
            if (objArr[i] == f) {
                this.f1155c[i] = j;
                objArr[i] = e2;
                return;
            }
        }
        if (this.f1154b && i2 >= this.f1155c.length) {
            d();
            i = ~d.b(this.f1155c, this.f1157e, j);
        }
        int i3 = this.f1157e;
        if (i3 >= this.f1155c.length) {
            int iF = d.f(i3 + 1);
            long[] jArr = new long[iF];
            Object[] objArr2 = new Object[iF];
            long[] jArr2 = this.f1155c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f1156d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f1155c = jArr;
            this.f1156d = objArr2;
        }
        int i4 = this.f1157e;
        if (i4 - i != 0) {
            long[] jArr3 = this.f1155c;
            int i5 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i5, i4 - i);
            Object[] objArr4 = this.f1156d;
            System.arraycopy(objArr4, i, objArr4, i5, this.f1157e - i);
        }
        this.f1155c[i] = j;
        this.f1156d[i] = e2;
        this.f1157e++;
    }

    public int h() {
        if (this.f1154b) {
            d();
        }
        return this.f1157e;
    }

    public E i(int i) {
        if (this.f1154b) {
            d();
        }
        return (E) this.f1156d[i];
    }

    public String toString() {
        if (h() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1157e * 28);
        sb.append('{');
        for (int i = 0; i < this.f1157e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            if (this.f1154b) {
                d();
            }
            sb.append(this.f1155c[i]);
            sb.append('=');
            E eI = i(i);
            if (eI != this) {
                sb.append(eI);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
