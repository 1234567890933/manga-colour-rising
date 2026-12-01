package c.d.b.a.e.a;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i92 implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5146b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j92 f5147c;

    public i92(j92 j92Var) {
        this.f5147c = j92Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5146b < this.f5147c.f5346b.size() || this.f5147c.f5347c.hasNext();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.util.Iterator
    public final Object next() {
        if (this.f5146b >= this.f5147c.f5346b.size()) {
            j92 j92Var = this.f5147c;
            j92Var.f5346b.add((E) j92Var.f5347c.next());
            return next();
        }
        List<E> list = this.f5147c.f5346b;
        int i = this.f5146b;
        this.f5146b = i + 1;
        return list.get(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
