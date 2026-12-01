package c.d.b.a.f.b;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Iterator<String> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator<String> f9611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f9612c;

    public n(o oVar) {
        this.f9612c = oVar;
        this.f9611b = oVar.f9632b.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9611b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.f9611b.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
