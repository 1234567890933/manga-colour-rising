package c.d.b.a.e.a;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX WARN: Incorrect class signature: super class is equals to this class */
/* JADX INFO: loaded from: classes.dex */
public abstract class fq1<E> extends cr1 implements ListIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4624c;

    public fq1(int i, int i2) {
        wh1.k1(i2, i, "index");
        this.f4623b = i;
        this.f4624c = i2;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f4624c < this.f4623b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f4624c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f4624c;
        this.f4624c = i + 1;
        return ((iq1) this).f5253d.get(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f4624c;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f4624c - 1;
        this.f4624c = i;
        return ((iq1) this).f5253d.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f4624c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
