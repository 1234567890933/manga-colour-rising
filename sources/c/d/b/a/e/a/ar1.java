package c.d.b.a.e.a;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ar1<E> extends oq1<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient E f3567e;
    public transient int f;

    public ar1(E e2) {
        Objects.requireNonNull(e2);
        this.f3567e = e2;
    }

    public ar1(E e2, int i) {
        this.f3567e = e2;
        this.f = i;
    }

    @Override // c.d.b.a.e.a.hq1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f3567e.equals(obj);
    }

    @Override // c.d.b.a.e.a.hq1
    /* JADX INFO: renamed from: d */
    public final cr1<E> iterator() {
        return new pq1(this.f3567e);
    }

    @Override // c.d.b.a.e.a.oq1, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.f3567e.hashCode();
        this.f = iHashCode;
        return iHashCode;
    }

    @Override // c.d.b.a.e.a.oq1, c.d.b.a.e.a.hq1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Iterator iterator() {
        return new pq1(this.f3567e);
    }

    @Override // c.d.b.a.e.a.hq1
    public final int p(Object[] objArr, int i) {
        objArr[i] = this.f3567e;
        return i + 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // c.d.b.a.e.a.oq1
    public final boolean t() {
        return this.f != 0;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.f3567e.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 2);
        sb.append('[');
        sb.append(string);
        sb.append(']');
        return sb.toString();
    }

    @Override // c.d.b.a.e.a.oq1
    public final kq1<E> u() {
        E e2 = this.f3567e;
        fq1<Object> fq1Var = kq1.f5701c;
        Object[] objArr = {e2};
        wh1.h0(objArr, 1);
        return kq1.t(objArr, 1);
    }
}
