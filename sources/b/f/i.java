package b.f;

/* JADX INFO: loaded from: classes.dex */
public class i<E> implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f1181e = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f1182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f1183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1184d;

    public i() {
        int iE = d.e(10);
        this.f1182b = new int[iE];
        this.f1183c = new Object[iE];
    }

    public void a(int i, E e2) {
        int i2 = this.f1184d;
        if (i2 != 0 && i <= this.f1182b[i2 - 1]) {
            f(i, e2);
            return;
        }
        if (i2 >= this.f1182b.length) {
            int iE = d.e(i2 + 1);
            int[] iArr = new int[iE];
            Object[] objArr = new Object[iE];
            int[] iArr2 = this.f1182b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f1183c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f1182b = iArr;
            this.f1183c = objArr;
        }
        this.f1182b[i2] = i;
        this.f1183c[i2] = e2;
        this.f1184d = i2 + 1;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i<E> clone() {
        try {
            i<E> iVar = (i) super.clone();
            iVar.f1182b = (int[]) this.f1182b.clone();
            iVar.f1183c = (Object[]) this.f1183c.clone();
            return iVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public E c(int i) {
        return d(i, null);
    }

    public E d(int i, E e2) {
        int iA = d.a(this.f1182b, this.f1184d, i);
        if (iA >= 0) {
            Object[] objArr = this.f1183c;
            if (objArr[iA] != f1181e) {
                return (E) objArr[iA];
            }
        }
        return e2;
    }

    public int e(int i) {
        return this.f1182b[i];
    }

    public void f(int i, E e2) {
        int iA = d.a(this.f1182b, this.f1184d, i);
        if (iA >= 0) {
            this.f1183c[iA] = e2;
            return;
        }
        int i2 = ~iA;
        int i3 = this.f1184d;
        if (i2 < i3) {
            Object[] objArr = this.f1183c;
            if (objArr[i2] == f1181e) {
                this.f1182b[i2] = i;
                objArr[i2] = e2;
                return;
            }
        }
        if (i3 >= this.f1182b.length) {
            int iE = d.e(i3 + 1);
            int[] iArr = new int[iE];
            Object[] objArr2 = new Object[iE];
            int[] iArr2 = this.f1182b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f1183c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f1182b = iArr;
            this.f1183c = objArr2;
        }
        int i4 = this.f1184d - i2;
        if (i4 != 0) {
            int[] iArr3 = this.f1182b;
            int i5 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i5, i4);
            Object[] objArr4 = this.f1183c;
            System.arraycopy(objArr4, i2, objArr4, i5, this.f1184d - i2);
        }
        this.f1182b[i2] = i;
        this.f1183c[i2] = e2;
        this.f1184d++;
    }

    public int g() {
        return this.f1184d;
    }

    public E h(int i) {
        return (E) this.f1183c[i];
    }

    public String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1184d * 28);
        sb.append('{');
        for (int i = 0; i < this.f1184d; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(e(i));
            sb.append('=');
            E eH = h(i);
            if (eH != this) {
                sb.append(eH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
