package c.d.b.a.e.d;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class j7 implements ListIterator<String> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListIterator<String> f9023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g7 f9025d;

    public j7(g7 g7Var, int i) {
        this.f9025d = g7Var;
        this.f9024c = i;
        this.f9023b = g7Var.f8983b.listIterator(i);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f9023b.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f9023b.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f9023b.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f9023b.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ String previous() {
        return this.f9023b.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f9023b.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(String str) {
        throw new UnsupportedOperationException();
    }
}
