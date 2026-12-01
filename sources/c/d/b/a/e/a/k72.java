package c.d.b.a.e.a;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class k72 extends AbstractList<String> implements RandomAccess, n52 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n52 f5574b;

    public k72(n52 n52Var) {
        this.f5574b = n52Var;
    }

    @Override // c.d.b.a.e.a.n52
    public final void e(x32 x32Var) {
        throw new UnsupportedOperationException();
    }

    @Override // c.d.b.a.e.a.n52
    public final Object e0(int i) {
        return this.f5574b.e0(i);
    }

    @Override // c.d.b.a.e.a.n52
    public final List<?> f() {
        return this.f5574b.f();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return ((m52) this.f5574b).get(i);
    }

    @Override // c.d.b.a.e.a.n52
    public final n52 i() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new j72(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new i72(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5574b.size();
    }
}
