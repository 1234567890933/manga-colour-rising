package c.d.b.a.e.a;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class i72 implements ListIterator<String> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ListIterator<String> f5133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k72 f5135d;

    public i72(k72 k72Var, int i) {
        this.f5135d = k72Var;
        this.f5134c = i;
        this.f5133b = k72Var.f5574b.listIterator(i);
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f5133b.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f5133b.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return this.f5133b.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f5133b.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ String previous() {
        return this.f5133b.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f5133b.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(String str) {
        throw new UnsupportedOperationException();
    }
}
