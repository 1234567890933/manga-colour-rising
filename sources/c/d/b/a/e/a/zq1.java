package c.d.b.a.e.a;

import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class zq1<E> extends oq1<E> {
    public static final zq1<Object> j = new zq1<>(new Object[0], 0, null, 0, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f8824e;
    public final transient Object[] f;
    public final transient int g;
    public final transient int h;
    public final transient int i;

    public zq1(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f8824e = objArr;
        this.f = objArr2;
        this.g = i2;
        this.h = i;
        this.i = i3;
    }

    @Override // c.d.b.a.e.a.hq1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@NullableDecl Object obj) {
        Object[] objArr = this.f;
        if (obj == null || objArr == null) {
            return false;
        }
        int iB = wh1.b(obj.hashCode());
        while (true) {
            int i = iB & this.g;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iB = i + 1;
        }
    }

    @Override // c.d.b.a.e.a.hq1
    /* JADX INFO: renamed from: d */
    public final cr1<E> iterator() {
        return m().listIterator(0);
    }

    @Override // c.d.b.a.e.a.hq1
    public final Object[] g() {
        return this.f8824e;
    }

    @Override // c.d.b.a.e.a.oq1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.h;
    }

    @Override // c.d.b.a.e.a.oq1, c.d.b.a.e.a.hq1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Iterator iterator() {
        return m().listIterator(0);
    }

    @Override // c.d.b.a.e.a.hq1
    public final int j() {
        return 0;
    }

    @Override // c.d.b.a.e.a.hq1
    public final int k() {
        return this.i;
    }

    @Override // c.d.b.a.e.a.hq1
    public final int p(Object[] objArr, int i) {
        System.arraycopy(this.f8824e, 0, objArr, i, this.i);
        return i + this.i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.i;
    }

    @Override // c.d.b.a.e.a.oq1
    public final boolean t() {
        return true;
    }

    @Override // c.d.b.a.e.a.oq1
    public final kq1<E> u() {
        return kq1.t(this.f8824e, this.i);
    }
}
