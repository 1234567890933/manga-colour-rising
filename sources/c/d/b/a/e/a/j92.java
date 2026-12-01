package c.d.b.a.e.a;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class j92<E> extends AbstractList<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k92 f5345d = k92.b(j92.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<E> f5346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterator<E> f5347c;

    public j92(List<E> list, Iterator<E> it) {
        this.f5346b = list;
        this.f5347c = it;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        if (this.f5346b.size() > i) {
            return this.f5346b.get(i);
        }
        if (!this.f5347c.hasNext()) {
            throw new NoSuchElementException();
        }
        this.f5346b.add(this.f5347c.next());
        return get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        return new i92(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        k92 k92Var = f5345d;
        k92Var.a("potentially expensive size() call");
        k92Var.a("blowup running");
        while (this.f5347c.hasNext()) {
            this.f5346b.add(this.f5347c.next());
        }
        return this.f5346b.size();
    }
}
