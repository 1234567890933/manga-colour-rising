package c.d.b.a.e.d;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i7 implements Iterator<String> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator<String> f9007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g7 f9008c;

    public i7(g7 g7Var) {
        this.f9008c = g7Var;
        this.f9007b = g7Var.f8983b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9007b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.f9007b.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
