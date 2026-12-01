package c.d.b.a.e.a;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.Objects;

/* JADX WARN: Incorrect class signature: super class is equals to this class */
/* JADX INFO: loaded from: classes.dex */
public abstract class br1<F, T> implements ListIterator<T>, Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator<? extends F> f3782b;

    public br1(ListIterator<? extends F> listIterator) {
        Objects.requireNonNull(listIterator);
        this.f3782b = listIterator;
    }

    @Override // java.util.ListIterator
    public final void add(T t) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f3782b.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3782b.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return ((qq1) this).f6935c.f7152c.a(this.f3782b.next());
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3782b.nextIndex();
    }

    @Override // java.util.ListIterator
    public final T previous() {
        return ((qq1) this).f6935c.f7152c.a(this.f3782b.previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3782b.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.f3782b.remove();
    }

    @Override // java.util.ListIterator
    public final void set(T t) {
        throw new UnsupportedOperationException();
    }
}
