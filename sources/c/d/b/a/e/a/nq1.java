package c.d.b.a.e.a;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX WARN: Incorrect class signature: super class is equals to this class */
/* JADX INFO: loaded from: classes.dex */
public final class nq1<E> extends gq1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f6329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6330b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NullableDecl
    public Object[] f6332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6333e;

    public nq1(int i) {
        this.f6329a = new Object[i];
        this.f6332d = new Object[oq1.s(i)];
    }

    private final nq1<E> b(E e2) {
        e(this.f6330b + 1);
        Object[] objArr = this.f6329a;
        int i = this.f6330b;
        this.f6330b = i + 1;
        objArr[i] = e2;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final gq1<E> c(Iterable<? extends E> iterable) {
        e(iterable.size() + this.f6330b);
        if (iterable instanceof hq1) {
            this.f6330b = ((hq1) iterable).p(this.f6329a, this.f6330b);
            return this;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            d(it.next());
        }
        return this;
    }

    public final nq1<E> d(E e2) {
        Objects.requireNonNull(e2);
        if (this.f6332d != null) {
            int iS = oq1.s(this.f6330b);
            int length = this.f6332d.length;
            if (iS <= length) {
                int i = length - 1;
                int iHashCode = e2.hashCode();
                int iB = wh1.b(iHashCode);
                while (true) {
                    int i2 = iB & i;
                    Object[] objArr = this.f6332d;
                    Object obj = objArr[i2];
                    if (obj != null) {
                        if (obj.equals(e2)) {
                            break;
                        }
                        iB = i2 + 1;
                    } else {
                        objArr[i2] = e2;
                        this.f6333e += iHashCode;
                        b(e2);
                        break;
                    }
                }
                return this;
            }
        }
        this.f6332d = null;
        b(e2);
        return this;
    }

    public final void e(int i) {
        Object[] objArr = this.f6329a;
        int length = objArr.length;
        if (length < i) {
            this.f6329a = Arrays.copyOf(objArr, gq1.a(length, i));
        } else if (!this.f6331c) {
            return;
        } else {
            this.f6329a = (Object[]) objArr.clone();
        }
        this.f6331c = false;
    }

    public final nq1<E> f(Iterable<? extends E> iterable) {
        if (this.f6332d != null) {
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                d(it.next());
            }
        } else {
            c(iterable);
        }
        return this;
    }

    public final oq1<E> g() {
        oq1<E> oq1VarV;
        int i = this.f6330b;
        if (i == 0) {
            return zq1.j;
        }
        if (i == 1) {
            return new ar1(this.f6329a[0]);
        }
        if (this.f6332d == null || oq1.s(i) != this.f6332d.length) {
            oq1VarV = oq1.v(this.f6330b, this.f6329a);
            this.f6330b = oq1VarV.size();
        } else {
            int i2 = this.f6330b;
            Object[] objArrCopyOf = this.f6329a;
            int length = objArrCopyOf.length;
            if (i2 < (length >> 1) + (length >> 2)) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i2);
            }
            int i3 = this.f6333e;
            Object[] objArr = this.f6332d;
            oq1VarV = new zq1<>(objArrCopyOf, i3, objArr, objArr.length - 1, this.f6330b);
        }
        this.f6331c = true;
        this.f6332d = null;
        return oq1VarV;
    }
}
