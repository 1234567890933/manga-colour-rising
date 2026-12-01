package c.d.b.a.e.d;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class g7 extends AbstractList<String> implements l5, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l5 f8983b;

    public g7(l5 l5Var) {
        this.f8983b = l5Var;
    }

    @Override // c.d.b.a.e.d.l5
    public final List<?> a() {
        return this.f8983b.a();
    }

    @Override // c.d.b.a.e.d.l5
    public final Object c(int i) {
        return this.f8983b.c(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.f8983b.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new i7(this);
    }

    @Override // c.d.b.a.e.d.l5
    public final l5 l() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new j7(this, i);
    }

    @Override // c.d.b.a.e.d.l5
    public final void n(t3 t3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8983b.size();
    }
}
