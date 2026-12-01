package c.d.b.a.e.a;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class rq1<F, T> extends AbstractSequentialList<T> implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<F> f7151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final tp1<? super F, ? extends T> f7152c;

    public rq1(List<F> list, tp1<? super F, ? extends T> tp1Var) {
        this.f7151b = list;
        this.f7152c = tp1Var;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f7151b.clear();
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator<T> listIterator(int i) {
        return new qq1(this, this.f7151b.listIterator(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7151b.size();
    }
}
